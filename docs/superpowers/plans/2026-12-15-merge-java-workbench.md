# 云枢前后端融合（java/ 子树）Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** 把 `D:\Code\cloudpivot-java-help`（无 git 的 Eclipse 结构业务规则 Java 工作台）整体并入本仓库分支 `merge/java-workbench` 的 `java/` 子树，统一根 `AGENTS.md`/`README.md` 口径，并用 npm 脚本桥接校验命令；前端侧零回归。

**Architecture:** java-help 目录树按原样拷贝进 `java/`，保留内部相对结构——`check.ps1`/`desensitize.ps1` 以 `$root = Split-Path -Parent $PSScriptRoot` 定根、`generate.mjs` 以 `__dirname/../..` 定根，平移后自动指向 `java/`，**三个脚本零改动**；`cloudpivot-bizrule-java` 技能落根 `.agents/skills/` 与 `cloudpivot-form-dev` 并存；文档在根 `AGENTS.md`/`README.md` 统一合并；`package.json` 加 `check-java` 桥接。

**Tech Stack:** git（分支 `merge/java-workbench`，已在）、robocopy/Copy-Item 拷贝、pwsh（check/desensitize 脚本不改、只验证）、Node ESM（根脚本不改）、javac `--release 8`（经 check.ps1）。

**Spec:** `docs/superpowers/specs/2026-12-15-merge-java-workbench-design.md`（已批准；本计划依据该设计）

## Global Constraints

- 本仓库无测试/Lint/CI 框架，且根 `AGENTS.md` 明令**除非用户要求不得添加**——验证一律用命令行为 + grep/显式文件列表核对，不引入测试框架。
- `template.html` 只读，任何任务不得触碰；根 `src/custom.*` 被 `.gitignore` 忽略（本地文件），与本合并无关、不得改动。
- 统一后的根 `AGENTS.md` 必须**原样保留关键约束 1–12**（含约束 11「a-col 首子元素不能用 class」、约束 12「直改子表数据必须设 rowStatus」）。
- Java 侧口径不得被改写走样：包名含 `hander`（平台官方拼写，不得"纠正"）、一个规则文件承载一个规则、`public` 类名=文件名、import 白名单 `^(java\.|javax\.|com\.authine\.|org\.json\.)`、`javac --release 8`、`check.ps1` 退出码 0 才算通过。
- 不带入：`out/`（编译中间产物）、`replay_pid23260.log`、源仓根 `README.md` 与 `AGENTS.md`（内容并入根文件）、源仓 `scripts/cloudpivot-template-export.user.js`（本仓库同 0.8.3 版本保留）。源仓 `D:\Code\cloudpivot-java-help` 全程只读。
- 全仓库正文（除本设计文档与本计划、README 概述的来源注记一行外）不得残留绝对路径 `D:\Code\cloudpivot-java-help` 或"姊妹项目"链接。
- 设计文档的"commit②（文档统一+桥接+gitignore）"在实施中拆为 Task 2/3/4 三个提交，范围与其一致，只是评审粒度更细。
- 提交信息中文，与现有仓库风格一致；每个任务一个提交。

## Review Focus

- 技能 `SKILL.md` 若不修正"脚手架根=本仓库"，代理会把**仓库根**当 Java 工作台（把规则写进根 `src/` 前端区、在根跑 `pwsh scripts/check.ps1` 找不到文件）——由 Task 2 钉住，验收 `grep` 命中修正句。
- 源副本若真有未脱敏内容（内网地址/webhook/真实表单编码）——由 Task 1 desensitize 核验钉住，验收"内容替换：0 个文件"。
- `java/out/`（javac 产物）混入提交——由 Task 1 显式 `git add` 文件列表 + Task 4 `.gitignore` 钉住，验收 `git status --short` 无 `java/out`。
- 前端主流程回归（`npm run build-import`、`npm run extract/refresh-types` 不受影响）——由 Task 4 钉住，验收 build-import 成功产出 dist。
- VS Code 打开仓库根时 JDT 不自动识别嵌套 `java/` Eclipse 工程（插件行为存在版本差异，CLI 无法断言）——由 Task 5 人工验证钉住，README Java 部分写明回退（单独窗口开 `java/`）。

---

### Task 1: 导入 java/ 子树（零内容改动）与技能落位

**Files:**
- Create: `java/src/`、`java/samples/`、`java/apigen/`、`java/stubs/`、`java/scripts/`、`java/.settings/`、`java/.vscode/`、`java/.classpath`、`java/.project`（自源仓整体拷贝）
- Create: `.agents/skills/cloudpivot-bizrule-java/**`（技能落仓库根，与 `cloudpivot-form-dev` 并存）

