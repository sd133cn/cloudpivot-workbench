#!/usr/bin/env node
/**
 * generate.mjs — 从云枢官方 javadoc 站点（https://docs.cloudpivot.cn/<version>/）
 * 批量生成本地 API 接口树 apigen/，供 VSCode 补全与 check.ps1 编译校验。
 *
 * 用法:  node scripts/apigen/generate.mjs [--version=6.14.0]
 * 步骤:  1) 复制 stubs/ 作为基线（保留手写模型桩的富字段版本）
 *        2) 抓取 overview → 包 → 类页面，解析签名 + 中文注释
 *        3) 生成接口 .java（类型全部全限定名，零 import）
 *        4) 为 javadoc 未收录的 com.authine.* 引用类型补占位类
 *        5) javac --release 8 自检（apigen 独立 + apigen+src+samples 全量）
 *
 * 口径：官方 javadoc 只收录 6 个 facade 包（全部是 interface）；
 *       model/enum 等被引用类型无文档页，用 stubs 基线或占位类兜底。
 */
import { spawnSync } from "node:child_process";
import fs from "node:fs";
import fsp from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";

const VERSION = (process.argv.find((a) => a.startsWith("--version=")) || "--version=6.14.0").split("=")[1];
const BASE = `https://docs.cloudpivot.cn/${VERSION}`;
const __dirname = path.dirname(fileURLToPath(import.meta.url));
const ROOT = path.resolve(__dirname, "..", "..");
const OUT = path.join(ROOT, "apigen");
const STUBS = path.join(ROOT, "stubs");
const SRC = path.join(ROOT, "src");
const SAMPLES = path.join(ROOT, "samples");
const OUTDIR = path.join(ROOT, "out");
const UA = { "user-agent": "Mozilla/5.0" };

// ---------- 抓取 ----------
async function get(url, tries = 3) {
  for (let i = 0; i < tries; i++) {
    try {
      const r = await fetch(url, { headers: UA });
      if (r.status === 200) {
        // 官方站混编码：meta 声明不可靠（有页声明 UTF-8 实发 GB2312 字节），按严格 UTF-8 解码，失败回退 GBK
        const buf = Buffer.from(await r.arrayBuffer());
        try { return new TextDecoder("utf-8", { fatal: true }).decode(buf); }
        catch { return new TextDecoder("gbk").decode(buf); }
      }
      if (r.status === 500) return null; // 官方站对缺失页面返回 500
      throw new Error("HTTP " + r.status);
    } catch (e) {
      if (i === tries - 1) throw e;
      await new Promise((res) => setTimeout(res, 800 * (i + 1)));
    }
  }
}
async function pool(items, fn, n = 4) {
  const results = new Array(items.length);
  let i = 0;
  await Promise.all(
    Array.from({ length: n }, async () => {
      while (i < items.length) {
        const k = i++;
        results[k] = await fn(items[k], k);
      }
    })
  );
  return results;
}

