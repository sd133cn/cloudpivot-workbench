# 云枢本地开发脚手架（表单前端 + 业务规则 Java）

用于奥哲云枢（Authine CloudPivot）低代码平台的本地开发工具库，一个仓库承载两块工作区：**表单前端自定义**（篡改猴下载/上传 + `HTML/CSS/JS + TypeScript 类型辅助，VSCode 智能提示 + AI Agent 编程）与**业务规则 Java**（篡改猴下载/上传 + `javac` 本地编译校验）。两块互不干扰，共用同一份篡改猴脚本与一份 `AGENTS.md`。

> 仓库现名 `cloudpivot-workbench`（2026-12-17 自 `cloudpivot-js-help` 改名——项目已覆盖表单前端与业务规则 Java 两侧，旧名只余前端语义）；业务规则（Java）部分于 2026-12-15 自原独立仓库 `D:\Code\cloudpivot-java-help`（Eclipse 工作台形态、无 git 历史）并入本仓库 `java/` 目录，该副本延续其"脱敏母版"定位：不携带内网地址、真实 webhook id、真实表单编码（以占位符表示），在副本里配置真实值时不要写回母版。

---

## 快速开始（四步）

用户能完全复刻的只有这四步；完成后按开发类型进入对应部分，各跑一条启动命令：

- **一、开发表单前端** → `npm install`（见第一部分）
- **二、开发表单业务规则** → `pwsh java/scripts/ide-jdk8.ps1`（见第二部分）

### 1. 安装 Node.js（前端脚本 + API 桩生成器需要）

Windows：访问 [Node.js 官网](https://nodejs.org/) 下载 LTS（v18 或更高），一路下一步，命令行验证：

```bash
node -v    # 应显示 v18.x.x 或更高
npm -v     # 应显示 9.x.x 或更高
```

macOS：`brew install node`；Linux（Ubuntu/Debian）：`curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -` + `sudo apt-get install -y nodejs`（CentOS/RHEL 用 rpm.nodesource.com + yum）。

### 2. 安装 JDK 8（仅业务规则 Java 需要）

**装一个 JDK 8 就够**——云枢引擎实测跑在 1.8.0_231，本地校验对齐1.8.0_XXX版本即可（已验证 JDK 8 javac 全量编译通过）：

```powershell
winget install -e --id EclipseAdoptium.Temurin.8.JDK
```

- `check.ps1` 优先用 JDK 8 编译（原生目标就是 Java 8，无需旗标）；机器上没装 8 才回退更高版本 javac 并按 `--release 8` 旗标编译（该旗标 JDK 9 才引入）。

验证：`javac -version` 应显示 1.8.x（若 PATH 里另挂着更高版本，显示谁都可以，`check.ps1` 会自己挑）。

### 3. clone 项目

```bash
git clone http://github.com/sd133cn/cloudpivot-workbench.git
```

### 4. cd 进入项目

```bash
cd cloudpivot-workbench
```

至此四步完成。接下来按开发类型分两部分走：**一、开发表单前端**先 `npm install`；**二、开发表单业务规则**先 `pwsh java/scripts/ide-jdk8.ps1`。

---

## 编辑器与篡改猴（两部分共用，装一次即可）

### 编辑器

- **VSCode**（推荐）：[下载地址](https://code.visualstudio.com/)；业务规则 Java 代码需扩展包 **"Extension Pack for Java"**（微软官方，含语言服务器）获得补全与实时红线。
- **AI 编程工具**：OpenCode、DeepSeek Harness、Qoder、Zcode、Trae 等会自动载入仓库根 `AGENTS.md` 并按指引加载对应 skill（`cloudpivot-form-dev` / `cloudpivot-bizrule-java`），无需点名文件。

### 篡改猴 + 本地脚本（只装一个，两块服务都能用）

`tampermonkey/cloudpivot-designer-tools.user.js` 一份脚本提供全部四个按钮：**表单设计页**「下载 / 上传」（服务第一部分表单前端二开），**业务规则在线开发页**「下载 / 上传」（服务第二部分业务规则二开）。三步：**装篡改猴插件 → 开启「允许用户脚本」→ 拖入本地脚本**。以 Edge 为例，完整图文教程见 [Edge浏览器安装篡改猴插件和添加脚本](https://blog.csdn.net/u010161190/article/details/171362696)。

**安装篡改猴插件**：Edge 右上角菜单 →「获取 Microsoft Edge 扩展」→ 搜索「篡改猴」→ 扩展详情页「安装」→「添加扩展」；把篡改猴固定到工具栏。

**开启「允许用户脚本」**（Edge / Chrome 新版篡改猴是 MV3 扩展，不开这个开关脚本不会注入页面）：`edge://extensions/` → 篡改猴「详细信息」→ 勾选**「允许用户脚本」**（需要无痕/InPrivate 里也用脚本的，同时勾选「在 InPrivate 中允许」）。这一步是装完后「按钮不出现」的最常见原因，勾完刷新云枢页面即可；Firefox 的篡改猴没有这个开关。

