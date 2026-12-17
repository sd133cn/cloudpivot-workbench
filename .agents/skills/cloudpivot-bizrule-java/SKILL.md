---
name: cloudpivot-bizrule-java
description: 在本地编写云枢（Cloudpivot）业务规则 Java 代码（BaseHandler/OpenEngine/表单数据增删改查/子表联动/定时任务），并用脚手架 javac 做编译校验。Use when 用户要求编写、修改或审查云枢业务规则的 Java 代码本身，或提到 二开、表单联动、OpenEngine、跨表单查询、子表 rowStatus、定时任务、webhook/HTTP 外呼。表单里主动调用业务规则（前后端通信/通讯、axios /api/v2 Invoke 规则编码）是前端二开，走 cloudpivot-form-dev；外部系统 OpenAPI(/api/openapi/v3) 对接走 cloudpivot-openapi。控件类型详表读 references/controls.md，查询操作符与组合读 references/query.md，OpenEngine 全量签名读 references/openengine.md，Webhook/HTTP 外呼完整配方（POST/读响应体/把规则结果 return 回传前端/成功回写防重发）读 references/http-webhook-outbound.md。
---

# 云枢业务规则 Java 本地编写

业务规则是写在云枢设计器代码框里的 Java 类，运行时由引擎加载。本技能让你在本地写、本地编译校验（不连服务器），最后整段粘进设计器。

## 前置：脚手架

编译校验依赖脚手架（云枢 API 桩 + src 编写区 + 校验脚本）。**脚手架根** = 含 `src/` 与 `scripts/` 的目录：本仓库的 `java/` 目录就是项目根（init.ps1 装出来的其他项目是 `bizrule-scaffold/`），下文路径均相对脚手架根。没有脚手架就先装：

```
pwsh .agents/skills/cloudpivot-bizrule-java/scripts/init.ps1
```

- 规则代码写在 `src/` 下、**按包目录摆放**（目录=包名，平台下载/上传即按此对齐）：如本仓库的示例规则在 `src/com/authine/cloudpivot/engine/service/bizrule/handler/<类名>.java`，`samples/` 示例同在 `handler` 包目录下。文件名 = public 类名（check.ps1 校验），不要压平到 `src/` 根、不要改名。从零编写同样放进包目录（类名按平台口径 `[表单编码][业务规则编码]Handler`）。参考示例 `samples/`。
- 一次只编写一条规则：主入口同一时刻只承载一条规则，编译通过即交付；用户粘回下一条前不要叠加新需求进同一文件。
- 校验：`pwsh scripts/check.ps1`，**退出码 0 才算完成**；非 0 按 `out/compile.log` 逐条修复后重跑。

## 入口模板（必须一字不差的结构）

```java
package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.component.query.api.FilterExpression;
import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery;
import com.authine.cloudpivot.engine.open.service.OpenEngine;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 类名 = 文件名（硬规则 2）：平台下载的文件名即平台类名，就地修改后直接上传回平台
public class BizRuleMainHandler extends BaseHandler {
    @Override
    public Object handle(Request request) {
        BizObject bizObject = request.getData().getBizObject();
        OpenEngine engine = this.getOpenEngine(request);

        // 业务逻辑

        return bizObject;
    }
}
```

## 硬规则（每条都对应一种真实翻车方式）

