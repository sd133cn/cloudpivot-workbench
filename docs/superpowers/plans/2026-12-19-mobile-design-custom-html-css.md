# 移动端设计显示自定义 HTML/CSS 实施计划

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans (native, this session) to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax.

**Goal:** 在「移动端设计」视图，让在线开发的自定义 HTML（`#att-cal-wrap` 骨架）就地填充显示、自定义 CSS 作用域生效，且不破坏平台原生控件渲染。

**Architecture:** 只改篡改猴脚本 `tampermonkey/cloudpivot-designer-tools.user.js` 的 `injectMobileOverlay`：移动端画布 `.mobile-view-content` 中已存在平台放置的空骨架根（`#att-cal-wrap`），用在线开发干净源码填充其 `innerHTML`；删除「追加 `#cp-mobile-preview` 整表复制叠加层」的兜底分支（重复渲染根源）。CSS 注入沿用现有 `injectDesignCss`（`@scope(.mobile-view)`，回退 `scopeCssByPrefix`）。

**Tech Stack:** 篡改猴 user script（IIFE、纯 ES5+、无依赖）；验证用 ego-browser 驱动用户已开标签页（task space id 0，page p3）。

**Spec:** `docs/superpowers/specs/2026-12-19-mobile-design-custom-html-css-design.md`

## Global Constraints

- 只改 `tampermonkey/cloudpivot-designer-tools.user.js`；不新增依赖；不加测试/Lint/CI（仓库无此配置，AGENTS.md 禁止主动加）。
- 不改动平台原生控件行（`.mobile-view-content` 下 `ant-row-flex` 子节点）。
- 自定义内容源只用干净源码：`readSavedCustomHtml(vm) || blocks.html || lastEditorHtml`（禁止 `readRenderedCustomHtml`，它会过度抓取整棵子树）。
- 幂等：每次注入先移除旧的 `#cp-mobile-preview` 与旧填充，避免重复。
- 锚点缺失时跳过、不追加叠加层（方案 A 兜底决策）。

## Review Focus

- 移动端切回 web端 再切回：不应残留旧 `#cp-mobile-preview` 或重复填充。
- 自定义 CSS 不得波及工具条/左右面板（作用域限定 `.mobile-view`）。
- 无自定义内容（blocks 为空）时移动端应正常显示原生控件、不报错。

---

### Task 1: injectMobileOverlay 改为就地填充、删除叠加层兜底

**Files:**
- Modify: `tampermonkey/cloudpivot-designer-tools.user.js`（`injectMobileOverlay`，约 303-349 行）

**Interfaces:**
- Consumes: `findCustomRoot(root, rootId)`、`findFormDesignVm()`、`readCustomBlocks(vm)`、`extractCustomHtml(source)`、`currentCanvasScope()`、`MOBILE_OVERLAY_ID`、`MOBILE_CANVAS_SEL`。
- Produces: 无新导出（IIFE 内部）；行为变更供 Task 2 验证。

- [ ] **Step 1: 读现状** — 读 `injectMobileOverlay` 现有实现（303-349），确认移动端分支为「找到 mobile root 就填充，否则 append `#cp-mobile-preview`」。

- [ ] **Step 2: 改移动端分支** — 保留「找到 mobile root → `mobileRoot.innerHTML = html` 就地填充」；把 `else { ... append #cp-mobile-preview ... }` 整段替换为「无锚点则直接 return（不追加）」。保留函数开头对旧 `#cp-mobile-preview` 的 `remove()` 清理（幂等）。

- [ ] **Step 3: 确认内容源** — 确认 `injectDesignCss` 第 389 行 `customHtml = readSavedCustomHtml(vm) || blocks.html || lastEditorHtml`（已不含 readRenderedCustomHtml），`injectMobileOverlay` 接收的即此干净源。若否，改之。

- [ ] **Step 4: 语法校验** — `node --check tampermonkey/cloudpivot-designer-tools.user.js`，期望无输出（通过）。

- [ ] **Step 5: Commit** — `git add tampermonkey/cloudpivot-designer-tools.user.js && git commit -m "feat(designer): 移动端就地填充自定义骨架,移除叠加层兜底"`。

### Task 2: 浏览器验证（需用户交回浏览器控制权）

**Files:** 无代码改动；用 ego-browser 在用户已开标签页（space 0 / p3）验证。

- [ ] **Step 1:** 请用户交回浏览器控制权（或说 continue）。
- [ ] **Step 2:** 把最新 user.js 装入篡改猴/注入页面，切到「移动端设计」。
- [ ] **Step 3:** 断言 `.mobile-view-content #att-cal-wrap` 非空（`innerHTML.length>0`）且含日历格；原生 `ant-row-flex` 行仍在；截图存档。
- [ ] **Step 4:** 切「web端设计」再切回「移动端设计」，断言无重复 `#att-cal-wrap`、无 `#cp-mobile-preview`。
- [ ] **Step 5:** 断言工具条/面板未被自定义 CSS 污染（抽查 `#cp-tool-btn-css` 样式仍在）。