// ---------- HTML → Java 文本 ----------
function decode(s) {
  return s
    .replace(/&nbsp;/g, " ")
    .replace(/&#(\d+);/g, (_, d) => String.fromCodePoint(+d))
    .replace(/&#x([0-9a-fA-F]+);/g, (_, h) => String.fromCodePoint(parseInt(h, 16)))
    .replace(/&lt;/g, "<")
    .replace(/&gt;/g, ">")
    .replace(/&quot;/g, '"')
    .replace(/&apos;/g, "'")
    .replace(/&amp;/g, "&");
}
// 链接 → 全限定名；java.lang 保留简单名（自动导入）；外链保留原文本
function resolveHref(href, pageUrl) {
  if (!href || href.startsWith("#")) return null;
  const oracle = href.match(/^https?:\/\/docs\.oracle\.com\/javase\/\d+\/docs\/api\/(.+?)\.html/);
  if (oracle) return oracle[1].split("/").join(".");
  if (/^https?:/.test(href)) return null; // 其他外链：保留原文本，编译阶段兜底
  const u = new URL(href, pageUrl);
  const p = decodeURIComponent(u.pathname).replace(/^\/[^/]+\//, "").replace(/\.html$/, "");
  return p.split("/").join(".");
}
function linkify(s, pageUrl) {
  return s.replace(/<a href="([^"]+)"[^>]*>([\s\S]*?)<\/a>/g, (m, href, text) => {
    const plain = text.replace(/<[^>]+>/g, "").trim();
    if (plain.startsWith("@")) return ""; // 注解（@Nonnull/@Nullable 等）对桩无意义，剥离
    const fqn = resolveHref(href, pageUrl);
    if (!fqn) return text;
    if (fqn.startsWith("java.lang.")) return text;
    return fqn;
  });
}
function htmlToSig(html, pageUrl) {
  let s = linkify(html, pageUrl).replace(/<[^>]+>/g, "");
  s = decode(s).replace(/\s+/g, " ").trim();
  // javadoc8 多继承渲染为 "extends A extends B" → 规范成 "extends A, B"
  s = s.replace(/\bextends\b([^,]*?)\bextends\b/g, "extends $1,");
  s = s.replace(/\bimplements\b([^,]*?)\bimplements\b/g, "implements $1,");
  s = s.replace(/\bextends\s+Object\b(?!\s+\w)/g, ""); // enum 渲染出的 extends Object
  return s.trim();
}
function htmlToText(html) {
  let s = html.replace(/<a href="[^"]*"[^>]*>([\s\S]*?)<\/a>/g, "$1").replace(/<[^>]+>/g, "");
  return decode(s).replace(/\s+/g, " ").trim();
}

