# apigen — 云枢官方 javadoc 生成的本地 API 树

- 来源: https://docs.cloudpivot.cn/6.14.0（javadoc 站点，静态 HTML）
- 生成: node scripts/apigen/generate.mjs --version=6.14.0（2026-12-04T01:24:38.171Z）
- 收录: 85 个接口（6 个 facade 包，官方 javadoc 只文档化 facade 接口）
- 基线: 复制自 stubs/（手写模型桩保留）；引用到但无文档的 com.authine.* 类型共补占位 291 个
- 边界: model/enum 类型的成员官方无文档，占位类无成员；运行时行为以平台为准
