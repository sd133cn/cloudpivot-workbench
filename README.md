# 云枢本地开发脚手架（表单前端 + 业务规则 Java）

用于奥哲云枢（Authine CloudPivot）低代码平台的本地开发工具库，一个仓库承载两块工作区：**表单前端自定义**（HTML/CSS/JS + TypeScript 类型辅助，VSCode 智能提示 + AI Agent 编程）与**业务规则 Java**（篡改猴下载/上传 + `javac` 本地编译校验）。两块互不干扰，共用同一份篡改猴脚本与一份 `AGENTS.md`。

> 仓库名 `cloudpivot-js-help` 延续历史；业务规则（Java）部分于 2026-12-15 自原独立仓库 `D:\Code\cloudpivot-java-help`（Eclipse 工作台形态、无 git 历史）并入本仓库 `java/` 目录，该副本延续其"脱敏母版"定位：不携带内网地址、真实 webhook id、真实表单编码（以占位符表示），在副本里配置真实值时不要写回母版。

---

## 环境准备

### 1. 安装 Node.js（前端脚本 + API 桩生成器需要）

Windows：访问 [Node.js 官网](https://nodejs.org/) 下载 LTS（v18 或更高），一路下一步，命令行验证：

```bash
node -v    # 应显示 v18.x.x 或更高
npm -v     # 应显示 9.x.x 或更高
```

macOS：`brew install node`；Linux（Ubuntu/Debian）：`curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -` + `sudo apt-get install -y nodejs`（CentOS/RHEL 用 rpm.nodesource.com + yum）。

### 2. 安装 JDK（仅业务规则 Java 需要）

业务规则运行在云枢服务端，本地只需要 **JDK 8 以上**的 `javac` 做编译校验（`check.ps1` 以 `--release 8` 对齐引擎语法）。

1. 下载 [JDK](https://adoptium.net/)（Temurin 21 推荐），安装时勾选「Add to PATH」；
2. 打开 PowerShell 验证：`javac -version`（应显示 8 以上）、`pwsh -version`（校验脚本需 PowerShell 5+，Windows 自带）。

### 3. 安装编辑器

- **VSCode**（推荐）：[下载地址](https://code.visualstudio.com/)；业务规则 Java 代码需扩展包 **"Extension Pack for Java"**（微软官方，含语言服务器）获得补全与实时红线。
- **AI 编程工具**：OpenCode、DeepSeek Harness、Qoder、Zcode、Trae 等会自动载入仓库根 `AGENTS.md` 并按指引加载对应 skill（`cloudpivot-form-dev` / `cloudpivot-bizrule-java`），无需点名文件。

### 4. 安装篡改猴（Tampermonkey）+ 本地脚本（只装一个，两块服务都能用）

`tampermonkey/cloudpivot-template-export.user.js` 一份脚本提供全部四个按钮：**表单设计页**「本地模板 / 导入模板」（服务第一部分 JS 二开），**业务规则在线开发页**「下载 / 上传」（服务第二部分 Java 二开）。三步：**装篡改猴插件 → 开启「允许用户脚本」→ 拖入本地脚本**。以 Edge 为例，完整图文教程见 [Edge浏览器安装篡改猴插件和添加脚本](https://blog.csdn.net/u010161190/article/details/171362696)。

**安装篡改猴插件**：Edge 右上角菜单 →「获取 Microsoft Edge 扩展」→ 搜索「篡改猴」→ 扩展详情页「安装」→「添加扩展」；把篡改猴固定到工具栏。

**开启「允许用户脚本」**（Edge / Chrome 新版篡改猴是 MV3 扩展，不开这个开关脚本不会注入页面）：`edge://extensions/` → 篡改猴「详细信息」→ 勾选**「允许用户脚本」**（需要无痕/InPrivate 里也用脚本的，同时勾选「在 InPrivate 中允许」）。这一步是装完后「按钮不出现」的最常见原因，勾完刷新云枢页面即可；Firefox 的篡改猴没有这个开关。

**添加本地脚本**：篡改猴图标 →「管理面板」→ 把 `tampermonkey/cloudpivot-template-export.user.js` 从资源管理器拖进面板 → 点「安装」；回到管理面板确认开关启用。Chrome / Edge / Firefox 入口一致。

---

# 第一部分：表单前端（HTML / CSS / JS）

面向云枢表单「自定义 HTML」二开：本地维护 `src/custom.html/css/js` 三件套 + TypeScript 类型提示，改完复制到云枢编辑窗口或用「导入模板」写回。

## 快速开始

1. **获取脚手架**：`git clone http://github.com/sd133cn/cloudpivot-js-help.git` → `cd cloudpivot-js-help` → `npm install`；
2. **导出云枢模板**：在云枢平台设计表单后，到表单设计页点「**本地模板**」，得到 `template-<表单编码>-YYMMDD_HHmmss.html`，复制为项目根目录的 `template.html`。云枢自带的「导出」按钮只导出控件 HTML，表单里已写的 CSS / JS / 自定义 HTML 会被丢掉，请核对产物里 `<style>` 与 `<script id="customScript">` 是否为真实内容。![云枢导出HTML模板位置示意](assets/cloudpivot-export-html.png)
3. **生成类型定义**：`npm run extract`（也可直接解析导出文件 `npm run extract -- <文件>`）生成 `src/custom.html`、`src/custom.css`、`src/custom.js`（checkJs 提供类型补全）、`src/custom-types.d.ts`。

## 浏览器脚本：云枢导入 / 导出

云枢自带的「导出」按钮只产出控件 HTML；`tampermonkey/cloudpivot-template-export.user.js` 补上这一段，在表单设计页工具条上加「本地模板」和「导入模板」两个按钮（路由形如 `/admin/#/apps/model/{应用编码}/{模型编码}/form-design/{表单编码}`）。装好脚本后打开任意表单的设计页，云枢自带「导出」图标左边会多出两个：

```
…  ⬆ 导入模板   ⬇ 本地模板   ⬇ 导出（云枢自带） …
```

![表单设计页工具条上的「导入模板」「本地模板」按钮](assets/cloudpivot-toolbar-buttons.png)

### ⬇ 本地模板（导出到本地）

点一下即下载 `template-<表单编码>-YYMMDD_HHmmss.html`，控件部分与云枢自带导出一致，另外补齐：`<style>` 当前 CSS、`<script id="customScript">` 当前 JS、`<!--html配置-->` 之后的自定义 HTML 区域、`<body>` 后一行 `<!--cloudpivot-form-code:表单编码-->`（供 `npm run build-import` 命名）。拿到文件后覆盖 `template.html` 再 `npm run extract`，或不覆盖直接 `npm run extract -- template-xxx.html`。

### ⬆ 导入模板（从本地写回云枢）

先 `npm run build-import` 产出 `dist/template-<表单编码>-import.html`（表单编码取自标记；旧导出文件没有这行标记时用 `npm run build-import -- --code=MDL202611214110` 手动指定）。点「导入模板」选中该文件，脚本会：自动切「在线开发」视图等内容稳定 → 用平台解析器拆出 HTML/CSS/JS 更新控件树与 `elements` → 弹确认框显示表单编码核对与导入前后对比 → **编码对不上时确认框顶部红字警告、按钮置灰** → 取消或解析失败回滚。

![导入确认框：表单编码核对 + HTML/CSS/JS 大小对比](assets/cloudpivot-import-dialog.png)

> **导入只更新草稿**，核对无误后仍需手动点「保存」，发布由人点击。导入产物只用于同一表单，不要跨模型套用。

## 使用场景

### 场景一：VSCode 智能提示

`npm run dev` 开启类型检查后，`this.` / `data.` 自动补全控件 key、属性（`value`/`display`/`required`…）、方法参数（子表 `appendRow`/`getCell` 等），类型错误实时红线。类型覆盖**运行时控件 API**（见 `types/controls.d.ts`）；表单设计器里的「显示条件 / 必填条件 / 只读条件 / 计算规则 / 数据联动」属于**控件选项**（`data-display-formula` 等随模板导出属性透传，平台运行时解释生效，不需要在 JS 二开中实现）。要做等价运行时控制：

| 设计器配置 | 代码等价写法 |
| ---- | ---- |
| 显示条件 | `this.控件Key.display = true/false` |
| 必填条件 | `this.控件Key.required = true/false` |
| 只读条件 | `this.控件Key.edit = false` |
| 数据联动 / 计算规则 | `this.控件Key.valueChange.subscribe(...)` 中赋值 |

### 场景二：AI Agent 自动编程

AI 工具自动载入根 `AGENTS.md` 并按其中指引加载 `cloudpivot-form-dev` skill：获得项目结构与关键约束（约束 1–12）、代码模式、控件与生命周期写法、官方 API 原文路由（`docs/form-api/`）。示例：「帮我在custom.js实现：金额超过 10000 时自动显示审批人字段」→ AI 按项目约束生成 `valueChange.subscribe` 代码并提醒回传。

## 开发流程与回传

```
首次使用：npm install → 导出模板覆盖 template.html → npm run extract → 编辑 src/ → npm run build-import
模板更新后：点「本地模板」导出覆盖 template.html → npm run extract（会覆盖 src/！已改代码先备份）
只改类型：手动编辑 src/custom.html 加控件 → npm run refresh-types（保留 custom.js/css 用户代码）
```

回传云枢两种方式任选：① 三份文件分别复制（`custom.html`/`custom.css`/`custom.js` → 对应编辑窗口，纯 JS 无需编译）；② `npm run build-import` 产出导入用单文件后用「导入模板」写回（核对后手动点「保存」）。导入产物已知损失（布局/权限/数据规则等非 `data-*` 元数据无法表达、自定义 HTML 控件 key 会重新生成）见 `AGENTS.md`「两种回传方式」。

## 添加新控件

- **方式一（完整更新）**：平台加控件 → 点「本地模板」导出覆盖 `template.html` → `npm run extract`。⚠️ 会覆盖所有 src/ 文件，已有代码先备份。
- **方式二（仅更新类型，推荐）**：手动编辑 `src/custom.html` 按格式加控件（`<a-text>`、`<a-number>`、`<a-radio>`、`<a-user-selector>`、`<a-sheet><a-columns>…` 模板见旧 README 沿革与 skill `cloudpivot-form-dev` → `references/controls-html.md`）→ `npm run refresh-types`。

---

# 第二部分：业务规则（Java，`java/` 目录）

在本地编写云枢**业务规则 Java 代码**：篡改猴脚本把平台规则源码一键「下载」到 `java/src/`，就地修改，`javac` 编译校验通过后「上传」写回平台。全程不连服务器，本地校验兜底明显错误。**`java/` 目录就是 Java 脚手架根**（下文路径均相对它）。

## 核心工作流（下载 → 改 → 校验 → 上传）

1. **下载**：云枢业务规则「在线开发」页点「**下载**」，得到 `<类名>.java`（文件名 = 平台类名）。
2. **归位**：放进 `java/src/com/authine/cloudpivot/engine/service/bizrule/handler/`——目录与包名逐字对应，**不要平铺在 `src/` 根**、不改名。
3. **修改**：VS Code 或 AI 工具里就地修改（AI 自动按 `AGENTS.md` → `cloudpivot-bizrule-java` skill 写代码）。
4. **校验**：`npm run check-java`（等价于 `pwsh java/scripts/check.ps1`）——**退出码 0 才算完成**；完整报错在 `java/out/compile.log`。
5. **上传**：平台点「上传」选该文件 → 写回编辑器、**自动保存草稿**、自动跑平台编译检查（失败提示行号）→ 核对后点「**发布**」生效（发布由人点击）。

从零编写新规则：不要自己造类名建文件——平台先建规则 →「下载」得到平台生成的 `<类名>.java` → 归位 → 参考 `java/samples/` 写逻辑 → 校验 →「上传」→「发布」。**一次只处理一条规则**；`public` 类名 = 文件名是上传生效的前提。

## 代码硬规则（摘要，完整口径见 skill）

1. **public 类名 = 文件名**（check.ps1 校验，也是上传生效的前提）。
2. **包名固定，不要随手"改正"**：`java/src` 下包名 `com.authine.cloudpivot.engine.service.bizrule.handler`；官方文档与 `java/samples/` 用 `...bizrule.hander`——`hander` 是云枢官方拼写，**不是笔误**。两种拼写各归各的目录。
3. **单文件自包含**：整文件上传覆盖，辅助方法写在本类体内；import 只允许 `com.authine.*` / `java.*` / `javax.*` / `org.json.*`。
4. 字符串一律双引号（官方文档里的单引号写法是错的）；读 `dataMap` 先判空再强转。
5. 数值用 `BigDecimal`，日期是 `java.sql.Timestamp`；表单规则 `return bizObject`。
6. 子表行改动必须设 `rowStatus`（`Added`/`Modified`/`Deleted`/`Unchange`）再 `engine.updateBizObject(bizObject, false)`。

## 桩的边界（诚实声明）

- `java/apigen/` 由官方 javadoc 站点生成（`node java/scripts/apigen/generate.mjs --version=6.14.0`，勿手改），`java/stubs/` 为手写兜底基线；桩只保证签名正确性，`BaseHandler.getOpenEngine(request)` 在桩里返回 null，多数领域类是无成员占位类。
- **`check-java` 通过只说明语法与 import 正确，不保证平台运行必过**；运行时行为以云枢设计器内实际编译/运行为准。

## 开发流程补充

```
修改现有规则（配合 下载/上传）：下载 → 归位 → 就地改 → npm run check-java 到 0 → 上传 → 核对发布
从零新规则：平台建规则 → 下载 → 归位 → 写逻辑（参考 java/samples/）→ check → 上传 → 发布
更新 API 桩（云枢升级后）：node java/scripts/apigen/generate.mjs --version=6.14.0
母版发布前复核（可重复执行）：pwsh java/scripts/desensitize.ps1
装到其他项目：pwsh .agents/skills/cloudpivot-bizrule-java/scripts/init.ps1 -Target <dir>（生成 <dir>/bizrule-scaffold/，本仓库不需要跑）
```

VS Code 提示：`java/.project`/`java/.classpath`/`java/.settings/` 必须保留（源码根 = src/samples/apigen）。**直接打开仓库根**若不识别嵌套 Java 工程（Java 插件版本差异），回退为单独窗口打开 `java/` 目录即可；`must override or implement a supertype method` 而 check 通过 = 语言服务器缓存陈旧，执行「Java: Clean Java Language Server Workspace」。

---

## 仓库结构

```
cloudpivot-js-help/
├── template.html           # 云枢导出的原始模板（只读，前端用）
├── src/                    # ★ 前端三件套工作区（custom.html/css/js + custom-types.d.ts，自动生成可编辑）
├── types/                  # 前端静态类型定义（controls / form-instance / lifecycle）
├── java/                   # ★ 业务规则 Java 工作台（脚手架根）
│   ├── src/                #   平台下载的 <类名>.java 放固定包目录，就地修改
│   ├── apigen/ stubs/      #   API 桩（javadoc 生成树 + 手写基线）
│   ├── samples/            #   参考示例（读控件/跨表查询/聚合回写/钉钉 webhook）
│   ├── scripts/            #   check.ps1 / desensitize.ps1 / apigen/generate.mjs
│   ├── out/                #   编译产物（不入库）
│   └── .project/.classpath/.settings/.vscode  # JDT 工程文件（勿删）
├── scripts/
 │   └── extract.mjs / refresh-types.mjs / build-import.mjs / validate-webapi.mjs   # 前端运行脚本（npm run 走这些）
 ├── tampermonkey/
 │   └── cloudpivot-template-export.user.js      # 篡改猴用户脚本——手动拖进浏览器安装，非工程运行脚本（前端+业务规则按钮一份全有）
├── .agents/skills/
│   ├── cloudpivot-form-dev/      # 前端二开 skill
│   └── cloudpivot-bizrule-java/  # 业务规则 skill（含 init.ps1、assets/scaffold/ 对外安装物料）
├── docs/                   # 云枢官方文档原文（form-api / openapi / openwebapi，只读）
├── assets/                 # README 截图
├── dist/                   # build-import 产出（不入库）
├── AGENTS.md               # AI Agent 指引（被 AI 工具自动载入）
└── README.md               # 本文档
```

## 脚本命令

| 命令 | 用途 | 覆盖文件 |
| --- | --- | --- |
| `npm run extract` | 从 template.html 完整生成（可传路径 `npm run extract -- <导出文件路径>`） | 全部覆盖（custom.html, custom.css, custom.js, custom-types.d.ts） |
| `npm run refresh-types` | 仅更新类型定义 | 仅类型文件，保留用户代码 |
| `npm run build-import` | 合并 src 三文件为导入用单文件 | 仅写 dist/，不动 src/ |
| `npm run validate-api` | 离线校验 OpenWebAPI 端点与请求体 | 不修改文件 |
| `npm run dev` | TypeScript 类型检查监听 | 不修改文件 |
| `npm run check-java` | 业务规则 Java 编译校验（退出码 0 = 通过） | 调 `java/scripts/check.ps1`，产物写 `java/out/`（不入库） |

## 常见问题

**篡改猴（前端与业务规则共用）**

- 云枢页面上没有按钮？脚本只在匹配的页注入：表单设计页路由须含 `/admin/`（`form-design/{表单编码}`）；业务规则页路由形如 `/admin/#/apps/model/{应用编码}/{模型编码}/biz-rule-coding/{规则编码}`。刷新后仍没有，检查篡改猴面板开关是否启用。
- 装了脚本按钮也不出现（Edge/Chrome）？MV3 扩展需在扩展详情页勾选**允许用户脚本**（见上文「环境准备 · 4. 篡改猴」）；Firefox 无此开关。

**表单前端**

- 控件 key 从哪里获取？平台导出 HTML 后 `npm run extract`，`custom.js` 头部列出所有可用控件。
- TS 报错找不到类型？确保已运行 `npm run extract` / `refresh-types`；VSCode 可能需要重启。
- 如何保留已写代码？用 `refresh-types`（只更新类型），或 `extract` 前备份 `custom.js`。
- 「导入模板」后控件 key 变了？平台会给自定义 HTML 控件重新生成 key（`Html1`、`Html2`…），云枢控件 key 不受影响；跨表单套用导入产物不允许，确认框的编码核对就是拦这个。
- 支持 IE？`onRendered` 中不要用箭头函数，用 `function` 语法，通过 `window.h3form` 获取控件（详见 `AGENTS.md` 约束 8）。

**业务规则 Java**

- 上传之后还要点「保存」吗？不用（自动保存草稿），但**生效必须手动点「发布」**。
- 上传提示编译检查未通过？弹窗带平台错误行号：按行号本地改 → `npm run check-java` 到 0 → 再上传；草稿已保存不影响下次上传。
- java/src 下层级很深是包路径本身造成的（`com/authine/cloudpivot/engine/service/bizrule/handler`），平台下载/上传都按"目录=包名"对齐，不要压平也不要在中间插层；快速定位文件用 VS Code `Ctrl+P`（直接敲类名）即可，无需逐层展开。
- VS Code 里 `BaseHandler cannot be resolved` 一片红线？多半是文件平铺在 `java/src/` 根或打开方式导致包名目录不匹配；摆进固定目录、或单独窗口打开 `java/`。
- 一条规则能写多个类 / 改类名吗？不能。一个文件 = 一条规则 = 一个 public 类，传完发布完再下一条。
- 本地编译通过，平台上却报错？桩与云枢小版本可能有签名差异，最终以设计器内编译运行为准（见「桩的边界」）。

## 参考资源

- **AI 指引**：根 `AGENTS.md` + `.agents/skills/cloudpivot-form-dev/`（前端）、`.agents/skills/cloudpivot-bizrule-java/`（业务规则）
- **API 文档**：`docs/form-api/`、`docs/openapi/`、`docs/openwebapi/`；API 桩来源 `java/apigen/MANIFEST.md`
- **篡改猴安装教程**：[Edge浏览器安装篡改猴插件和添加脚本](https://blog.csdn.net/u010161190/article/details/171362696)

## 技术栈

- TypeScript 5.x / Node.js 18+ / ESM 模块（前端脚本）
- Java 8 语法（`javac --release 8` 校验，本机 JDK 8+）、PowerShell 5+（校验/脱敏脚本）
- Tampermonkey 用户脚本（平台往返）

## 许可证

MIT
