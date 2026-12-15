# 设计：合并 cloudpivot-java-help（业务规则 Java 工作台）进本仓库

日期：2026-12-15　分支：`merge/java-workbench`　状态：待批准

## 意图与背景

云枢二开中一个业务 = 一个前端（表单 JS 二开）+ 多条业务规则（Java 后端二开），两侧通过平台 API 交互。现状分散两目录：

- 本仓库 `D:\Code\cloudpivot-js-help`（git，main 有完整历史）：前端侧工具链 + 技能 `cloudpivot-form-dev`。
- `D:\Code\cloudpivot-java-help`（**无 git**，Eclipse 工程）：业务规则 Java 工作台（`src/` 规则文件、`scripts/check.ps1` 编译校验、`apigen/` 官方 javadoc 生成桩、油猴脚本下载/上传）+ 技能 `cloudpivot-bizrule-java`，母版已全仓脱敏。

用户诉求：合并为一个仓库方便统一上下文；开发在分支进行（方案 A，用户已确认）。

## 目标 / 非目标

**目标**：java-help 内容完整落入 `java/` 子树不丢工件（尤其技能资产、校验规则口径）；根目录前端侧结构不变；油猴脚本去重；AGENTS.md 统一；构建与校验回归通过。

**非目标**：不新增前后端"API 桥接"代码——平台通道已有（`docs/openwebapi`、`docs/openapi`、OpenEngine），合并只归置资料与工具；不改 Java 规则业务代码；不加测试/Lint/CI（根 AGENTS.md 明令）；`template.html` 只读不动。

## 方案决策

- **A（选定）**：本仓库为基开分支，java-help 整树移入 `java/` 子树，保留内部相对结构。
- B：以 java-help 为基——丢前端 main 全部历史，弃。
- C：新建第三仓库——两边历史都丢，弃。
- 曾讨论"前后端对称两文件夹"：适合需各自构建部署的全栈应用；本仓库为工作台型，前端为主、Java 为从，对称化收益为零、搬迁成本大 → 弃，取不对称 `java/` 子树。

## 实施设计

1. **落位**：`src/`、`samples/`、`apigen/`、`stubs/`、`scripts/`（check.ps1、desensitize.ps1、apigen/generate.mjs）→ `java/` 下原样平移；`.project`、`.classpath`、`.settings/`、`.vscode/` → `java/`（内部全相对路径，随树平移保持有效）。
2. **不带入**：`out/`（javac 输出，gitignore）、`replay_pid23260.log`（崩溃残留）。
3. **技能**：`cloudpivot-bizrule-java` 技能留在根 `.agents/skills/`（与 `cloudpivot-form-dev` 并存，名字无冲突）；技能内 `assets/scaffold` 为母版，`java/scripts/check.ps1` 为本仓库工作副本，两份并存关系维持源仓库原状。
4. **两仓重复文件合并**：
   - 油猴脚本：保留本仓库版（差异仅下载文件名 `<类名>.java`；java 侧时间戳命名与两家 AGENTS.md"文件名 = 平台类名不许改名"冲突）。
   - `AGENTS.md`：统一进根文件（新增"业务规则 Java 工作台（java/）"一节与规则表行；关键约束 1–12 原样）。源仓 AGENTS 中路径引用按 `java/` 前缀改写。
   - `README.md`：**合并为根目录单一文件**（用户 2026-12-15 定稿），上/下两部分分别讲 表单前端（HTML/JS/CSS） 与 业务规则（Java） 的工作说明；共享内容（环境准备、篡改猴安装"装一次两边用"、同一脚本说明）去重合一，Java 侧路径按 `java/` 前缀改写，来源注记一行收进概述；**不再单建 `java/README.md`**，源仓 README 内容并入根 README 后不随树带入。
5. **桥接与配置**：package.json 增 `"check-java": "pwsh -NoProfile -File java/scripts/check.ps1"`；`.gitignore` 增 `java/out/`、`replay_pid*.log`。
6. **脱敏核对**：移动后在 `java/` 上下文跑 `desensitize.ps1`（先读脚本确认路径假设与幂等性），复核 `git status` 后提交。
7. **提交**：commit① `java/` 子树原样导入；commit② 文档统一 + 桥接 + gitignore + 本设计文档。

## 验证

- `npm run build-import` 正常产出（根流程未动的字节级回归）。
- `pwsh java/scripts/check.ps1` 退出码 0（对 `java/src` 现有工作台内容）。
- grep 无残留 `D:\Code\cloudpivot-java-help` 绝对路径（来源注记除外）。
- 落地验证：VS Code 打开根目录时嵌套 `java/` Eclipse 工程是否被 JDT 自动识别（vscode-java 对子目录 `.project` 的支持情况）；若需手动/另开窗口，`java/README.md` 写明兜底操作。

## 诚实边界

`stubs/` 为手写编译桩、`apigen/` 为 javadoc 生成桩，运行时行为以云枢设计器实际编译为准——合并后该边界不变，原文照录进统一 AGENTS.md。