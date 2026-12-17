# 云枢业务规则本地脚手架（bizrule-scaffold）

在本地编写云枢业务规则 Java 代码，并用 javac 做编译校验（不连服务器）。

## 目录

- `stubs/` — 云枢业务规则 API 的编译桩（`BaseHandler`/`Request`/`BizObject`/`OpenEngine`/`FilterExpression`/`BizObjectQuery`/`SelectionValue` 等，包名与运行时一致）。桩只保证签名正确性，不含运行时行为。
- `src/` — 业务规则文件存放处：平台「下载」的 `<类名>.java` 直接放这里就地修改；从零编写也在这里新建。**public 类名必须 = 文件名**（check.ps1 会校验，也是平台上传生效的前提）。包名 `com.authine.cloudpivot.engine.service.bizrule.handler`（以平台下载文件的包名为准；旧 `hander` 拼写是历史误传，不要使用）。
- `samples/` — 参考示例（不参与主入口约束，仅供参考，一般不用改）。
- `scripts/check.ps1` — 编译校验：javac 编译 `stubs/ + src/ + samples/`，退出码 0 = 通过，非 0 按报错修复；完整错误在 `out/compile.log`。
- `out/` — 编译产物（可随时删除）。

## 工作流 A：修改现有规则（推荐，配合篡改猴脚本 下载/上传）

云枢页面装有 `cloudpivot-template-export.user.js`（v0.6+）时，业务规则在线开发页「可视化方式」左侧有**下载/上传**按钮：

1. 平台点「下载」得到 `<类名>.java`（文件名 = 平台类名），直接放进 `src/`，别改名。
2. 就地修改 `src/<类名>.java`（文件名 = public 类名，不许改）。
3. 运行 `pwsh scripts/check.ps1`，循环修到退出码 0。
4. 在平台点「上传」选 `src/` 里这个文件 → 平台自动保存草稿（无需点保存）→ 点「发布」生效。脚本会自动跑平台编译检查，失败时提示行号。

**public 类名 = 文件名**（Java 硬性要求）：下载文件名即平台类名，就地改完直接上传，不许自造类名。

## 工作流 B：从零编写新规则

1. 在 `src/` 新建 `<类名>.java`（类名按平台口径 `[表单编码+业务规则编码]Handler`，如 `MDLDemoFormD001Handler.java`；参考 `samples/` 里的完整示例）。
2. 写代码时控件编码、流程状态等按云枢设计器里的真实编码填。
3. 运行 `pwsh scripts/check.ps1`，循环修到退出码 0。
4. 到平台对应业务规则页「上传」该文件（无脚本时粘贴到代码框覆盖，类名按平台口径）。一次只处理一条规则，写完传完再写下一条。
   因为是整文件上传/粘贴覆盖，文件必须自包含：辅助方法写在本类体内，import 只允许平台 classpath 已有的（`com.authine.*`/`java.*`/`javax.*`/`org.json`）；check.ps1 会对白名单外的 import 给出黄色警告。

## VS Code 编写体验

装了 "Extension Pack for Java" 后，用 VS Code 打开 `bizrule-scaffold/`（或仓库根目录）即可获得补全和实时红线：`stubs/` 会被当作源码根，`OpenEngine`、`FilterExpression.Op` 等 API 全部可补全（invisible project 模式，无需 pom）。仓库根的 `.vscode/settings.json` 已排除 `.agents/**`，避免模板副本与 `stubs/` 类名冲突。红线即时报错比 check.ps1 更快，最终交付仍以 `check.ps1` 退出码 0 为准。

## 桩的边界（诚实声明）

- `BaseHandler.getOpenEngine(request)` 在桩里返回 null，仅供编译；运行时由云枢引擎注入真实实现。
- `engine.open.domain.*` 下多数领域类（User/Department/WorkItem/Message 等）是无成员占位类：能声明、能传参，调它们的方法编译不过——这些 API 的真实成员需查云枢文档或反编译运行时 jar。
- 桩与云枢小版本可能存在签名差异；以设计器实际编译/运行为准，本地校验只兜底明显错误（拼错的类名、方法名、参数、类型）。