// ---------- 解析 ----------
function sectionBetween(html, from, to) {
  const s = html.indexOf(`<a name="${from}">`);
  if (s < 0) return "";
  let e = html.indexOf("END OF CLASS DATA");
  if (e < 0) e = html.length;
  if (to) {
    const t = html.indexOf(`<a name="${to}">`, s + 1);
    if (t >= 0 && t < e) e = t;
  }
  return html.slice(s, e);
}
function parseDl(chunk) {
  const out = { params: [], returns: "", throws: [], since: "", seeAlso: [], deprecated: "", author: "" };
  const dl = chunk.match(/<dl>([\s\S]*?)<\/dl>/);
  if (!dl) return out;
  const items = dl[1].split(/<dt>/).slice(1);
  for (const item of items) {
    const label = (item.match(/class="(\w+Label)"/) || [])[1] || "";
    const dds = [...item.matchAll(/<dd>([\s\S]*?)<\/dd>/g)].map((m) => m[1]);
    if (label === "paramLabel") {
      for (const dd of dds) {
        const m = dd.match(/<code>([^<]*)<\/code>\s*-\s*([\s\S]*)/);
        if (m) out.params.push({ name: decode(m[1]), desc: htmlToText(m[2]) });
        else out.params.push({ name: "", desc: htmlToText(dd) });
      }
    } else if (label === "returnLabel") out.returns = htmlToText(dds[0] || "");
    else if (label === "throwsLabel") {
      for (const dd of dds) {
        const m = dd.match(/^(?:<a href="[^"]*"[^>]*>)?([\s\S]*?)(?:<\/a>)?\s*-\s*([\s\S]*)$/);
        out.throws.push({ type: htmlToText(m ? m[1] : dd), desc: htmlToText(m ? m[2] : "") });
      }
    } else if (label === "seeLabel") for (const dd of dds) out.seeAlso.push(htmlToText(dd));
    else if (label === "sinceLabel") out.since = htmlToText(dds[0] || "");
    else if (label === "deprecatedLabel") out.deprecated = htmlToText(dds.join(" "));
    else if (label === "simpleTagLabel" && /Author/.test(item)) out.author = htmlToText(dds[0] || "");
  }
  return out;
}
function parseDetailSection(sectionHtml, pageUrl) {
  const chunks = sectionHtml.split(/<h4>/).slice(1);
  const members = [];
  for (const c of chunks) {
    const endH4 = c.indexOf("</h4>");
    if (endH4 < 0) continue;
    const name = decode(c.slice(0, endH4).replace(/<[^>]+>/g, "")).trim();
    const preM = c.match(/<pre>([\s\S]*?)<\/pre>/);
    if (!preM) continue;
    const sig = htmlToSig(preM[1], pageUrl);
    const blockM = c.match(/<div class="block">([\s\S]*?)<\/div>/);
    const desc = blockM ? htmlToText(blockM[1]) : "";
    const deprecated = /deprecatedLabel/.test(c.slice(0, c.indexOf("</pre>") + 10)) || /^Deprecated/.test(sig);
    const valueM = c.match(/<span class="returnLabel">Field Value[^]*?<dd[^>]*>([\s\S]*?)<\/dd>/);
    members.push({ name, sig, desc, deprecated, fieldValueHtml: valueM ? valueM[1] : "", ...parseDl(c) });
  }
  return members;
}
async function parseClassPage(pagePath) {
  const pageUrl = `${BASE}/${pagePath}`;
  const html = await get(pageUrl);
  if (!html) return null;
  const pkg = (html.match(/<div class="subTitle">([^<]+)<\/div>/) || [])[1] || "";
  const titleM = html.match(/<h2 title="(Interface|Class|Enum|Annotation Type|Exceptional Class|Enum Class) ([^"]+)"/);
  if (!titleM) return null;
  const kindRaw = titleM[1];
  const name = titleM[2].split(".").pop();
  const kind = kindRaw === "Interface" ? "interface" : kindRaw === "Enum" || kindRaw === "Enum Class" ? "enum" : kindRaw === "Annotation Type" ? "@interface" : "class";
  const declM = html.match(/<div class="description">[\s\S]*?<pre>([\s\S]*?)<\/pre>/);
  const decl = declM ? htmlToSig(declM[1], pageUrl) : `public ${kind} ${name}`;
  const descM = html.match(/<\/pre>\s*<div class="block">([\s\S]*?)<\/div>/);
  const desc = descM ? htmlToText(descM[1]) : "";
  const descDlM = html.match(/<\/pre>(?:\s*<div class="block">[\s\S]*?<\/div>)?\s*<dl>([\s\S]*?)<\/dl>/);
  const tags = descDlM ? parseDl(`<dl>${descDlM[1]}</dl>`) : { params: [], returns: "", throws: [], since: "", seeAlso: [], deprecated: "", author: "" };
  const deprecated = /<span class="simpleTagLabel">Deprecated\./.test(html.slice(html.indexOf("<div class=\"description\">"), html.indexOf("<div class=\"summary\">")));
  // 嵌套类页面链接
  const nestedLinks = [];
  const nestedSec = sectionBetween(html, "nested.class.summary", "field.summary");
  for (const m of nestedSec.matchAll(/<a href="([^"]+\.html)" title="[^"]*">/g)) {
    const f = m[1].split("/").pop();
    if (f.includes(".")) nestedLinks.push(pagePath.split("/").slice(0, -1).concat(f).join("/"));
  }
  return {
    pagePath, pageUrl, pkg, name, kind, decl, desc, deprecated, ...tags,
    fields: parseDetailSection(sectionBetween(html, "field.detail", "constructor.detail"), pageUrl),
    ctors: parseDetailSection(sectionBetween(html, "constructor.detail", "method.detail"), pageUrl),
    methods: parseDetailSection(sectionBetween(html, "method.detail", null), pageUrl),
    nestedPages: nestedLinks,
  };
}

