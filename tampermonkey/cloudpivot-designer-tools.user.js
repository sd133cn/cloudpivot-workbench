// ==UserScript==
// @name         云枢设计器辅助：模板导出/导入 · 业务规则下载/上传
// @namespace    cloudpivot-js-help
// @version      0.8.5
// @description  表单设计页工具条与业务规则在线开发页都加同款带边框「⬇ 下载 / ⬆ 上传」按钮：表单页下载含自定义 HTML/CSS/JS 的 template-<表单编码>-YYMMDD_HHmmss.html、上传 npm run build-import 产物写回表单草稿；规则页导出与回传业务规则 Java 源码（下载文件名 = <类名>.java）；另修复业务规则编码页调试面板溢出（overflow 设为 auto）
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
    return blocks;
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
    uploadBtn.className = 'btn ant-btn';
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
    downloadBtn.className = 'btn ant-btn';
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
    uploadBtn.className = 'btn ant-btn';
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
    downloadBtn.className = 'btn ant-btn';
    downloadBtn.style.marginRight = '8px';
    downloadBtn.title = '下载当前业务规则 Java 源码 <类名>.java';
    downloadBtn.innerHTML = '<i class="iconfont aufontAll h-icon-all-cloud-download1"></i> 下载';
    downloadBtn.addEventListener('click', () => exportRuleCode(downloadBtn));

    operate.insertBefore(downloadBtn, visBtn);
    operate.insertBefore(uploadBtn, downloadBtn);
    operate.appendChild(fileInput);
  }

  function ensureAll() {
    ensureButtons();
    ensureBizRuleButtons();
    fixDebugPanel();
  }

  ensureAll();
  window.addEventListener('hashchange', ensureAll);
  new MutationObserver(ensureAll).observe(document.documentElement, { childList: true, subtree: true });
})();