**Interfaces:**
- Consumes: 源仓 `D:\Code\cloudpivot-java-help`（只读）。
- Produces: `java/scripts/check.ps1`（`$root` 经 `Split-Path -Parent $PSScriptRoot` 解析为 `java/`，内部 `apigen→stubs 回退/src/samples/out` 相对根不变）；`java/scripts/desensitize.ps1`（同理解析）；`java/scripts/apigen/generate.mjs`（`ROOT = path.resolve(__dirname, "..", "..")`，cwd 无关）；根 `.agents/skills/cloudpivot-bizrule-java/SKILL.md`（Task 2 改口径）。

- [ ] **Step 1: robocopy 拷贝（robocopy 退出码 <8 即成功；1=有文件复制）**

```powershell
$src='D:\Code\cloudpivot-java-help'; $dst='D:\Code\cloudpivot-js-help'
robocopy "$src\src" "$dst\java\src" /E
robocopy "$src\samples" "$dst\java\samples" /E
robocopy "$src\apigen" "$dst\java\apigen" /E
robocopy "$src\stubs" "$dst\java\stubs" /E
robocopy "$src\scripts" "$dst\java\scripts" /E /XF cloudpivot-template-export.user.js
robocopy "$src\.settings" "$dst\java\.settings" /E
robocopy "$src\.vscode" "$dst\java\.vscode" /E
Copy-Item "$src\.classpath","$src\.project" $dst\java\
robocopy "$src\.agents\skills\cloudpivot-bizrule-java" "$dst\.agents\skills\cloudpivot-bizrule-java" /E
```

- [ ] **Step 2: 校验脚本可运行**

Run: `pwsh -NoProfile -File java/scripts/check.ps1`
Expected: 退出码 0（编译 `java/apigen + java/src + java/samples`；src 现仅一文件 `java/src/com/authine/cloudpivot/engine/service/bizrule/handler/MDLDemoFormC001textHandler.java`）。若退出非 0：在源仓目录 `pwsh -NoProfile -File D:\Code\cloudpivot-java-help\scripts\check.ps1` 对照——只要行为一致即"平移未破坏"，本任务不做内容修复，记录差异并继续。此步会生成 `java/out/`（尚未 ignore，不得暂存）。

- [ ] **Step 3: 脱敏幂等核验**

Run: `pwsh -NoProfile -File java/scripts/desensitize.ps1`
Expected: 输出"内容替换：0 个文件"且改名文件 0 个（占位符=占位符的幂等映射）。若 >0 个：`git status` 看被改文件——这就是脱敏生效，保留并在提交信息中注明替换了哪些类；不得跳过。

- [ ] **Step 4: 抽查与源仓字节一致**

Run: `fc java/scripts/check.ps1 "$src\scripts/check.ps1"; fc java/scripts/apigen/generate.mjs "$src\scripts/apigen/generate.mjs"`
Expected: 均"找不到差异"。

- [ ] **Step 5: 显式暂存并提交（避开 java/out/；根 `.gitignore` 的 `.vscode/` 规则会吞 `java/.vscode/`，这两个文件是 JDT 回退配置必须入库，故 `-f`）**

```powershell
git add java/src java/samples java/apigen java/stubs java/scripts java/.settings java/.classpath java/.project .agents/skills/cloudpivot-bizrule-java
git add -f java/.vscode
git commit -m "chore: 并入业务规则 Java 工作台至 java/ 子树（内容零改动，脱敏核验通过）"
```

Run: `git status --short` → 无 `java/out` 暂存/未跟踪之外的意外项；`git show --stat HEAD` 文件清单与 Step 1 拷贝范围吻合。

### Task 2: 统一 AGENTS.md 与技能口径

**Files:**
- Modify: `AGENTS.md`（根）
- Modify: `.agents/skills/cloudpivot-bizrule-java/SKILL.md`（仅第 12 行"脚手架根"定义一句）

**Interfaces:**
- Consumes: Task 1 的 `java/` 布局。
- Produces: 后续任务的口径依据——"Java 脚手架根 = 本仓库 `java/`"；`check-java` 命令名（Task 4 实现、此处文档先行引用）。

- [ ] **Step 1: 修 SKILL.md 脚手架根定义**

