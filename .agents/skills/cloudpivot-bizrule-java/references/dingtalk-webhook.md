# 业务规则内 HTTP 外呼 + 钉钉 AI 表格 webhook 提醒（生产验证案例）

真实案例：定时任务 `MDLDemoFormA001TimeJob1Handler`（类名 = [表单编码][定时任务编码]Handler）扫业务工单数据库，按"结束时间 vs 当前时间"的延时梯度给负责人/主管 发钉钉提醒，写入 AI 表格并回写状态。

## 网络口径（重要）

- `http://内网映射主机:端口` 是公司**内网**给外网钉钉域名 `https://connector.dingtalk.com` 做的映射——业务规则跑在引擎里出不了外网，必须走这个内网映射地址。
- 路径 `/webhook/flow/<id>`：`flow` 后面的那段 id（如 `你的webhookId`）就是钉钉 AI 表格的 **Webhook 地址**。
- **JSON 里的 key 和 value 都不固定**，一切以钉钉 AI 表里 connector 的字段映射和使用方式为准（案例里的 `key`=关键词1、`titile` 拼写等都只是那次配置的样子）。写代码前先和 AI 表侧确认字段清单。
- 当前约定：必须 `put("apiKey", "xxx")` 作为校验字段（值是双方约定的校验值）。

## POST JSON 外呼（HttpURLConnection，无第三方 HTTP 依赖）

`org.json` 引擎运行时自带；脚手架里放的是最小编译桩（`stubs/org/json/`），仅兜签名。

```java
private int postJson(String urlString, JSONObject jsonObject) {
    int responseCode = 0;
    try {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "application/json; utf-8");
        connection.setRequestProperty("Accept", "application/json");
        connection.setDoOutput(true);
        String jsonInputString = jsonObject.toString();
        try (OutputStream os = connection.getOutputStream()) {
            byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }
        responseCode = connection.getResponseCode();
    } catch (Exception e) {
        e.printStackTrace(); // 定时任务场景吞异常继续下一条；同步表单规则应改为中断/记录
    }
    return responseCode;
}
```

调用：

```java
String postUrl = "http://内网映射主机:端口/webhook/flow/你的webhookId";
JSONObject payload = new JSONObject();
payload.put("apiKey", "xxx");                                       // 约定校验字段，必须有
payload.put("key", msgTypeIsReminder ? "提醒" : "待办");          // 该次配置的关键词1，示例而已
payload.put("titile", "【延时提醒】" + title + "【负责人：" + managerName + "】");
payload.put("text", "【延时内容】" + text);
payload.put("date", endTimeLocal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
payload.put("people", msgPeople);                                  // 收件人姓名
payload.put("pcUrl", jumpPcUrl);
payload.put("mobileUrl", jumpMobileUrl);
int responseCode = postJson(postUrl, payload);
```

（除 `apiKey` 外，上面的键名/取值都是那次 AI 表配置的原样快照（含 `titile` 这种拼写），照抄前先和现行映射核对。）

## 表单跳转链接（消息里的 pcUrl / mobileUrl）

```java
String formId = urlBo.getId(); // 目标单据 id（先按关联单据号查出）
String jumpPcUrl     = "https://<门户域名:端口>/form/detail?sheetCode=" + schemaCode + "&objectId=" + formId + "&schemaCode=" + schemaCode;
String jumpMobileUrl = "https://<门户域名:端口>/mobile#/form/detail?sheetCode=" + schemaCode + "&objectId=" + formId + "&schemaCode=" + schemaCode;
```

案例里门户是 `https://门户域名:8443`；mobile 路径多一个 `#`。

## 发送成功才回写状态（防重发）

只有 `responseCode == 200` 才更新"上次提醒时间"和"是否已发待办"，配合"距上次提醒 ≥60 分钟"闸门实现限频重发：

```java
if (responseCode == 200) {
    Map<String, Object> dataMap = targetBo.getData();
    dataMap.put(targetLastReminderTime, convertLocalDateTimeToTimestamp(now)); // 日期字段见下
    dataMap.put(targetIsSendDoList, !msgTypeIsReminder);                       // 逻辑控件 Boolean
    engine.updateBizObject(targetBo, false);
}
```

## LocalDateTime → Timestamp（Java 日期 ↔ 云枢日期字段）

云枢日期控件值是 `java.sql.Timestamp`；`LocalDateTime` 写回必须转换（时区用系统默认）：

```java
private Timestamp convertLocalDateTimeToTimestamp(LocalDateTime localDateTime) {
    Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
    return new Timestamp(instant.toEpochMilli());
}
```

## 定时任务入口差异

- 定时任务触发的业务规则类名按 `[表单编码][定时任务编码]Handler`（如 `...TimeJob1Handler`），其余结构与表单规则一致（`extends BaseHandler`，`handle(Request)`）。
- 定时任务可带自定义执行参数：`Map<String, Object> param = request.getData().getCustomParams();`。
- 案例在 `handle` 开头放了一个开关提前 `return null`（临时停发的土办法）——可用但别学它裸写 `if(true)`，至少留注释和配置位。

## 注意事项

- 交付是整文件粘贴覆盖主入口：`postJson`、`convertLocalDateTimeToTimestamp` 这类辅助方法一律作为 private 方法写在业务规则类体内；除 `org.json`（引擎运行时自带、生产验证）外不要引第三方库。
- 在 for 循环里对每条数据 `getData().get(...)` 强转 `ArrayList<SelectionValue>`：该生产案例如此且可用，但官方文档明确警告第二次循环会报错——**新代码按硬规则 5 走安全助手（references/controls.md）**，别拿生产案例当豁免。
- 循环里对每条目标数据再发一次跨表单 `listBizObjects`（案例查跳转链接）在数据量大时会放大耗时；量大时先批量查出关联单据再内存匹配。
