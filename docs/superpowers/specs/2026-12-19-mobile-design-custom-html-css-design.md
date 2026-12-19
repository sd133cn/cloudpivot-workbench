# 移动端设计显示自定义 HTML/CSS — 设计（已批准方案 A）

## 意图与为什么
「移动端设计」视图目前只渲染平台原生控件（原生手机 UI），不显示在线开发里的自定义 HTML（`#att-cal-wrap` 日历骨架）与自定义 CSS。目标：在不破坏原生渲染的前提下，让自定义内容在正确 DOM 位置显示。web端设计 已完成，不在本次范围。

## 目标 / 非目标
- 目标：移动端画布中，自定义骨架容器被填充真实内容；自定义 CSS 以作用域限定方式注入并生效；原生控件行保持平台原样。
- 非目标：不重渲染/替换原生控件；不追加整表复制的叠加层（旧 `#cp-mobile-preview` 方案已否）；不改平台逻辑；不新增依赖。

## 约束
- 只改 `tampermonkey/cloudpivot-designer-tools.user.js`。
- 移动端画布为 `.mobile-view-content`；原生控件行为其下 `ant-row-flex` 子节点，不得改动。
- 自定义骨架根 id 为 `att-cal-wrap`（内部含 `att-cal-grid` 等），在移动端 DOM 中以**空容器**存在，可作就地填充锚点。

## 方案（已选 A）
- **A. 就地填充 + 作用域 CSS**：在 `.mobile-view-content` 内定位已存在的骨架根，用在线开发源（`vm.elements`/`draftHtmlJson` 的自定义 HTML）填充其 `innerHTML`；自定义 CSS 经 `@scope(.mobile-view-content)` 限定后注入 `<head>`。原生行不动。
- B. 追加叠加层（旧法）：整表复制、位置错误、破坏原生布局 — 否。
- C. 纯 CSS：无法注入内容 — 否。

## 已定决策
- 锚点：移动端画布中已存在的骨架根（`#att-cal-wrap`）。
- 内容源：在线开发 `vm.elements` / `formData.draftHtmlJson` 的自定义 HTML（与 web端 同源）。
- CSS 作用域：`@scope (.mobile-view-content)`，不支持时回退前缀限定（复用现有 `scopeCssByPrefix`）。
- 兜底（builder 决策）：若画布中找不到骨架锚点，则跳过、不追加叠加层（避免重复渲染）。

## 留给实现
- 在 `injectMobileOverlay` 中实现锚点定位、就地填充、CSS 注入与去重（重复注入需幂等：先移除旧的注入节点/样式再写）。
