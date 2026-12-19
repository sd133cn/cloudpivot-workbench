// ==UserScript==
// @name         云枢设计器辅助：模板导出/导入 · 业务规则下载/上传
// @namespace    cloudpivot-js-help
// @version      0.9.0
// @description  表单设计页工具条与业务规则在线开发页都加同款带边框「⬇ 下载 / ⬆ 上传」按钮：表单页下载含自定义 HTML/CSS/JS 的 template-<表单编码>-YYMMDD_HHmmss.html、上传 npm run build-import 产物写回表单草稿；规则页导出与回传业务规则 Java 源码（下载文件名 = <类名>.java）；另修复业务规则编码页调试面板溢出（overflow 设为 auto）；并把「在线开发」的自定义 CSS 注入 web端设计画布，使设计区按真实样式渲染（平台设计视图只渲染 HTML、不加载 style 块）
// @match        *://*/admin/*
// @run-at       document-idle
// @noframes
// @grant        none
// ==/UserScript==

(function () {
  'use strict';

  // 框架自带的两个 section 由模板字面量提供，不属于自定义 HTML 区域
  const FRAMEWORK_SECTION_IDS = new Set(['toolbar', 'template']);

  // 在线编辑器 getCodes 依据这三行注释拆 HTML/CSS/JS
  const IMPORT_MARKERS = ['<!--css配置-->', '<!--html配置-->', '<!--自定义事件配置-->'];

  // /admin/#/apps/model/{appCode}/{schemaCode}/form-design/{sheetCode}
  const FORM_DESIGN_HASH = /^#\/apps\/model\/([^/]+)\/([^/]+)\/form-design\/([^/]+)/;

  // /admin/#/apps/model/{appCode}/{schemaCode}/biz-rule-coding/{ruleCode}?isEdit=true&code={ruleCode}&name={规则名}
  const BIZ_RULE_HASH = /^#\/apps\/model\/[^/]+\/[^/]+\/biz-rule-coding\/([^/?#]+)/;

  function formRoute() {
    const m = FORM_DESIGN_HASH.exec(location.hash);
    return m ? { appCode: m[1], sheetCode: m[3] } : null;
  }

  function formCode() {
    const r = formRoute();
    return r ? r.sheetCode : 'unknown';
  }

  // 应用编码：前后端通讯调 /businessRule/invoke 等接口要传 appCode，写进模板供 AI/本地脚本读取
  function appCode() {
    const r = formRoute();
    return r ? r.appCode : '';
  }

  function stamp() {
    const p = (n) => String(n).padStart(2, '0');
    const d = new Date();
    return `${p(d.getFullYear() % 100)}${p(d.getMonth() + 1)}${p(d.getDate())}` +
      `_${p(d.getHours())}${p(d.getMinutes())}${p(d.getSeconds())}`;
  }

  function findFormDesignVm() {
    const appEl = document.querySelector('#app');
    const root = appEl && appEl.__vue__;
    if (!root) return null;
    const queue = [[root, 0]];
    while (queue.length) {
      const [vm, depth] = queue.shift();
      if (depth > 20) continue;
      if (typeof vm.newTemplateExport === 'function' && vm.formData) return vm;
      (vm.$children || []).forEach((child) => queue.push([child, depth + 1]));
    }
    return null;
  }

  function serializeElement(el) {
    const attrs = (el.attrs || []).map((a) => `${a.name}="${a.value}"`).join(' ');
    const inner = el.innerHTML == null ? '' : el.innerHTML;
    return `<${el.tagName}${attrs ? ' ' + attrs + ' ' : ''}>${inner}</${el.tagName}>`;
  }

  // elements 每项为 {tagName, innerHTML, id, attrs}，与平台 draftHtmlJson 同构
  function readCustomBlocks(vm) {
    let els = vm.elements;
    if (!els) {
      const raw = vm.formData.draftHtmlJson || vm.formData.publishedHtmlJson;
      els = raw ? JSON.parse(raw) : [];
    }
    const blocks = { css: null, js: null, html: '' };
    const htmlParts = [];
    (Array.isArray(els) ? els : []).forEach((el) => {
      const tag = (el.tagName || '').toLowerCase();
      if (tag === 'style') {
        blocks.css = el.innerHTML || '';
      } else if (tag === 'script' && el.id === 'customScript') {
        blocks.js = el.innerHTML || '';
      } else if (tag === 'section' && FRAMEWORK_SECTION_IDS.has(el.id)) {
        // 框架占位，跳过
      } else {
        htmlParts.push(serializeElement(el));
      }
    });
    blocks.html = htmlParts.join('\n');
    // 移动端等视图的 vm.elements 不含自定义 <style>，回退到已保存源码里取 css。
    if (blocks.css == null) {
      const keys = ['draftHtmlJson', 'publishedHtmlJson'];
      for (let i = 0; i < keys.length; i++) {
        try {
          const rawEls = JSON.parse(vm.formData[keys[i]] || '[]');
          const st = (Array.isArray(rawEls) ? rawEls : []).find((e) => (e.tagName || '').toLowerCase() === 'style');
          if (st && st.innerHTML) { blocks.css = st.innerHTML; break; }
        } catch (e) { /* 解析失败忽略 */ }
      }
    }
    return blocks;
  }

  // 在线开发编辑器的实时 HTML 源码（Monaco 组件 value）。自定义 HTML 可能嵌在
  // section#template 里，readCustomBlocks 会把 template 当框架跳过而漏掉它；这里直接读源码兜底。
  function findEditorSource(vm) {
    let found = null;
    const queue = [[vm, 0]];
    while (queue.length) {
      const [v, d] = queue.shift();
      if (d > 14) continue;
      for (const bag of [v.$data, v.$props]) {
        if (bag && typeof bag.value === 'string' && /<section[^>]*id="template"/.test(bag.value)) { found = bag.value; break; }
      }
      if (found) break;
      (v.$children || []).forEach((c) => queue.push([c, d + 1]));
    }
    return found;
  }

  // 从源码里挑出自定义 HTML：template 内标签不以 a- 开头、且祖先里没有其它自定义块的最外层元素。
  function extractCustomHtml(source) {
    if (!source) return '';
    const doc = new DOMParser().parseFromString(source, 'text/html');
    const tpl = doc.querySelector('section#template') || doc.body;
    const isFramework = (t) => /^(a-|section$|style$|script$|html$|body$|head$)/.test(t);
    const out = [];
    tpl.querySelectorAll('*').forEach((el) => {
      const t = el.tagName.toLowerCase();
      if (isFramework(t)) return;
      let anc = el.parentElement;
      let nested = false;
      while (anc && anc !== tpl) {
        if (!isFramework(anc.tagName.toLowerCase())) { nested = true; break; }
        anc = anc.parentElement;
      }
      if (!nested) out.push(el.outerHTML);
    });
    return out.join('\n');
  }

  // 平台导出只填 {template}/{scripts}，CSS 与 JS 是硬编码默认值，这里回填表单里的真实内容
  function mergeBlocks(html, blocks, code, appCode) {
    let out = html;
    // 表单编码写进模板，供 npm run build-import 命名导入产物；应用编码供 AI 调前后端通讯接口时读取
    out = out.replace(
      /(<body[^>]*>)/i,
      (open) => `${open}\n<!--cloudpivot-form-code:${code}-->` + (appCode ? `\n<!--cloudpivot-app-code:${appCode}-->` : '')
    );
    if (blocks.css != null) {
      out = out.replace(/(<style[^>]*>)[\s\S]*?(<\/style>)/i, (_, open, close) => open + blocks.css + close);
    }
    if (blocks.js != null) {
      out = out.replace(/(<script[^>]*\bid="customScript"[^>]*>)[\s\S]*?(<\/script>)/i, (_, open, close) => open + blocks.js + close);
    }
    if (blocks.html) {
      out = out.replace(/<!--html配置-->/, (m) => `${m}\n${blocks.html}`);
    }
    return out;
  }

  // 用平台自己的控件序列化器产出完整模板（含自定义 HTML/CSS/JS）
  async function buildMergedTemplate(vm) {
    const res = await fetch('/admin/template.html', { credentials: 'same-origin' });
    if (!res.ok) throw new Error('拉取 /admin/template.html 失败：HTTP ' + res.status);
    const shell = await res.text();
    return mergeBlocks(vm.newTemplateExport().buildTemplateHTML(shell), readCustomBlocks(vm), formCode(), appCode());
  }

  function downloadFile(name, text, type) {
    const url = URL.createObjectURL(new Blob([text], { type: type || 'text/html;charset=utf-8' }));
    const a = document.createElement('a');
    a.href = url;
    a.download = name;
    a.click();
    URL.revokeObjectURL(url);
  }

  async function exportTemplate(span) {
    const vm = findFormDesignVm();
    if (!vm) {
      alert('未找到表单设计组件，请停留在表单设计页后再点。');
      return;
    }
    span.style.opacity = '0.5';
    try {
      downloadFile(`template-${formCode()}-${stamp()}.html`, await buildMergedTemplate(vm));
    } catch (err) {
      alert('导出失败：' + err.message);
    } finally {
      span.style.opacity = '';
    }
  }

  function exportAnchor(box) {
    try {
      const withIcon = box.querySelector('span:has(i.h-icon-all-cloud-download1)');
      if (withIcon) return withIcon;
    } catch (e) {
      // 不支持 :has() 的浏览器退回首个子节点
    }
    return box.firstElementChild;
  }

  function isFormDesignRoute() {
    return location.pathname.startsWith('/admin/') && FORM_DESIGN_HASH.test(location.hash);
  }

  // web端设计画布只渲染 HTML 结构、不加载「在线开发」里的 <style> 块，
  // 导致自定义 HTML 区域以无样式纯文本显示。这里把草稿里的 CSS 注入 head，
  // 使设计区按真实样式渲染。选择器只命中自定义元素（见 AGENTS.md 约束 2），不会污染设计器。
  const DESIGN_CSS_ID = 'cp-design-preview-css';
  // 「预览」按钮（眼睛图标）打开的是独立弹窗 .form-preview，不在 .web-view/.mobile-view 画布内，
  // 上面那份 @scope 限定 CSS 命中不到它，导致预览里自定义 HTML 有结构无样式。
  // 弹窗打开时再注入一份限定到 .form-preview 的 CSS（独立 style id，弹窗关闭即移除）。
  const PREVIEW_CSS_ID = 'cp-preview-css';
  const PREVIEW_SCOPE = '.form-preview';
  let lastPreviewCss = null;
  // 画布根容器：web端设计为 .web-view，移动端设计为 .mobile-view；
  // 工具条 / 左右面板都在其外，限定作用域后自定义 CSS 不会波及它们。
  const MOBILE_OVERLAY_ID = 'cp-mobile-preview';
  let lastDesignCss = null;
  let lastCustomHtml = '';
  // 仅缓存「在线开发」编辑器里的干净自定义 HTML 源码（不含 web 渲染 DOM 的过度抓取）。
  // 切到移动端后编辑器卸载，readSavedCustomHtml/blocks 可能为空，靠它兜底注入。
  let lastEditorHtml = '';
  let lastNumericCustom = '';
  let lastDesignScope = null;
  let designScopeSupported = null;
  // 当前已缓存所属的表单编码：SPA 切表单不刷新页面，模块级缓存会跨表单串页，靠它检测并清空。
  let lastFormCode = '';

  // 自定义 HTML/CSS 的本地持久化（按表单编码隔离）。移动端 fresh 加载时编辑器不挂载、
  // 内存缓存为空，靠它兜底；只在拿到非空值时写入，避免覆盖好数据。
  function formCodeFromRoute() {
    const m = /form-design\/([^/?#]+)/.exec(location.hash || '');
    return m ? m[1] : '';
  }
  function storedCustom() {
    try { return localStorage.getItem('cp-design-html-' + formCodeFromRoute()) || ''; } catch (e) { return ''; }
  }
  function storedCss() {
    try { return localStorage.getItem('cp-design-css-' + formCodeFromRoute()) || ''; } catch (e) { return ''; }
  }
  function saveCustom(html, css) {
    const code = formCodeFromRoute();
    if (!code) return;
    try {
      if (html && html.trim()) localStorage.setItem('cp-design-html-' + code, html);
      if (css && css.trim()) localStorage.setItem('cp-design-css-' + code, css);
    } catch (e) { /* 存储不可用忽略 */ }
  }

  // 跨表单缓存隔离：路由里的表单编码变化时，清空全部内存缓存（上一表单的 HTML/CSS/隐藏记录）
  // 并移除残留节点（移动端叠加层、预览弹窗 CSS），防止新表单的移动端设计渲染出上一表单的内容。
  function resetFormCaches() {
    lastCustomHtml = '';
    lastEditorHtml = '';
    lastNumericCustom = '';
    lastDesignCss = null;
    lastDesignScope = null;
    lastPreviewCss = null;
    hiddenPhantomRows.forEach(function (r) { if (r && r.style) r.style.display = ''; });
    hiddenPhantomRows = [];
    const ov = document.getElementById(MOBILE_OVERLAY_ID);
    if (ov) ov.remove();
    const pe = document.getElementById(PREVIEW_CSS_ID);
    if (pe) pe.remove();
  }

  function currentCanvasScope() {
    if (document.querySelector('.web-view')) return '.web-view';
    if (document.querySelector('.mobile-view')) return '.mobile-view';
    return null;
  }

  // 检测 @scope 支持（Chromium 118+）。用临时样式表读回规则类型判断，失败则回退选择器前缀限定。
  function detectDesignScope() {
    if (designScopeSupported !== null) return designScopeSupported;
    const s = document.createElement('style');
    s.textContent = '@scope(.zz){.yy{color:red}}';
    document.head.appendChild(s);
    designScopeSupported = !!(s.sheet && s.sheet.cssRules.length &&
      s.sheet.cssRules[0].constructor && s.sheet.cssRules[0].constructor.name === 'CSSScopeRule');
    s.remove();
    return designScopeSupported;
  }

  // @scope 不可用时的备选：用浏览器 CSSOM 解析自定义 CSS，把每条选择器前缀限定到画布。
  // 比正则改写可靠：能正确处理 @media/@supports 嵌套、逗号列表、@keyframes/@font-face 原样保留。
  function scopeCssByPrefix(css, scope) {
    const probe = document.createElement('style');
    probe.textContent = css;
    document.head.appendChild(probe);
    const sheet = probe.sheet;
    const out = [];
    if (sheet) walkRules(sheet.cssRules, out, scope);
    probe.remove();
    return out.length ? out.join('\n') : css;
  }

  function walkRules(ruleList, out, scope) {
    const prefix = ':where(' + scope + ') ';
    for (let i = 0; i < ruleList.length; i++) {
      const rule = ruleList[i];
      if (rule.selectorText && rule.style) {
        // 普通样式规则：逐条选择器加前缀（:where() 不提升特异性，保持原级联行为）。
        const sels = rule.selectorText.split(',').map(function (s) {
          return prefix + s.trim();
        });
        out.push(sels.join(', ') + '{' + rule.style.cssText + '}');
      } else if (rule.cssRules) {
        // @media / @supports 等分组规则：递归处理内部，外层条件原样保留。
        const inner = [];
        walkRules(rule.cssRules, inner, scope);
        const head = rule.cssText.slice(0, rule.cssText.indexOf('{'));
        out.push(head + '{' + inner.join('\n') + '}');
      } else {
        // @keyframes / @font-face / @import 等全局规则：原样输出。
        out.push(rule.cssText);
      }
    }
  }

  // 移动端对 type-400 自定义控件只渲染数字 id 占位行（4001、4002…）。
  // 严格判断：仅当自定义 HTML 源码里没有定义该 id 对应控件时才隐藏该占位行；
  // 若 HTML 里确实定义了该 key/id，则视为真实控件、不隐藏。
  let hiddenPhantomRows = [];
  function hidePhantomNumericRows(html, scope) {
    // 回到 web 端时清除之前在移动端隐藏的行（记录在 hiddenPhantomRows），
    // 避免同一节点跨视图复用导致 web 也不显示。
    if (scope !== '.mobile-view') {
      hiddenPhantomRows.forEach(function (r) { if (r && r.style) r.style.display = ''; });
      hiddenPhantomRows = [];
      return;
    }
    const canvas = document.querySelector('.mobile-view-content') || document.querySelector('.mobile-view');
    if (!canvas) return;
    Array.prototype.slice.call(canvas.querySelectorAll('[id]')).forEach(function (el) {
      const id = el.id || '';
      if (!/^\d+$/.test(id)) return; // 只处理纯数字 id 的占位控件
      // 严格判断：HTML 源码里是否定义了该 key/id 的控件
      const defined = html && (html.indexOf('id="' + id + '"') !== -1 || html.indexOf('"' + id + '"') !== -1);
      if (defined) return; // HTML 定义了该控件，不隐藏
      // 找到它作为 canvas 直接子行的容器再隐藏，避免只藏内层
      let row = el;
      while (row.parentElement && row.parentElement !== canvas) row = row.parentElement;
      row.style.display = 'none';
      if (hiddenPhantomRows.indexOf(row) === -1) hiddenPhantomRows.push(row);
    });
  }

  // 移动端插入位置锚点：第一个「HTML 未定义的纯数字 id」占位行在画布上的直接子行。
  // 移动端平台对 type-400 自定义控件会在表单对应位置渲染数字 id 占位行（4001、4002…），
  // 叠加层插到这些行前面，自定义内容即落在与 web 端一致的顺序位置；
  // 占位行本身随后由 hidePhantomNumericRows 隐藏，不会重复渲染。
  function findPlaceholderAnchor(canvas, html) {
    const idEls = canvas.querySelectorAll('[id]');
    for (let i = 0; i < idEls.length; i++) {
      const pid = idEls[i].id || '';
      if (!/^\d+$/.test(pid)) continue;
      if (html && (html.indexOf('id="' + pid + '"') !== -1 || html.indexOf('"' + pid + '"') !== -1)) continue;
      let row = idEls[i];
      while (row.parentElement && row.parentElement !== canvas) row = row.parentElement;
      if (row.parentElement === canvas) return row;
    }
    return null;
  }

  // 占位行可能在叠加层插入后才被平台异步渲染出来：一次性 MutationObserver 盯住画布，
  // 占位行一出现就把 ov 移到它前面（顺序校正），最迟 deadline 自断，不留驻。
  function watchPlaceholderAnchor(canvas, ov, html, deadline) {
    const mo = new MutationObserver(function () {
      if (!ov.isConnected) { mo.disconnect(); return; }
      const anchor = findPlaceholderAnchor(canvas, html);
      if (anchor) {
        canvas.insertBefore(ov, anchor);
        mo.disconnect();
      } else if (Date.now() > deadline) {
        mo.disconnect();
      }
    });
    mo.observe(canvas, { childList: true, subtree: true });
    setTimeout(function () { mo.disconnect(); }, Math.max(0, deadline - Date.now()));
  }

  // 移动端设计器只渲染标准控件、不渲染「在线开发」自定义区域。为不破坏原有移动渲染、
  // 且把自定义 HTML/CSS 显示在对应位置：若移动画布已存在自定义骨架容器（同根 id），
  // 则就地填充其内容；否则插到占位行/子表行前，找不到才追加到画布末尾（只含自定义内容，不重复整表单）。
  function injectMobileOverlay(html, scope) {
    let ov = document.getElementById(MOBILE_OVERLAY_ID);
    const canvas =
      scope === '.mobile-view' && html && html.trim()
        ? document.querySelector('.mobile-view-content') || document.querySelector('.mobile-view')
        : null;
    if (!canvas) {
      if (ov) ov.remove();
      return;
    }
    // 解析自定义源码，取根元素 id
    let rootId = null;
    let rootInner = '';
    try {
      const doc = new DOMParser().parseFromString(html, 'text/html');
      const rootEl = doc.body.firstElementChild;
      if (rootEl) {
        rootId = rootEl.id || null;
        rootInner = rootEl.innerHTML;
      }
    } catch (e) {
      /* ignore */
    }
    // 已注入过（ov 存在）只刷新内容并校正位置；避免重试时先删后插、又被后续重试移除。
    // 位置必须每次校正：首载切移动端时平台占位行可能尚未渲染完，首次插入只能落到兜底位置；
    // 后续显式调用（再次切视图/首载重试）时占位行已就位，靠这里把 ov 移回正确顺序位置。
    if (ov) {
      if (ov.innerHTML !== (html || rootInner)) ov.innerHTML = html || rootInner;
      const anchor = findPlaceholderAnchor(canvas, html);
      if (anchor) canvas.insertBefore(ov, anchor);
      else watchPlaceholderAnchor(canvas, ov, html, Date.now() + 3000);
      return;
    }
    // 骨架锚点（同根 id、且不在 ov 内）就地填充；否则插入独立行到「子表」前。
    const host = rootId ? canvas.querySelector('#' + rootId) : null;
    if (host) {
      if (host.innerHTML !== rootInner) host.innerHTML = rootInner;
      return;
    }
    const holder = document.createElement('div');
    holder.id = MOBILE_OVERLAY_ID;
    holder.style.cssText = 'display:block;width:100%;';
    // 保留根 id（#att-cal-wrap），否则 CSS 里 #att-cal-wrap xxx 选择器匹配不到、样式不生效。
    // 剥离内联 <script>：移动端不执行脚本，避免脚本代码被当作文本渲染露出。
    holder.innerHTML = (html || rootInner).replace(/<script[\s\S]*?<\/script>/gi, '');
    // 插入锚点优先级：自定义控件的数字 id 占位行 > 子表行 > 画布末尾。
    const anchor = findPlaceholderAnchor(canvas, html);
    const rows = Array.prototype.slice.call(canvas.children);
    const zibiao = anchor ? null : rows.find(function (c) { return (c.textContent || '').indexOf('子表') !== -1; });
    if (anchor) canvas.insertBefore(holder, anchor);
    else if (zibiao) canvas.insertBefore(holder, zibiao);
    else canvas.appendChild(holder);
    if (!anchor) watchPlaceholderAnchor(canvas, holder, html, Date.now() + 3000);
  }

  // 页面初始进入「web端设计」时自定义 HTML 已渲染进 .web-view，直接从渲染 DOM 抓取最外层自定义元素
  // （平台控件都带 ant-/h3- 类，自定义裸 HTML 没有），无需进「在线开发」即可缓存。
  function readRenderedCustomHtml() {
    const root = document.querySelector('.web-view-content') || document.querySelector('.web-view');
    if (!root) return '';
    const isPlatform = (el) => {
      if (['SECTION', 'STYLE', 'SCRIPT'].indexOf(el.tagName) !== -1) return true;
      // 平台控件带 ant-/h3- 类。注意：custom.html 经平台 scoped 编译后自定义元素也会带
      // data-v-*，故不能用 data-v 判别平台，否则会把 #att-cal-wrap 等件根误判为平台而剥掉。
      const c = el.className && typeof el.className === 'string' ? el.className : '';
      return /(^|\s)(ant-|h3-)/.test(c);
    };
    const out = [];
    root.querySelectorAll('*').forEach((el) => {
      if (isPlatform(el)) return;
      let anc = el.parentElement;
      let nested = false;
      while (anc && anc !== root) {
        if (!isPlatform(anc)) { nested = true; break; }
        anc = anc.parentElement;
      }
      if (!nested) out.push(el.outerHTML);
    });
    return out.join('\n');
  }

  // 兜底：从已保存的 draft/published HTML 里提取自定义 HTML（extractCustomHtml 会忽略 a-* 平台控件）。
  // 不假定自定义区域只挂在 id==='template' 下，遍历所有带 innerHTML 的元素逐个尝试。
  // 平台给自定义(type-400)控件分配纯数字 id（4001、4002…）。web 端这些控件的 innerHTML 即干净自定义源码，
  // 不依赖具体 id/class，作为「F5 web→移动端（未进在线开发）」的兜底源。
  function readNumericCustom(src) {
    const root = document.querySelector('.web-view-content') || document.querySelector('.web-view');
    if (!root) return '';
    const out = [];
    root.querySelectorAll('[id]').forEach(function (el) {
      const id = el.id || '';
      if (!/^\d+$/.test(id)) return;
      // 严格判断：用户 HTML 源码里若已定义该 key/id，则是真实控件引用，不算自定义；否则才当作自定义控件。
      if (src && (src.indexOf('id="' + id + '"') !== -1 || src.indexOf('"' + id + '"') !== -1)) return;
      out.push(el.innerHTML);
    });
    return out.join('\n');
  }

  function readSavedCustomHtml(vm) {
    const keys = ['draftHtmlJson', 'publishedHtmlJson'];
    for (let i = 0; i < keys.length; i++) {
      try {
        const els = JSON.parse(vm.formData[keys[i]] || '[]');
        const list = Array.isArray(els) ? els : [];
        for (let j = 0; j < list.length; j++) {
          const e = list[j];
          if (!e || !e.innerHTML) continue;
          // 含平台控件（<a-）的元素是整棵模板，extractCustomHtml 会过度抓取；只取纯自定义元素。
          if (e.innerHTML.indexOf('<a-') !== -1) continue;
          const tag = (e.tagName || 'section').toLowerCase();
          const ex = extractCustomHtml('<' + tag + (e.id ? ' id="' + e.id + '"' : '') + '>' + e.innerHTML + '</' + tag + '>');
          if (ex) return ex;
        }
      } catch (e) { /* 解析失败忽略 */ }
    }
    return '';
  }

  // 「预览」弹窗打开时注入自定义 CSS：作用域限定到 .form-preview，独立 style id，弹窗关闭即移除。
  // 由 injectDesignCss（MutationObserver / hashchange 驱动）调用；弹窗关闭后下一次调用清理残留。
  // 预览弹窗里平台已渲染自定义 HTML，这里只补 CSS，不涉及 HTML 注入。
  function injectPreviewCss(css) {
    let el = document.getElementById(PREVIEW_CSS_ID);
    const modal = document.querySelector(PREVIEW_SCOPE);
    if (!modal || !css || !css.trim()) {
      if (el) el.remove();
      lastPreviewCss = null;
      return;
    }
    if (css === lastPreviewCss && el) return;
    lastPreviewCss = css;
    if (!el) {
      el = document.createElement('style');
      el.id = PREVIEW_CSS_ID;
      document.head.appendChild(el);
    }
    el.textContent = detectDesignScope()
      ? `@scope (${PREVIEW_SCOPE}) {\n${css}\n}`
      : scopeCssByPrefix(css, PREVIEW_SCOPE);
  }

  function injectDesignCss(withOverlay) {
    if (!isFormDesignRoute()) return;
    // 切表单（hash 变化、页面不重载）时先清空上一表单的缓存，避免新表单串显旧内容。
    const code = formCodeFromRoute();
    if (code !== lastFormCode) { lastFormCode = code; resetFormCaches(); }
    const vm = findFormDesignVm();
    if (!vm) return;
    // 先无论当前视图，尝试从 Monaco 源码 / web 渲染 DOM 提取并缓存自定义 HTML。
    const src = findEditorSource(vm);
    if (src) {
      const ex = extractCustomHtml(src);
      if (ex) {
        lastCustomHtml = ex;
        lastEditorHtml = ex; // 干净源码单独缓存，供移动端兜底
      }
    }
    const rendered = readRenderedCustomHtml();
    if (rendered) lastCustomHtml = rendered;
    const scope = currentCanvasScope();
    if (!scope) return;
    const blocks = readCustomBlocks(vm);
    // 干净源（已保存 draft/published → 控件树 → 编辑器缓存），用于数字 id 自定义控件的严格判定。
    const cleanSrc = readSavedCustomHtml(vm) || blocks.html || lastEditorHtml;
    // 在 web 视图在场时抓取数字 id 自定义控件源码并缓存，供切到移动端后使用（届时 web DOM 已移除）。
    if (scope === '.web-view') { const n = readNumericCustom(cleanSrc); if (n) lastNumericCustom = n; }
    // 叠加层只用「自定义区域源码」：已保存 draft/published → 控件树 → 本会话编辑器缓存。
    // 绝不用 web 渲染 DOM（readRenderedCustomHtml）——它会把无 ant-/h3- 类的布局容器当成自定义根，
    // 连带整棵子树（全部控件）重复铺到移动端。
    // 移动端设计器不渲染自定义骨架、编辑器也不挂载，fresh 加载时内存缓存为空；
    // 故把最近一次拿到的自定义 HTML/CSS 落到 localStorage，按表单编码隔离，供移动端兜底。
    // 链路：已保存 draft/published → 控件树 → 本会话编辑器缓存 → web 渲染 DOM 抓取 → 本地持久化。
    // F5 默认 web端设计时编辑器不挂载，readRenderedCustomHtml 抓到的干净自定义根（lastCustomHtml）
    // 是此时唯一可靠源，故纳入链路，保证「F5→切移动端」全程不进在线开发也能显示。
    // 只用"干净"源：已保存 draft/published → 控件树 → 本会话编辑器缓存。
    // 不用 readRenderedCustomHtml（会把整表单当自定义过度抓取）与 localStorage（删除自定义后残留旧值）。
    // 自定义被删除时三者皆空 → 叠加层移除、移动端恢复纯原生渲染。
    const customHtml = cleanSrc || lastNumericCustom || readNumericCustom(cleanSrc);
    saveCustom(customHtml, blocks.css);
    // 叠加层写入移动画布（Vue 托管容器）会与平台渲染互相触发造成死循环，故只在显式事件
    // （点击视图切换 / 首载）写，MutationObserver 路径只缓存不写。
    if (withOverlay) {
      injectMobileOverlay(customHtml, scope);
      hidePhantomNumericRows(customHtml, scope);
    }
    const css = blocks.css || storedCss();
    // 预览弹窗注入与设计器画布注入相互独立：即便下面设计器幂等提前 return，预览弹窗也要处理。
    injectPreviewCss(css);
    if (!css || !css.trim()) return;
    if (css === lastDesignCss && scope === lastDesignScope) return;
    lastDesignCss = css;
    lastDesignScope = scope;
    let el = document.getElementById(DESIGN_CSS_ID);
    if (!el) {
      el = document.createElement('style');
      el.id = DESIGN_CSS_ID;
      document.head.appendChild(el);
    }
    // 优先用 @scope 限定在画布内；不支持时退化为选择器前缀限定，同样只作用于画布。
    el.textContent = detectDesignScope()
      ? `@scope (${scope}) {\n${css}\n}`
      : scopeCssByPrefix(css, scope);
  }

  // 工具条按钮样式自包含：用私有类 cp-dl-btn，不复用平台共享类（btn/ant-btn）。
  // 0.9.0 会把「在线开发」CSS 注入 head，共享类可能被其中的 .ant-btn/button 选择器污染；
  // 私有类特异性高于裸元素选择器、且自定义 CSS 不会命中 .cp-dl-btn，故可免疫。
  const TOOL_BTN_CSS =
    '.cp-dl-btn{display:inline-flex;align-items:center;gap:4px;padding:4px 15px;' +
    'font-size:14px;line-height:1.5715;color:rgba(0,0,0,.85);background:#fff;' +
    'border:1px solid #d9d9d9;border-radius:2px;cursor:pointer;transition:all .2s;}' +
    '.cp-dl-btn:hover{color:#40a9ff;border-color:#40a9ff;}' +
    '.cp-dl-btn:active{color:#096dd9;border-color:#096dd9;}';

  function ensureToolBtnStyle() {
    if (document.getElementById('cp-tool-btn-css')) return;
    const el = document.createElement('style');
    el.id = 'cp-tool-btn-css';
    el.textContent = TOOL_BTN_CSS;
    document.head.appendChild(el);
  }

  // 平台 parseHTML 只在「在线开发」视图里生效，导入前先把视图切过去
  async function ensureEditorView(vm) {
    if (!vm.isEditorView) {
      await vm.setView({ target: { value: 'editor' } });
    }
    await vm.$nextTick();
    const editor = vm.$refs.editor;
    if (editor) await settleEditorCodes(editor);
    return editor;
  }

  // 进入在线开发时，平台会用当前表单内容异步重生成编辑器代码；等它稳定，否则会把导入内容覆盖掉
  async function settleEditorCodes(editor) {
    let last = null;
    for (let i = 0; i < 30; i++) {
      await new Promise((resolve) => setTimeout(resolve, 100));
      const current = editor.codes.html;
      if (current && current === last) return;
      last = current;
    }
  }

  function restoreCodes(editor, snapshot) {
    Object.keys(snapshot).forEach((key) => { editor.codes[key] = snapshot[key]; });
  }

  // 只数带 key 的控件标签：容器/子表列/按钮组都算控件，与「设计区顶层控件数」不是一回事
  function countControlKeys(html) {
    const keys = new Set();
    (html.match(/\bkey="([^"]+)"/gi) || []).forEach((attr) => {
      keys.add(attr.replace(/\bkey="([^"]+)"/i, '$1'));
    });
    return keys.size;
  }

  function fileFormCode(text) {
    const m = /<!--cloudpivot-form-code:([^>]+?)-->/.exec(text);
    return m ? m[1].trim() : '';
  }

  function dialogRow(text, css) {
    const row = document.createElement('div');
    row.textContent = text;
    row.style.cssText = css;
    return row;
  }

  /**
   * 通用确认框：警告用红色块显示，确认按钮默认不聚焦（有警告时置灰）
   * 动态内容一律走 textContent，避免文件内容注入页面
   */
  function showConfirmDialog({ title, rows, warnings, note, okText }) {
    return new Promise((resolve) => {
      const overlay = document.createElement('div');
      overlay.style.cssText =
        'position:fixed;inset:0;background:rgba(0,0,0,.45);z-index:100000;' +
        'display:flex;align-items:center;justify-content:center;';

      const box = document.createElement('div');
      box.style.cssText =
        'background:#fff;border-radius:6px;width:520px;max-width:90vw;' +
        'box-shadow:0 10px 32px rgba(0,0,0,.35);font-size:14px;color:#333;overflow:hidden;';

      const head = dialogRow(title, 'padding:14px 18px;font-size:16px;font-weight:600;border-bottom:1px solid #eee;');
      box.appendChild(head);

      warnings.forEach((msg) => {
        box.appendChild(dialogRow(
          '⚠ ' + msg,
          'margin:12px 18px;padding:10px 12px;background:#fff1f0;border:1px solid #ffa39e;' +
          'border-radius:4px;color:#cf1322;line-height:1.6;'
        ));
      });

      const body = document.createElement('div');
      body.style.cssText = 'padding:4px 18px 14px;';
      rows.forEach((line) => body.appendChild(dialogRow(line, 'line-height:1.9;')));
      if (note) body.appendChild(dialogRow(note, 'margin-top:8px;color:#888;line-height:1.9;'));
      box.appendChild(body);

      const footer = document.createElement('div');
      footer.style.cssText = 'padding:12px 18px;border-top:1px solid #eee;text-align:right;';
      const cancel = document.createElement('button');
      cancel.textContent = '取消';
      cancel.style.cssText = 'margin-left:12px;padding:6px 18px;cursor:pointer;';
      const ok = document.createElement('button');
      ok.textContent = okText;
      ok.style.cssText =
        `margin-left:12px;padding:6px 18px;cursor:pointer;color:#fff;border:none;` +
        `background:${warnings.length ? '#d9d9d9' : '#1890ff'};border-radius:4px;`;
      footer.appendChild(cancel);
      footer.appendChild(ok);
      box.appendChild(footer);
      overlay.appendChild(box);

      const close = (value) => {
        document.removeEventListener('keydown', onKey);
        overlay.remove();
        resolve(value);
      };
      const onKey = (ev) => {
        if (ev.key === 'Escape') close(false);
      };
      cancel.addEventListener('click', () => close(false));
      ok.addEventListener('click', () => close(true));
      overlay.addEventListener('click', (ev) => {
        if (ev.target === overlay) close(false);
      });
      document.addEventListener('keydown', onKey);
      cancel.focus();

      document.body.appendChild(overlay);
    });
  }

  function showImportDialog({ pageCode, fileCode, stats, warnings }) {
    return showConfirmDialog({
      title: '导入模板',
      warnings,
      rows: [
        `当前表单编码: ${pageCode}`,
        `文件表单编码: ${fileCode || '（文件里没有编码标记）'}`,
        ...stats
      ],
      note: '导入只更新「在线开发」里的草稿，需自行点击「保存」才会持久化。',
      okText: '确认导入'
    });
  }

  async function importTemplate(file, span) {
    const vm = findFormDesignVm();
    if (!vm) {
      alert('未找到表单设计组件，请停留在表单设计页后再点。');
      return;
    }
    span.style.opacity = '0.5';
    let editor = null;
    let snapshot = null;
    try {
      const text = await file.text();
      const missing = IMPORT_MARKERS.filter((m) => !text.includes(m));
      if (missing.length) {
        throw new Error(`文件里缺少 ${missing.join('、')}，请选 npm run build-import 产出的导入文件。`);
      }

      editor = await ensureEditorView(vm);
      if (!editor || typeof editor.getCodes !== 'function' || typeof editor.parse !== 'function') {
        throw new Error('未取到在线开发编辑器（getCodes/parse 不可用），平台版本可能已变更。');
      }

      snapshot = JSON.parse(JSON.stringify(editor.codes));
      const beforeCount = Object.keys(vm.controls || {}).length;

      editor.getCodes(text);
      if (!editor.codes.html.includes('id="template"')) {
        restoreCodes(editor, snapshot);
        throw new Error('文件解析后没有 section id="template"，请确认选的是本表单的导入文件。');
      }

      const pageCode = formCode();
      const fileCode = fileFormCode(text);
      const warnings = [];
      if (pageCode === 'unknown') {
        warnings.push('当前页面路由里取不到表单编码，无法核对文件是否属于本表单。');
      } else if (!fileCode) {
        warnings.push('文件里没有表单编码标记，无法核对文件是否属于本表单。');
      } else if (fileCode !== pageCode) {
        warnings.push(`表单编码不一致：文件 ${fileCode} ≠ 当前页面 ${pageCode}，导入会覆盖当前表单的草稿。`);
      }

      const confirmed = await showImportDialog({
        pageCode,
        fileCode,
        warnings,
        // 左右两侧同一口径：snapshot 是导入前编辑器里的当前表单内容
        stats: [
          `平台控件（带key）：${countControlKeys(snapshot.html)} 个 → 平台控件（带key）：${countControlKeys(editor.codes.html)} 个`,
          `HTML: ${snapshot.html.length} 字符 → HTML: ${editor.codes.html.length} 字符`,
          `CSS : ${snapshot.css.length} 字符 → CSS : ${editor.codes.css.length} 字符`,
          `JS  : ${snapshot.javascript.length} 字符 → JS  : ${editor.codes.javascript.length} 字符`
        ]
      });
      if (!confirmed) {
        restoreCodes(editor, snapshot);
        return;
      }

      // 先单独解析一次拿失败原因：vm.parseHTML 内部吞掉解析异常，不会抛出
      await editor.parse();
      await vm.parseHTML();

      const afterCount = Object.keys(vm.controls || {}).length;
      alert(`导入完成：设计区顶层控件 ${beforeCount} → ${afterCount} 个。\n切回「web端设计」核对后点击「保存」。`);
    } catch (err) {
      if (editor && snapshot) restoreCodes(editor, snapshot);
      alert('导入失败：' + (err && err.message ? err.message : err));
    } finally {
      span.style.opacity = '';
    }
  }

  function ensureButtons() {
    if (!isFormDesignRoute()) return;
    const box = document.querySelector('.options-box');
    if (!box || box.querySelector('[data-cp-local-export]')) return;

    const fileInput = document.createElement('input');
    fileInput.type = 'file';
    fileInput.accept = '.html,.htm';
    fileInput.style.display = 'none';

    // 与业务规则侧「下载/上传」同款式：带边框 ant 按钮、同一间距与图标，两页观感一致
    const uploadBtn = document.createElement('button');
    uploadBtn.type = 'button';
    uploadBtn.setAttribute('data-cp-local-import', '');
    uploadBtn.className = 'cp-dl-btn';
    uploadBtn.style.marginRight = '8px';
    uploadBtn.title = '导入 dist/template-<表单编码>-import.html（更新 HTML/CSS/JS 草稿，保存仍需手动点击）';
    uploadBtn.innerHTML = '<i class="iconfont aufontAll h-icon-all-cloud-upload1"></i> 上传';
    uploadBtn.addEventListener('click', () => fileInput.click());

    fileInput.addEventListener('change', (ev) => {
      const file = ev.target.files && ev.target.files[0];
      ev.target.value = '';
      if (file) importTemplate(file, uploadBtn);
    });

    const downloadBtn = document.createElement('button');
    downloadBtn.type = 'button';
    downloadBtn.setAttribute('data-cp-local-export', '');
    downloadBtn.className = 'cp-dl-btn';
    downloadBtn.style.marginRight = '8px';
    downloadBtn.title = '导出 template-<表单编码>-YYMMDD_HHmmss.html（含自定义 HTML/CSS/JS，供本地 npm run extract）';
    downloadBtn.innerHTML = '<i class="iconfont aufontAll h-icon-all-cloud-download1"></i> 下载';
    downloadBtn.addEventListener('click', () => exportTemplate(downloadBtn));

    const anchor = exportAnchor(box);
    box.insertBefore(downloadBtn, anchor);
    box.insertBefore(uploadBtn, downloadBtn);
    box.appendChild(fileInput);
  }

  /* ---------------- 业务规则在线开发页：Java 源码 下载 / 上传 ---------------- */

  function isBizRuleRoute() {
    return location.pathname.startsWith('/admin/') && BIZ_RULE_HASH.test(location.hash);
  }

  function bizRuleCode() {
    const m = BIZ_RULE_HASH.exec(location.hash);
    return m ? m[1] : '';
  }

  // 调试面板修复：调试面板与业务规则「在线开发」同一页，直接复用 isBizRuleRoute()——
  // 只锚定固定段 /admin/ + #/apps/model/*/*/biz-rule-coding/*，应用/表单/规则编码全是通配，不绑定任何域名。
  // 1) overflow 置 auto；
  // 2) 变量面板与调用栈面板之间的可拖拽分界线只改外层 .debug_service_panel 高度，
  //    内层 .debug_service_variable_content 高度不跟随 → 可视内容没变多。
  //    把面板改成 flex 纵向容器、内容区 flex:1 + min-height:0，内容区高度即自动跟随面板高度，
  //    拖动分界线时无需任何 JS 重算（CSS 布局实时生效）。
  function fixDebugPanel() {
    if (!isBizRuleRoute()) return;
    const panel = document.querySelector('.debug_service_variable.debug_service_panel');
    if (!panel) return;
    // style.overflow = 'auto !important' 会被 CSSOM 静默忽略，必须走 setProperty 才能带上 important
    panel.style.setProperty('overflow', 'auto', 'important');
    panel.style.setProperty('display', 'flex', 'important');
    panel.style.setProperty('flex-direction', 'column', 'important');
    const content = panel.querySelector('.debug_service_variable_content');
    if (content) {
      // flex-basis 用平台 CSS 原固定值 380px：空闲（面板高度 auto、由内容撑出）时保持 380 不变；
      // 拖分界线后平台给面板写行内高度，grow:1 让内容区填满面板剩余空间，shrink:1 随面板缩小。
      // 注意不能用 flex:1 1 auto——内容区自然高度是 0（树为空），空闲时面板会塌成标题高。
      content.style.setProperty('flex', '1 1 380px', 'important');
      content.style.setProperty('min-height', '0', 'important');
      content.style.setProperty('overflow', 'auto', 'important');
    }
  }

  // 业务规则页顶栏组件（含 fileData / webIDEService）
  function findTopBarVm() {
    const appEl = document.querySelector('#app');
    const root = appEl && appEl.__vue__;
    if (!root) return null;
    const queue = [[root, 0]];
    while (queue.length) {
      const [vm, depth] = queue.shift();
      if (depth > 30) continue;
      if (vm.$options && vm.$options.name === 'TopBar' && vm.fileData && vm.fileData.webIDEService) return vm;
      (vm.$children || []).forEach((child) => queue.push([child, depth + 1]));
    }
    return null;
  }

  // 编辑器 Monaco 模型（uri 形如 file:///app/<类名>.java）；平台老版本 monaco 没有 getEditors，只能取模型
  function findRuleModel(vm) {
    const monaco = window.monaco;
    if (!monaco || !monaco.editor || typeof monaco.editor.getModels !== 'function') return null;
    const models = monaco.editor.getModels() || [];
    if (!models.length) return null;
    const name = vm && vm.fileData ? vm.fileData.curClassName : '';
    return models.find((m) => name && m.uri && m.uri.toString().indexOf(name) !== -1) || models[0];
  }

  // 当前编辑器代码：优先 Monaco 模型（实时），退回 fileData.scriptBuffer / curFileInfo.content
  function currentRuleCode(vm, model) {
    if (model && typeof model.getValue === 'function') {
      const v = model.getValue();
      if (v) return v;
    }
    const fd = vm && vm.fileData;
    return (fd && (fd.scriptBuffer || (fd.curFileInfo && fd.curFileInfo.content))) || '';
  }

  // 平台编译检查接口：body 只接受 {code, content}（多传字段会报 10005 非法的参数）
  async function compileRuleCode(vm, code) {
    try {
      const res = await vm.fileData.webIDEService.compile({ code: vm.fileData.curClassName, content: code });
      if (!res) return null;
      const data = typeof res === 'string' ? JSON.parse(res) : res;
      if (data.errcode !== 0) return '接口返回：' + (data.errmsg || data.errcode);
      if (data.data && data.data.success === false) {
        const errors = data.data.errors;
        const one = (e) => {
          if (e == null) return '';
          if (typeof e === 'string') return e;
          const msg = e.message || e.msg || e.errorMessage || e.errmsg || JSON.stringify(e);
          const pos = [e.line, e.lineNumber, e.row].find((x) => x != null);
          const col = [e.column, e.columnNumber, e.col].find((x) => x != null);
          return pos != null ? `第 ${pos} 行${col != null ? ' 第 ' + col + ' 列' : ''}：${msg}` : String(msg);
        };
        return Array.isArray(errors) ? errors.map(one).join('\n') : (errors ? one(errors) : '编译失败（未返回明细）');
      }
      return null;
    } catch (e) {
      return null; // 编译检查失败不阻断导入
    }
  }

  async function exportRuleCode(btn) {
    const vm = findTopBarVm();
    const model = vm ? findRuleModel(vm) : null;
    const code = vm ? currentRuleCode(vm, model) : '';
    if (!code) {
      alert('未取到业务规则代码，请在业务规则「在线开发」代码页使用。');
      return;
    }
    btn.style.opacity = '0.5';
    try {
      // 文件名 = 类名.java（Java 要求 public 类名与文件名一致；放进 bizrule/ 源码根后
      // VS Code 才有完整语义提示，带时间戳的文件名会触发 public 类名不匹配报错）
      const name = (vm.fileData.curClassName || `MDL${bizRuleCode()}Handler`) + '.java';
      downloadFile(name, code, 'text/plain;charset=utf-8');
    } finally {
      btn.style.opacity = '';
    }
  }

  async function importRuleCode(file, btn) {
    const vm = findTopBarVm();
    if (!vm) {
      alert('未找到业务规则顶栏组件，请停留在业务规则「在线开发」代码页后再点。');
      return;
    }
    const model = findRuleModel(vm);
    if (!model) {
      alert('未找到代码编辑器（Monaco 模型）。若当前是「可视化方式」流程图视图，请先切到在线开发代码页。');
      return;
    }
    btn.style.opacity = '0.5';
    try {
      const text = await file.text();
      if (!/\bpackage\s+[\w.]+/.test(text) || !/\bclass\s+\w+/.test(text)) {
        throw new Error('文件不像 Java 源码（缺 package/class），请选业务规则的 .java 文件。');
      }

      const before = model.getValue();
      const className = vm.fileData.curClassName || '';
      const warnings = [];
      // isEdit 路由参数不做检查：实测 isEdit=false 的编辑页同样可编辑可保存（2026-12-04）
      if (className && file.name.indexOf(className) === -1) {
        warnings.push(`文件名不含当前类名 ${className}，确认选的是本业务规则的 .java 文件。`);
      }

      const confirmed = await showConfirmDialog({
        title: '上传业务规则代码',
        warnings,
        rows: [
          `业务规则: ${vm.fileData.webIDEService.businessRuleName || ''}（${bizRuleCode()}）`,
          `目标类: ${className}.java`,
          `文件: ${file.name}`,
          `代码: ${before.length} 字符 → ${text.length} 字符`
        ],
        note: '上传会整体替换编辑器代码，平台会自动保存草稿（无需点保存）；生效仍需点击「发布」。',
        okText: '确认上传'
      });
      if (!confirmed) return;

      // 编辑器 EOL 多为 CRLF：先按模型口径归一换行，写入后校验才可比
      const eol = model.getEOL && model.getEOL() === '\r\n' ? '\r\n' : '\n';
      const normalized = text.replace(/\r\n/g, '\n').replace(/\r/g, '\n').split('\n').join(eol);
      // 编辑器会自动去掉行尾空白，比对口径与之对齐（否则纯换行差异会误报）
      const norm = (s) => s.replace(/\r\n/g, '\n').replace(/\r/g, '\n').split('\n').map((l) => l.replace(/\s+$/, '')).join('\n');

      // applyEdits 触发平台自己的 change 监听 -> scriptBuffer 更新 + 自动保存（POST saveSourceCode）
      model.applyEdits([{ range: model.getFullModelRange(), text: normalized }]);
      const verifyWarn = norm(model.getValue()) === norm(normalized) ? '' : '（编辑器写入后校验存在细微差异，请核对编辑器内容）';

      const compileErr = await compileRuleCode(vm, text);
      if (compileErr) {
        alert(`代码已写入并自动保存，但编译检查未通过：\n${compileErr}${verifyWarn}`);
      } else {
        alert('上传完成：代码已写入编辑器并自动保存草稿，点击「发布」生效。' + verifyWarn);
      }
    } catch (err) {
      alert('上传失败：' + (err && err.message ? err.message : err));
    } finally {
      btn.style.opacity = '';
    }
  }

  function ensureBizRuleButtons() {
    if (!isBizRuleRoute()) return;
    const operate = document.querySelector('.logic-designer-top-bar-operate');
    if (!operate || operate.querySelector('[data-cp-java-export]')) return;
    const visBtn = [...operate.querySelectorAll('button')].find(
      (b) => (b.textContent || '').indexOf('可视化') !== -1
    );
    if (!visBtn) return; // 等顶栏渲染完成

    const fileInput = document.createElement('input');
    fileInput.type = 'file';
    fileInput.accept = '.java';
    fileInput.style.display = 'none';

    const uploadBtn = document.createElement('button');
    uploadBtn.type = 'button';
    uploadBtn.setAttribute('data-cp-java-import', '');
    uploadBtn.className = 'cp-dl-btn';
    uploadBtn.style.marginRight = '8px';
    uploadBtn.title = '上传业务规则 .java 源码，整体替换编辑器代码（平台自动保存草稿，生效需点「发布」）';
    uploadBtn.innerHTML = '<i class="iconfont aufontAll h-icon-all-cloud-upload1"></i> 上传';
    uploadBtn.addEventListener('click', () => fileInput.click());

    fileInput.addEventListener('change', (ev) => {
      const file = ev.target.files && ev.target.files[0];
      ev.target.value = '';
      if (file) importRuleCode(file, uploadBtn);
    });

    const downloadBtn = document.createElement('button');
    downloadBtn.type = 'button';
    downloadBtn.setAttribute('data-cp-java-export', '');
    downloadBtn.className = 'cp-dl-btn';
    downloadBtn.style.marginRight = '8px';
    downloadBtn.title = '下载当前业务规则 Java 源码 <类名>.java';
    downloadBtn.innerHTML = '<i class="iconfont aufontAll h-icon-all-cloud-download1"></i> 下载';
    downloadBtn.addEventListener('click', () => exportRuleCode(downloadBtn));

    operate.insertBefore(downloadBtn, visBtn);
    operate.insertBefore(uploadBtn, downloadBtn);
    operate.appendChild(fileInput);
  }

  function ensureAll() {
    ensureToolBtnStyle();
    ensureButtons();
    ensureBizRuleButtons();
    fixDebugPanel();
    injectDesignCss(false);
  }

  ensureAll();
  window.addEventListener('hashchange', ensureAll);
  new MutationObserver(ensureAll).observe(document.documentElement, { childList: true, subtree: true });
  // 视图切换（web端/移动端）不改变 hash，MutationObserver 路径又故意不写叠加层（防死循环），
  // 故用委托 click 在切换后延迟显式写一次叠加层。向上找最多 3 层匹配文本，避免按钮内层有图标/子节点时漏判。
  document.addEventListener('click', function (e) {
    var el = e.target;
    for (var i = 0; i < 3 && el; i++) {
      var txt = (el.textContent || '').trim();
      if (txt === '移动端设计' || txt === 'web端设计' || txt === '在线开发') {
        // 移动端画布由 Vue 托管，插入后可能被平台重渲染清掉；多次重试保证叠加层存活。
        [500, 1200, 2500, 4000].forEach(function (d) {
          setTimeout(function () { injectDesignCss(true); }, d);
        });
        return;
      }
      el = el.parentElement;
    }
  }, true);
})();