**添加本地脚本**：篡改猴图标 →「管理面板」→ 把 `tampermonkey/cloudpivot-designer-tools.user.js` 从资源管理器拖进面板 → 点「安装」；回到管理面板确认开关启用。Chrome / Edge / Firefox 入口一致。

---

# 第一部分：表单前端（HTML / CSS / JS）

面向云枢表单「自定义 HTML」二开：本地维护 `src/custom.html/css/js` 三件套 + TypeScript 类型提示，改完复制到云枢编辑窗口或用「上传」写回。

## 快速开始

通用四步（Node.js / JDK 8 / clone / cd）已在开头「快速开始（四步）」完成。本部分第一步先装前端依赖：

```bash
npm install
```

然后：

1. **下载云枢模板**：在云枢平台设计表单后，到表单设计页点篡改猴「**下载**」（前提：已按「环境准备 · 4」装好篡改猴与本地脚本），得到 `template-<表单编码>-YYMMDD_HHmmss.html`，复制为项目根目录的 `template.html`。云枢自带的「导出」按钮已弃用——它只导出控件 HTML，表单里已写的 CSS / JS / 自定义 HTML 会被丢掉，一律以篡改猴「下载」的产物为准。
2. **生成类型定义**：`npm run extract`（也可直接解析导出文件 `npm run extract -- <文件>`）生成 `src/custom.html`、`src/custom.css`、`src/custom.js`（checkJs 提供类型补全）、`src/custom-types.d.ts`。

## 浏览器脚本：云枢导入 / 导出

### 脚本功能

- 表单设计页：⬇ 下载表单html / ⬆ 上传表单html
- 业务规则页：⬇ 下载业务规则java / ⬆ 上传业务规则java
- 设计区预览还原：画布、移动端视图、预览弹窗按真实样式渲染自定义内容
- 修复业务规则调试的变量窗口缺少滚动条

`tampermonkey/cloudpivot-designer-tools.user.js` 在表单设计页工具条上加「下载」和「上传」两个按钮（路由形如 `/admin/#/apps/model/{应用编码}/{模型编码}/form-design/{表单编码}`）。装好脚本后打开任意表单的设计页即可看到（云枢自带的「导出」按钮已弃用，不要用它，理由见上）：

```
…  ⬆ 上传   ⬇ 下载 …
```

![表单设计页工具条上的「上传」「下载」按钮](assets/cloudpivot-toolbar-buttons.png)

### ⬇ 下载（导出到本地）

点一下即下载 `template-<表单编码>-YYMMDD_HHmmss.html`，包含：控件 HTML、`<style>` 当前 CSS、`<script id="customScript">` 当前 JS、`<!--html配置-->` 之后的自定义 HTML 区域、`<body>` 后一行 `<!--cloudpivot-form-code:表单编码-->`（供 `npm run build-import` 命名）。拿到文件后覆盖 `template.html` 再 `npm run extract`，或不覆盖直接 `npm run extract -- template-xxx.html`。

### ⬆ 上传（从本地写回云枢）

**第 1 步：生成本地导入文件。** 在项目根执行 `npm run build-import`，它把 `src/` 三件套合并成云枢解析器可识别的单个 HTML，输出到**项目根目录的 `dist/` 目录**（不存在会自动创建）：

```
dist/template-<表单编码>-import.html
```

文件名里的 `<表单编码>` 优先取篡改猴「下载」模板时写入的 `<!--cloudpivot-form-code:...-->` 标记；模板是旧导出、没有这行标记时，用 `npm run build-import -- --code=MDL202611214110` 手动指定（两者都没有时文件名会是 `template-unknown-import.html`，上传确认框会因编码核对不通过而红字警告）。命令跑完最后一行会打印 `✓ 已生成 dist/<文件名>`，照着取文件即可。