// ---------- 生成 ----------
const KEYWORDS = new Set("new class default public private protected static final abstract native synchronized transient volatile int long double float boolean char byte short if else for while do return void this super package import extends implements interface enum try catch throw throws switch case break continue instanceof null true false goto const var record yield assert strictfp".split(" "));
function splitTopLevel(s) {
  const out = [];
  let depth = 0, cur = "";
  for (const ch of s) {
    if (ch === "<") depth++;
    if (ch === ">") depth--;
    if (ch === "," && depth === 0) { out.push(cur); cur = ""; }
    else cur += ch;
  }
  if (cur.trim()) out.push(cur);
  return out;
}
function sanitizeSig(sig) {
  const m = sig.match(/^(.*?\b[\w$>\]]\s+)?([\w$>]+)\(([^)]*)\)(\s*throws\s.*)?$/);
  if (!m) return sig;
  const params = splitTopLevel(m[3]).map((p, i) => {
    const t = p.trim();
    const sp = t.lastIndexOf(" ");
    if (sp < 0) return t;
    const pname = t.slice(sp + 1);
    return KEYWORDS.has(pname) ? t.slice(0, sp) + " p" + i : t;
  });
  return `${m[1] || ""}${m[2]}(${params.join(", ")})${m[4] || ""}`;
}
function javadocComment(desc, tags, indent = "    ") {
  const lines = [];
  if (desc) lines.push(desc);
  if (tags.author) { if (lines.length) lines.push(""); lines.push(`@author ${tags.author}`); }
  if (tags.since) { if (lines.length) lines.push(""); lines.push(`@since ${tags.since}`); }
  if (tags.deprecated) { if (lines.length) lines.push(""); lines.push(`@deprecated ${tags.deprecated}`); }
  if (tags.params?.length) {
    if (lines.length) lines.push("");
    for (const p of tags.params) if (p.desc) lines.push(`@param ${p.name} ${p.desc}`);
  }
  if (tags.returns) { if (lines.length) lines.push(""); lines.push(`@return ${tags.returns}`); }
  for (const t of tags.throws || []) lines.push(`@throws ${t.type}${t.desc ? " " + t.desc : ""}`);
  if (tags.seeAlso?.length) { if (lines.length) lines.push(""); lines.push(`@see ${tags.seeAlso.join(", ")}`); }
  if (!lines.length) return null;
  return `${indent}/**\n` + lines.map((l) => `${indent} * ${l}`).join("\n") + `\n${indent} */`;
}
function memberSource(m, kind) {
  const out = [];
  const doc = javadocComment(m.desc, m);
  if (doc) out.push(doc);
  if (m.deprecated) out.push("    @Deprecated");
  let sig = sanitizeSig(m.sig);
  sig = sig.replace(/^(public\s+|abstract\s+)+/g, kind === "interface" ? "" : "public ");
  if (kind === "interface") sig = sig.replace(/^static\s+/, "static ").replace(/^(default|static)\s+/, "$1 ");
  if (kind === "interface") {
    // 接口常量必须有初始值；值在 <dd><code>= "x"</code></dd> 里，取不到就跳过
    if (m.isField) {
      const dd = (m.fieldValueHtml || "").replace(/<[^>]+>/g, "");
      const vm = dd.match(/=\s*(.+?)\s*$/s);
      if (!vm) return "";
      sig = sig.replace(/^(static\s+final\s+|final\s+|static\s+)/, "public static final ");
      if (!/^public static final/.test(sig)) sig = "public static final " + sig.replace(/^(static\s+final\s+|final\s+|static\s+)/, "");
      out.push(`    ${sig} = ${vm[1]};`);
      return out.join("\n");
    }
    out.push(`    ${sig.replace(/^default\s+/, "")};`); // 桩里 default 方法按抽象方法处理
  }
  else if (m.isField) {
    sig = sig.replace(/\bfinal\b\s*/g, "");
    out.push(`    ${sig};`);
  } else if (m.isCtor) out.push(`    ${sig} {}`);
  else out.push(`    ${sig} { throw new UnsupportedOperationException("apigen stub"); }`);
  return out.join("\n");
}
function typeSource(cls, nested = false) {
  const lines = [`// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc ${VERSION} 生成，勿手改。`, `package ${cls.pkg};`, ""];
  const doc = javadocComment(cls.desc, cls, "");
  if (doc) lines.push(doc);
  if (cls.deprecated) lines.push("@Deprecated");
  let decl = cls.decl;
  if (nested) {
    // "public class Outer.Inner ..." → "public static class Inner ..."
    decl = decl.replace(new RegExp(`\\b${cls.outerName}\\.`), "");
    if (/^public\s+(class|enum|@interface)\b/.test(decl)) decl = decl.replace(/^(public\s+)(static\s+)?/, "$1static ");
  }
  lines.push(decl + " {");
  const body = [];
  for (const f of cls.fields) { f.isField = true; body.push(memberSource(f, cls.kind)); }
  for (const c of cls.ctors) { c.isCtor = true; body.push(memberSource(c, cls.kind)); }
  for (const m of cls.methods) body.push(memberSource(m, cls.kind));
  if (body.length) lines.push(body.join("\n"));
  lines.push("}");
  return lines.join("\n") + "\n";
}