把第 12 行"本仓库（cloudpivot-java-help）直接就是项目根"改为"**本仓库的 `java/` 目录就是项目根**（init.ps1 装出来的其他项目仍是 `bizrule-scaffold/`）"，句尾"下文路径均相对脚手架根"保留。第 20、136 行的 `scripts/check.ps1`、`src/` 引用均按"相对脚手架根"约定书写，**不再改动**；`scripts/init.ps1` 与 `assets/scaffold/**` 面向外部安装目标，不动。全技能 grep `cloudpivot-java-help` 应只剩这一处且已被替换。

- [ ] **Step 2: 根 AGENTS.md 合并（在原文件上插入/追加，原有关键约束 1–12 与前端内容保留）**

1)「云枢编程规则在哪」表追加一行：`业务规则 Java 写法 | skill cloudpivot-bizrule-java | 写 java/src 业务规则时`。
2)「项目结构」代码块追加：`java/  业务规则 Java 工作台（src 编写区、apigen/stubs 桩、samples 示例、scripts/check.ps1 校验）`。
3) 新增一节「业务规则 Java 工作台（java/）」，内容含：主流程（平台"下载"→`java/src/com/authine/cloudpivot/engine/service/bizrule/handler/` 就地改→`npm run check-java` 退出码 0→平台"上传"→核对后"发布"）；每次只改承载当前规则的那一个文件；`public` 类名=文件名；包名 `hander` 是平台官方拼写照旧；import 白名单 `java./javax./com.authine./org.json.`；诚实边界（`java/apigen` 由官方 javadoc 再生成、`java/stubs` 手写兜底，编译通过≠平台运行必过）；VS Code 打开仓库根若不识别嵌套 `java/` 工程，回退为单独窗口打开 `java/`。
4)「开发流程」脚本说明表追加：`npm run check-java | 编译校验 java/ 业务规则 | 调 java/scripts/check.ps1`。

- [ ] **Step 3: 验证**

Run: `git diff AGENTS.md` → 只有新增/追加，关键约束 1–12 各块无删改行；`grep -n "cloudpivot-java-help" AGENTS.md` → 0 命中；`grep -n "java/ 目录就是项目根" .agents/skills/cloudpivot-bizrule-java/SKILL.md` → 命中。

- [ ] **Step 4: 提交**

```powershell
git add AGENTS.md .agents/skills/cloudpivot-bizrule-java/SKILL.md
git commit -m "docs: 统一 AGENTS.md 与 bizrule 技能口径（Java 脚手架根=java/）"
```

### Task 3: 合并 README 为单一根文件

**Files:**
- Modify: `README.md`（重写；素材=现 `README.md` + 源仓 `README.md`，重写时读取两份原文，Java 侧路径一律加 `java/` 前缀）

**Interfaces:**
- Consumes: Task 2 定下的口径。
- Produces: 根 README（用户唯一日常阅读入口）；Task 4 验证将按此核对残留绝对路径。

- [ ] **Step 1: 按批准骨架重写（上下两部分分别讲好前端与业务规则工作说明；重复内容只写一次）**

1) **概述**：新标题涵盖两边；一段话说明双能力；**来源注记一行**（全仓库唯一允许出现源绝对路径处）：业务规则（Java）部分于 2026-12-15 自 `D:\Code\cloudpivot-java-help`（Eclipse 工作台形态、无 git 历史）并入 `java/` 目录，延续其"脱敏母版"定位（内网地址/webhook/真实编码均为占位符，发布副本前用 `java/scripts/desensitize.ps1` 复核）。
2) **环境准备**（合并去重，写一次两通用）：Node.js（前端脚本）、JDK 8+（`javac --release 8` 校验）、编辑器、篡改猴安装三步（含 Edge/Chrome MV3「允许用户脚本」提示；保留 js 版脚本 `<类名>.java` 命名口径）；注明**只装一个**油猴脚本（前端设计页"本地模板/导入模板"＋规则页"下载/上传/发布"按钮都来自它）。
3) **第一部分 表单前端（HTML/JS/CSS）**：照搬现 README 的 快速开始/浏览器脚本/使用场景/开发流程/添加新控件，按其原有口径整理。
4) **第二部分 业务规则（Java）**：照搬源 README 的 下载→改→check→上传→发布主流程、代码硬规则摘要（含 hander 拼写）、apigen/stubs 桩诚实边界、教程入口；其中"姊妹项目 cloudpivot-js-help"一类外部链接改为本文内部引用；所有命令改 `java/` 前缀（如 `pwsh java/scripts/check.ps1`、`node java/scripts/apigen/generate.mjs --version=6.14.0`）。
5) **仓库结构**：合并后的树（含 `java/` 子树与根 `.agents/skills/` 两技能并存说明）。
6) **常见问题/FAQ**：合并两 README 的 FAQ——篡改猴类问题（按钮不显示/允许用户脚本/脚本更新）去重写一组；两侧专属问题保留各自条目。
7) **脚本命令表**：前端命令 + 新增 `npm run check-java`；`npm run extract` 的 `-- <导出文件路径>` 用法保留。
8) **技术栈**（合并）与 **MIT 许可**保留。