**第 2 步：到平台上传。** 在表单设计页点「⬆ 上传」，选中刚生成的 `dist/template-<表单编码>-import.html`。脚本会：自动切「在线开发」视图等内容稳定 → 用平台解析器拆出 HTML/CSS/JS 更新控件树与 `elements` → 弹确认框显示表单编码核对与导入前后对比 → **编码对不上时确认框顶部红字警告、按钮置灰** → 取消或解析失败回滚。

![导入确认框：表单编码核对 + HTML/CSS/JS 大小对比](assets/cloudpivot-import-dialog.png)

> **导入只更新草稿**，核对无误后仍需手动点「保存」，发布由人点击。导入产物只用于同一表单，不要跨模型套用。

## 使用场景

### 场景一：VSCode 智能提示

`npm run dev` 开启类型检查后，`this.` / `data.` 自动补全控件 key、属性（`value`/`display`/`required`…）、方法参数（子表 `appendRow`/`getCell` 等），类型错误实时红线。类型覆盖**运行时控件 API**（见 `types/controls.d.ts`）；表单设计器里的「显示条件 / 必填条件 / 只读条件 / 计算规则 / 数据联动」属于**控件选项**（`data-display-formula` 等随模板导出属性透传，平台运行时解释生效，不需要在 JS 二开中实现）。要做等价运行时控制：

| 设计器配置       | 代码等价写法                                      |
| ----------- | ------------------------------------------- |
| 显示条件        | `this.控件Key.display = true/false`           |
| 必填条件        | `this.控件Key.required = true/false`          |
| 只读条件        | `this.控件Key.edit = false`                   |
| 数据联动 / 计算规则 | `this.控件Key.valueChange.subscribe(...)` 中赋值 |

### 场景二：AI Agent 自动编程

AI 工具自动载入根 `AGENTS.md` 并按其中指引加载 `cloudpivot-form-dev` skill：获得项目结构与关键约束（约束 1–12）、代码模式、控件与生命周期写法、官方 API 原文路由（`docs/form-api/`）。示例：「帮我在custom.js实现：金额超过 10000 时自动显示审批人字段」→ AI 按项目约束生成 `valueChange.subscribe` 代码并提醒回传。

## 开发流程与回传

```
首次使用：npm install → 篡改猴「下载」模板覆盖 template.html → npm run extract → 编辑 src/
本地改完：npm run build-import → 表单设计页「上传」→ 保存（发布按各自流程）
```

上传产物只用于同一表单，不要跨模型套用；已知损失（布局/权限/数据规则等非 `data-*` 元数据、自定义 HTML 控件 key 重新生成）见 `AGENTS.md`「回传方式」。

## 修改控件 / 在线编辑器的改动回流

控件增删、控件属性/选项调整，统一走「暂停本地 → 上传本地最新 → 云枢在线编辑器手改 → 下载回本地」：

1. **暂停本地开发**（期间不改 `src/`）；本地已有代码先 `npm run build-import` →「上传」，让云枢拿到最新状态；
2. 云枢表单设计页**手动改控件**（添加控件、改属性/选项）→ 点「保存」（发布按各自流程）；
3. 表单设计页点篡改猴「**下载**」→ 覆盖根目录 `template.html` → `npm run extract` → 恢复本地开发。

本地与云端只以「下载/上传」闭环保持同步，不留「云端改过、本地不知道」的分叉，也不再需要往「htmlConfig / cssConfig / customScript」三个临时粘贴口塞代码。

---

# 第二部分：业务规则（Java，`java/` 目录）

在本地编写云枢**业务规则 Java 代码**：篡改猴脚本把平台规则源码一键「下载」到 `java/src/`，就地修改，`javac` 编译校验通过后「上传」写回平台。全程不连服务器，本地校验兜底明显错误。**`java/` 目录就是 Java 脚手架根**（下文路径均相对它）。

## 启动命令

通用四步（Node.js / JDK 8 / clone / cd）已在开头「快速开始（四步）」完成。本部分第一步，在仓库根执行：

```powershell
pwsh java/scripts/ide-jdk8.ps1
```

**为什么需要这一步**：VSCode Java 扩展的语言服务器自带新版 JVM（实测 25），项目未显式绑定 JDK 8 运行时，悬停/弃用标记会按自带 JVM 的 API 出——给 `new URL(String)` 画「@Deprecated since 20」这类引擎（1.8）根本没有的误导划线；扩展的「自动检测已装 JDK」对刚装的 JDK 不可靠。