1. 包名固定 `com.authine.cloudpivot.engine.service.bizrule.handler` —— 以平台下载文件的包名为准（平台实际口径）；旧 `hander` 拼写是历史误传，**不要使用**。
2. `src/` 里每个规则文件 **public 类名 = 文件名**（check.ps1 校验）。平台「下载」的文件名即平台类名（如 `MDLDemoFormC001textHandler.java`），就地修改后直接「上传」回平台，不许改类名；从零编写时类名按平台口径 `[表单编码][业务规则编码]Handler`（如 `MDLDemoFormD001Handler`）。
3. **单文件自包含**：交付方式是把整个文件粘贴到平台业务规则代码框覆盖，所以一切逻辑（含辅助方法）都写在这个类体内；import 只允许平台 classpath 已有的：`com.authine.*`、`java.*`/`javax.*`、`org.json`（生产验证）——引入任何平台没有的模块（第三方库、自造工具类）在平台上都是无效 import。
4. 字符串一律双引号 `data.get("id")`。官方文档里出现过 `data.get('id')` 单引号写法——那是错的，Java 编译不过。
5. 读 `dataMap` 的值先判空再强转，控件可能为空：`Object v = dataMap.get("X"); if (v == null) return bizObject;`。
6. **不要在 for 循环里取 `ArrayList<SelectionValue>` 类型数据**（第二次循环会报错）。选人取值统一用安全助手（见 references/controls.md），需要列表时在循环外取一次。
7. 子表行改动必须设 `rowStatus`（`Added`/`Modified`/`Deleted`/`Unchange`），然后 `engine.updateBizObject(bizObject, false)` 连带保存。
8. 表单规则 `return bizObject`；数值运算用 `BigDecimal`，日期是 `java.sql.Timestamp`。

## 核心模式

**读**（内置字段 + 控件值，按类型强转，类型详表见 references/controls.md）：

```java
Map<String, Object> dataMap = bizObject.getData();
String id = (String) dataMap.get("id");
String sequenceStatus = (String) dataMap.get("sequenceStatus"); // DRAFT/PROCESSING/COMPLETED/CANCELED/EXCEPTION
BigDecimal amount = (BigDecimal) dataMap.get("Amount1");
```

**查**（跨表单，匿名类是最小可用形态；组合条件与全部操作符见 references/query.md）：

```java
BizObjectQuery query = new BizObjectQuery() {
    @Override
    public String getSchemaCode() { return "MDLDemoFormA001"; }
    @Override
    public FilterExpression getFilterExpression() {
        return new FilterExpression.Item("ShotText123", FilterExpression.Op.Eq, "小明");
    }
};
List<BizObject> list = engine.listBizObjects(query);
```

**改**：改 `dataMap` 后保存（第二参数 false = 不触发计算规则）：

```java
dataMap.put("TotalAmount", BigDecimal.TEN);
engine.updateBizObject(bizObject, false);
```

**增**：

```java
Map<String, Object> newRow = new HashMap<>();
newRow.put("ShortText123", "小明");
engine.createBizObject(new BizObject("目标表单编码", null, newRow));
```

**删**：

```java
engine.deleteBizObject(bizObject.getSchemaCode(), bizObject.getId());
```

**子表行**（增/改/删 = 往行 map 里 put `rowStatus` 再保存）：

```java
List<Map<String, Object>> sheet = (ArrayList<Map<String, Object>>) dataMap.get("Sheet编码");
Map<String, Object> row = new HashMap<>();
row.put("ShotText123", "新行");
row.put("rowStatus", "Added");
sheet.add(row);
engine.updateBizObject(bizObject, false);
```

**外呼**（HTTP POST 调 webhook → 成功才回写状态，完整配方与网络口径见 references/http-webhook-outbound.md）：

```java
JSONObject payload = new JSONObject();      // org.json 引擎运行时自带，脚手架有编译桩
payload.put("apiKey", "xxx");               // 约定校验字段，必须 put；其余 key/value 均以接收方字段映射为准
// ...业务字段...
if (postJson("http://内网映射/webhook/flow/<id>", payload) == 200) {
    dataMap.put("上次提醒时间", toTimestamp(now));
    engine.updateBizObject(bizObject, false);
}
```

## 完成判据

`pwsh scripts/check.ps1` 退出码 0；本次修改的规则文件就在 `src/` 且只承载当前这一条规则；交付时提醒用户：在平台业务规则页点篡改猴脚本「上传」选 `src/` 里这个文件（平台自动保存草稿），核对后点「发布」。

## 边界（诚实声明）

- 桩覆盖 CRUD/查询全家桶；`OpenEngine` 的流程/组织/消息等扩展方法签名见 references/openengine.md，其参数领域类（User/WorkItem/Message 等）是**无成员占位类**——能声明传参，调方法编译不过，真实成员需查云枢文档或反编译运行时 jar。
- 桩签名对齐反编译版本，与具体小版本可能有差异；本地校验兜底拼写/参数/类型错误，最终以设计器内编译运行为准。