// ---------- 主流程 ----------
async function main() {
  console.log(`源: ${BASE}  输出: ${OUT}`);
  // 1) 基线：复制 stubs/
  fs.rmSync(OUT, { recursive: true, force: true });
  fs.cpSync(STUBS, OUT, { recursive: true, force: true });
  console.log("基线: 已复制 stubs/ → apigen/");

  // 2) 包 → 类页面清单
  const overview = await get(`${BASE}/overview-summary.html`);
  if (!overview) throw new Error("overview-summary.html 抓取失败");
  const pkgPaths = [...overview.matchAll(/<a href="([^"]+)package-summary\.html">/g)].map((m) => m[1]);
  const pageLists = await pool(pkgPaths, async (p) => {
    const html = await get(`${BASE}/${p}package-summary.html`);
    return [...html.matchAll(/<a href="([^"]+\.html)" title="(interface|class|enum|annotation type|exceptional class|enum class) in /g)]
      .map((m) => decodeURIComponent(new URL(m[1], `${BASE}/${p}package-summary.html`).pathname).replace(/^\/[^/]+\//, ""));
  });
  const pages = [...new Set(pageLists.flat())];
  console.log(`包: ${pkgPaths.length}  文档类型页: ${pages.length}`);

  // 3) 解析 + 生成
  const classes = await pool(pages, (p) => parseClassPage(p));
  const parsed = classes.filter(Boolean);
  let methodCount = 0;
  for (const cls of parsed) {
    methodCount += cls.methods.length + cls.ctors.length + cls.fields.length;
    // 嵌套类
    cls.nested = [];
    for (const np of cls.nestedPages) {
      const n = await parseClassPage(np);
      if (n) { n.outerName = cls.name; cls.nested.push(n); }
    }
    const file = path.join(OUT, cls.pkg.split(".").join("/"), cls.name + ".java");
    await fsp.mkdir(path.dirname(file), { recursive: true });
    let src = typeSource(cls);
    for (const n of cls.nested) src = src.replace(/\}\s*$/, () => typeSource(n, true).split("\n").map((l) => "    " + l).join("\n").replace(/^ {4}/, "") + "}\n");
    await fsp.writeFile(file, src, "utf8");
  }
  console.log(`生成接口: ${parsed.length}  成员: ${methodCount}  嵌套类: ${parsed.reduce((a, c) => a + c.nested.length, 0)}`);

  // 4) 占位类：apigen 里引用到但没有文件的类型（com.authine.* 与第三方如 org.springframework.*）
  const walk = (dir) => fs.existsSync(dir) ? fs.readdirSync(dir, { recursive: true }).filter((f) => f.endsWith(".java")).map((f) => path.join(dir, f)) : [];
  const refs = new Map(); // fqn -> 使用处观测到的最大泛型参数个数
  const FQN_RE = /\b(?:com|org|net|io|javax)(?:\.[A-Za-z_$][A-Za-z0-9_$]*)+/g;
  for (const f of walk(OUT)) {
    const text = fs.readFileSync(f, "utf8");
    for (const m of text.matchAll(FQN_RE)) {
      const fqn = m[0];
      const after = text.slice(m.index + fqn.length);
      let arity = 0;
      if (after.startsWith("<")) {
        let depth = 0, commas = 0;
        for (const ch of after) {
          if (ch === "<") depth++;
          else if (ch === ">") { depth--; if (depth === 0) break; }
          else if (ch === "," && depth === 1) commas++;
        }
        arity = commas + 1;
      }
      refs.set(fqn, Math.max(refs.get(fqn) || 0, arity));
    }
  }
  let placeholders = 0;
  for (const [fqn, arity] of refs) {
    const parts = fqn.split(".");
    let i = 0;
    while (i < parts.length && /^[a-z_$]/.test(parts[i])) i++;
    if (i >= parts.length) continue;
    const pkg = parts.slice(0, i).join(".");
    const top = parts[i];
    const nested = parts.slice(i + 1);
    const file = path.join(OUT, pkg.split(".").join("/"), top + ".java");
    if (!fs.existsSync(file)) {
      await fsp.mkdir(path.dirname(file), { recursive: true });
      const tdecl = arity ? `<${"T,U,V,W".split(",").slice(0, arity).join(", ")}>` : "";
      const ext = (n) => (n.endsWith("Exception") ? " extends Exception" : n.endsWith("Error") ? " extends Error" : "");
      // 贪婪正则只匹配完整嵌套 FQN，嵌套类要一并生成
      let nest = "";
      if (nested.length) {
        nest = nested.map((n) => `    public static class ${n}${ext(n)} {\n    }\n`).join("");
        placeholders += nested.length;
      }
      await fsp.writeFile(file, `// 自动占位：官方 javadoc ${VERSION} 未收录该类型的成员，仅保证编译。\npackage ${pkg};\n\npublic class ${top}${tdecl}${ext(top)} {\n${nest}}\n`, "utf8");
      placeholders++;
    } else if (nested.length) {
      const text = fs.readFileSync(file, "utf8");
      if (!new RegExp(`\\b${nested[0]}\\b`).test(text)) {
        const nExt = nested[0].endsWith("Exception") ? " extends Exception" : nested[0].endsWith("Error") ? " extends Error" : "";
        fs.writeFileSync(file, text.replace(/\}\s*$/, `    public static class ${nested[0]}${nExt} {\n    }\n}\n`), "utf8");
        placeholders++;
      }
    }
  }
  console.log(`占位类型: ${placeholders}`);

  // 5) javac 自检
  fs.mkdirSync(OUTDIR, { recursive: true });
  const compile = (files, tag) => {
    const argfile = path.join(OUTDIR, `apigen-${tag}-sources.txt`);
    fs.writeFileSync(argfile, files.map((f) => '"' + f.replace(/\\/g, "/") + '"').join("\n"), "ascii");
    const r = spawnSync("javac", ["--release", "8", "-encoding", "UTF-8", "-nowarn", "-J-Duser.language=en", "-J-Duser.country=US", "-d", path.join(OUTDIR, `apigen-${tag}`), "@" + argfile], { encoding: "utf8" });
    const log = (r.stdout || "") + (r.stderr || "");
    fs.writeFileSync(path.join(OUTDIR, `apigen-${tag}.log`), log, "utf8");
    return { ok: r.status === 0, log };
  };
  const apigenFiles = walk(OUT);
  const c1 = compile(apigenFiles, "api");
  console.log(`apigen 独立编译: ${c1.ok ? "通过" : "失败"}（${apigenFiles.length} 文件）`);
  if (!c1.ok) console.log(c1.log.split("\n").slice(0, 30).join("\n"));
  const full = [...apigenFiles, ...walk(SRC), ...walk(SAMPLES)];
  const c2 = compile(full, "full");
  console.log(`apigen + src + samples 全量编译: ${c2.ok ? "通过" : "失败"}（${full.length} 文件）`);
  if (!c2.ok) console.log(c2.log.split("\n").slice(0, 30).join("\n"));

  // 6) 清单
  await fsp.writeFile(path.join(OUT, "MANIFEST.md"),
    `# apigen — 云枢官方 javadoc 生成的本地 API 树\n\n` +
    `- 来源: ${BASE}（javadoc 站点，静态 HTML）\n` +
    `- 生成: node scripts/apigen/generate.mjs --version=${VERSION}（${new Date().toISOString()}）\n` +
    `- 收录: ${parsed.length} 个接口（6 个 facade 包，官方 javadoc 只文档化 facade 接口）\n` +
    `- 基线: 复制自 stubs/（手写模型桩保留）；引用到但无文档的 com.authine.* 类型共补占位 ${placeholders} 个\n` +
    `- 边界: model/enum 类型的成员官方无文档，占位类无成员；运行时行为以平台为准\n`, "utf8");

  console.log(c1.ok && c2.ok ? "DONE" : "DONE-WITH-ERRORS");
}
main().catch((e) => { console.error("FATAL", e); process.exit(1); });