脚本探测本机 JDK 8 的真实目录，写进**仓库根 `.vscode/settings.json`**（唯一生效的配置点：VS Code 只加载工作区根的 settings；`java/.vscode` 那份已删除，本仓库固定从根打开）。托管块勿手改，会被脚本覆盖；版本名 `JavaSE-1.8` 与 `java/.classpath` 的容器匹配，IDE 红线与悬停文档即按 Java 8 判定。跑完在 VSCode 执行「**Java: Clean Java Language Server Workspace**」→「Restart and delete」全量重建生效。JDK 8 升级小版本（目录名 `8.0.5xx` 变化）后重跑一次脚本；脚本同时会把 JDK 8 复制一份到 `%USERPROFILE%\.jdks\`（jdt.ls 自动发现兜底，注册丢失也不至于报 build path incomplete）。

验证：`pwsh -version`（校验脚本需 PowerShell 5+，Windows 自带）。

## 核心工作流（下载 → 改 → 校验 → 上传）

1. **下载**：云枢业务规则「在线开发」页点「**下载**」，得到 `<类名>.java`（文件名 = 平台类名）。
2. **归位**：放进 `java/src/com/authine/cloudpivot/engine/service/bizrule/handler/`——目录与包名逐字对应，**不要平铺在 `src/` 根**、不改名。该目录**可同时存放多条规则**（一条规则一个 `.java` 文件，互不影响）；`npm run check-java` 是把整棵 `src/`（连同 apigen 桩与 samples）一起编译，目录里的所有规则一次全部校验。
3. **修改**：VS Code 或 AI 工具里就地修改（AI 自动按 `AGENTS.md` → `cloudpivot-bizrule-java` skill 写代码）。
4. **校验**：`npm run check-java`（等价于 `pwsh java/scripts/check.ps1`）——**退出码 0 才算完成**；完整报错在 `java/out/compile.log`。
5. **上传**：平台点「上传」选该文件 → 写回编辑器、**自动保存草稿**、自动跑平台编译检查（失败提示行号）→ 核对后点「**发布**」生效（发布由人点击）。

按钮位置与上传确认框示意：业务规则「在线开发」页顶栏与表单设计页同款「⬆ 上传 / ⬇ 下载」按钮，点「上传」先弹确认框核对业务规则名与编码。

![业务规则在线开发页顶栏上的「上传」「下载」按钮](assets/cloudpivot-bizrule-toolbar-buttons.png)

![「上传业务规则代码」确认框：规则名与编码核对 + 自动保存草稿提示](assets/cloudpivot-bizrule-upload-dialog.png)

从零编写新规则：不要自己造类名建文件——平台先建规则 →「下载」得到平台生成的 `<类名>.java` → 归位 → 参考 `java/samples/` 写逻辑 → 校验 →「上传」→「发布」。**一次只处理一条规则**（指工作流节奏：改完一条 → 校验 → 上传 → 发布，再下一条；不是限制目录里只能存一条）；`public` 类名 = 文件名是上传生效的前提。

## 代码硬规则（摘要，完整口径见 skill）

1. **public 类名 = 文件名**（check.ps1 校验，也是上传生效的前提）。
2. **包名固定**：`com.authine.cloudpivot.engine.service.bizrule.handler`——以平台下载文件的包名为准（平台实际口径）；旧 `hander` 拼写是历史误传，`java/samples/`、stubs/apigen 已统一为 `handler`，不要使用。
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
cloudpivot-workbench/
├── template.html           # 篡改猴「下载」的云枢原始模板（只读，前端用）
├── src/                    # ★ 前端三件套工作区（custom.html/css/js + custom-types.d.ts，自动生成可编辑）
├── types/                  # 前端静态类型定义（controls / form-instance / lifecycle）
├── java/                   # ★ 业务规则 Java 工作台（脚手架根）
│   ├── src/                #   平台下载的 <类名>.java 放固定包目录，就地修改
│   ├── apigen/ stubs/      #   API 桩（javadoc 生成树 + 手写基线）
│   ├── samples/            #   参考示例（读控件/跨表查询/聚合回写/webhook 外呼）
│   ├── scripts/            #   check.ps1 / desensitize.ps1 / apigen/generate.mjs
│   ├── out/                #   编译产物（不入库）
│   └── .project/.classpath/.settings/.vscode  # JDT 工程文件（勿删）
├── scripts/
 │   └── extract.mjs / refresh-types.mjs / build-import.mjs / validate-webapi.mjs   # 前端运行脚本（npm run 走这些）
 ├── tampermonkey/
 │   └── cloudpivot-designer-tools.user.js      # 篡改猴用户脚本——手动拖进浏览器安装，非工程运行脚本（前端+业务规则按钮一份全有）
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

| 命令                      | 用途                                                       | 覆盖文件                                                        |
| ----------------------- | -------------------------------------------------------- | ----------------------------------------------------------- |
| `npm run extract`       | 从 template.html 完整生成（可传路径 `npm run extract -- <导出文件路径>`） | 全部覆盖（custom.html, custom.css, custom.js, custom-types.d.ts） |
| `npm run refresh-types` | 仅更新类型定义                                                  | 仅类型文件，保留用户代码                                                |
| `npm run build-import`  | 合并 src 三文件为导入用单文件                                        | 仅写 dist/，不动 src/                                            |
| `npm run validate-api`  | 离线校验 OpenWebAPI 端点与请求体                                   | 不修改文件                                                       |
| `npm run dev`           | TypeScript 类型检查监听                                        | 不修改文件                                                       |
| `npm run check-java`    | 业务规则 Java 编译校验（退出码 0 = 通过）                               | 调 `java/scripts/check.ps1`，产物写 `java/out/`（不入库）             |

## 常见问题

**篡改猴（前端与业务规则共用）**

- 云枢页面上没有按钮？脚本只在匹配的页注入：表单设计页路由须含 `/admin/`（`form-design/{表单编码}`）；业务规则页路由形如 `/admin/#/apps/model/{应用编码}/{模型编码}/biz-rule-coding/{规则编码}`。刷新后仍没有，检查篡改猴面板开关是否启用。
- 装了脚本按钮也不出现（Edge/Chrome）？MV3 扩展需在扩展详情页勾选**允许用户脚本**（见上文「编辑器与篡改猴」）；Firefox 无此开关。