- [ ] **Step 2: 验证**

Run: `grep -n "cloudpivot-java-help" README.md` → 仅概述来源注记一行；`grep -n "D:\\Code" README.md` → 仅此一处；`grep -c "^#\{1,3\} " README.md` → 骨架各章节齐全（概述/环境准备/第一部分/第二部分/仓库结构/FAQ/技术栈/许可均命中）；`grep -n "npm run extract --" README.md` → 与现状口径一致（`-- <导出文件路径>` 用法原样保留，新控件添加流程与旧体验吻合）。

- [ ] **Step 3: 提交**

```powershell
git add README.md
git commit -m "docs: 合并 README 为单一文件（表单前端＋业务规则两部分）"
```

### Task 4: 桥接配置与全量回归

**Files:**
- Modify: `package.json`（scripts 追加 `check-java`）
- Modify: `.gitignore`（追加 `java/out/`；`*.log` 已覆盖 replay_pid*.log，勿重复加）

**Interfaces:**
- Consumes: Task 1 的 `java/scripts/check.ps1`（退出码 0=通过）。
- Produces: `npm run check-java`（README/AGENTS 已按此名引用，不得改名）。

- [ ] **Step 1: 加桥接脚本**

`package.json` scripts 段追加：`"check-java": "pwsh -NoProfile -File java/scripts/check.ps1"`（置于 `"dev"` 之后）。
Run: `node -e "JSON.parse(require('fs').readFileSync('package.json','utf8'))"` → 无输出、无异常。

- [ ] **Step 2: 忽略编译产物**

`.gitignore` 末尾追加：

```
# Java 工作台编译产物
java/out/
```

- [ ] **Step 3: 双向回归**

Run: `npm run check-java` → 退出码 0（Java 侧经桥接可用）。
Run: `npm run build-import` → 成功，产出 `dist/template-*-import.html`（前端主流程零回归）。

- [ ] **Step 4: 残留与暂存核对**

Run: `git grep -n "D:\\Code\\cloudpivot-java-help" -- . ':!docs'` → 0 命中（docs/superpowers 下的设计与计划文档允许引用）。
Run: `git status --short` → 仅 `package.json`、`.gitignore`  modified（及已提交项）；`java/out/` 不再出现（未跟踪被忽略）。

- [ ] **Step 5: 提交**

```powershell
git add package.json .gitignore
git commit -m "chore: 新增 check-java 桥接并忽略 java/out 编译产物"
```

### Task 5: 人工验收（用户执行；代理Prepare回退说明后移交）

- [ ] **Step 1: VS Code 工程识别**——打开仓库根（`D:\Code\cloudpivot-js-help`），在 `java/src/.../MDLDemoFormC001textHandler.java` 中确认代码补全/红线实时报错（JDT 需识别嵌套 `java/.project` invisible project）。若不识别：回退=单独窗口打开 `java/` 目录（README 第二部分已写明回退路径），此结果反馈即可，不强制改代码。
- [ ] **Step 2: 篡改猴单脚本双能力**——浏览器装根目录 `scripts/cloudpivot-template-export.user.js`（本次未替换、未动），分别打开云枢表单设计页与业务规则"在线开发"页，确认"本地模板/导入模板"与"下载/上传"按钮均照常。
## 执行勘误（2026-12-15，终审后追加，不改历史正文）
1. 178 行「docs 外 git grep 0 命中」与 127 行/20 行「README 来源注记一行允许」字面冲突——执行裁定：以后者为准，README:5 为全仓唯一合法保留处（已在 ledger 记录）。
2. 18/102 行「平台官方拼写=hander」断言不准确：平台下载的 src 文件包名为 handler 正拼，samples 与官方文档镜像用 hander——AGENTS.md:332 措辞已按事实改写，SKILL.md:12 已与 96 行计划字面对齐。
3. check.ps1 对白名单外 import 仅打黄色警告不拦截（类名=文件名不过才退出码 2）——AGENTS.md 已按实际行为表述。
4. 计划 Step 4 的 fc 命令在 pwsh 为 Format-Custom 别名不可用，三文件一致性核对改用 git diff --no-index。