**表单前端**

- 控件 key 从哪里获取？篡改猴「下载」HTML 后 `npm run extract`，`custom.js` 头部列出所有可用控件。
- TS 报错找不到类型？确保已运行 `npm run extract` / `refresh-types`；VSCode 可能需要重启。
- 如何保留已写代码？用 `refresh-types`（只更新类型），或 `extract` 前备份 `custom.js`。
- 「上传」后控件 key 变了？平台会给自定义 HTML 控件重新生成 key（`Html1`、`Html2`…），云枢控件 key 不受影响；跨表单套用导入产物不允许，确认框的编码核对就是拦这个。
- 支持 IE？`onRendered` 中不要用箭头函数，用 `function` 语法，通过 `window.h3form` 获取控件（详见 `AGENTS.md` 约束 8）。

**业务规则 Java**

- 上传之后还要点「保存」吗？不用（自动保存草稿），但**生效必须手动点「发布」**。
- 上传提示编译检查未通过？弹窗带平台错误行号：按行号本地改 → `npm run check-java` 到 0 → 再上传；草稿已保存不影响下次上传。
- VS Code 里 `BaseHandler cannot be resolved` 一片红线？多半是文件平铺在 `java/src/` 根或打开方式导致包名目录不匹配；摆进固定目录、或单独窗口打开 `java/`。
- 一条规则能写多个类 / 改类名吗？不能。一个文件 = 一条规则 = 一个 public 类，传完发布完再下一条。
- 本地编译通过，平台上却报错？桩与云枢小版本可能有签名差异，最终以设计器内编译运行为准（见「桩的边界」）。

## 参考资源

- **AI 指引**：根 `AGENTS.md` + `.agents/skills/cloudpivot-form-dev/`（前端）、`.agents/skills/cloudpivot-bizrule-java/`（业务规则）
- **API 文档**：`docs/form-api/`、`docs/openapi/`、`docs/openwebapi/`；API 桩来源 `java/apigen/MANIFEST.md`
- **篡改猴安装教程**：[Edge浏览器安装篡改猴插件和添加脚本](https://blog.csdn.net/u010161190/article/details/171362696)

## 技术栈

- TypeScript 5.x / Node.js 18+ / ESM 模块（前端脚本）
- Java 8 语法（`javac` 校验对齐引擎运行时 1.8，本机 JDK 8 即可）、PowerShell 5+（校验/脱敏脚本）
- Tampermonkey 用户脚本（平台往返）

## 许可证

MIT
