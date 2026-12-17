# Webhook / HTTP 外呼完整配方（POST → 读响应 → 回传前端 → 成功回写防重发）

业务规则在引擎内对外发 HTTP 请求的完整做法：同步外呼（读响应体、return 回传表单前端）与定时任务外呼（发完即走、成功才回写状态）都在这一份里。交付纪律：辅助方法一律作为 private 方法写在业务规则类体内（交付是整文件粘贴覆盖主入口）；不用第三方 HTTP 库——标准库 `HttpURLConnection` + `org.json`（引擎运行时自带；脚手架放最小编译桩 `stubs/org/json/`，仅兜签名）。

可编译参照：`java/src/com/authine/cloudpivot/engine/service/bizrule/handler/MDL202512039538postJsonHandler.java`（同步外呼实例，`npm run check-java` 可校验）；定时任务扫描→外呼→回写的完整案例见 `assets/scaffold/samples/WebhookReminderDemoHandler.java` 与下文配方。

## 基法：POST JSON（只判 responseCode）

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
        e.printStackTrace(); // 异常被吞后 responseCode 保持 0；定时任务可吞掉续走下一条，同步规则须改为中断/记录
    }
    return responseCode;
}
```

## 同步表单规则：读响应体并回传前端

适用：表单前端触发业务规则、规则内调 HTTP 接口、结果要回显到表单。`postJson` 只取 `responseCode`（发完即走够用）；要把**响应体**读回来的，用下面的读法。

**收参同名约定**：表单端 axios 请求体里的 `data:{...}` 键，与规则里 `request.getData().getCustomParams()` 的同名键一一对应——前端 `data:{orderId, level}` ↔ Java `param.get("orderId")`、`param.get("level")`。`appCode`/`businessRuleCode`/`schemaCode` 是 invoke 契约的路由字段，不进 `data`。

**响应体读取**：

```java
// 非 2xx 时 getInputStream() 会抛，异常路径改读 connection.getErrorStream()
String body = readAll(connection.getInputStream());
JSONObject resp = new JSONObject(body);
// 成功标志按对方 API 的响应文档取字段（如 code==0 / success==true），别照抄本仓库实例里的字段名
return resp;  // handle 的返回值 Map / String / BizObject 均可

private String readAll(java.io.InputStream is) throws IOException {
    java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(is, StandardCharsets.UTF_8));
    StringBuilder sb = new StringBuilder();
    String line;
    while ((line = reader.readLine()) != null) sb.append(line);
    return sb.toString();
}
```

**回传前端契约**：`handle` 的返回值即表单端 `axios(...).then(res => res.data...)` 拿到的内容；具体取法（`res.data` 下第几层）取决于平台对返回值的包装形态——本仓库实例已在平台走通，换新场景先 F12 打日志确认再写死取法。调用侧完整写法见 cloudpivot-form-dev skill 的 `references/webapi.md`。

## 网络口径（重要）

- 业务规则跑在引擎里**出不了外网**，出网必须走公司内网映射地址（形如 `http://内网映射主机:端口/<路径>`）；主机与路径以对方 webhook 接入配置为准，别照抄别处的地址。
- **JSON 里的 key 和 value 都不固定**，一切以接收方（连接器/集成平台）的字段映射为准。案例快照里的 `key`=关键词、`titile` 拼写等都只是那次配置的样子；写代码前先和接收方确认字段清单。
- 约定要有校验字段（如 `put("apiKey", "约定的校验值")`），键名与值由双方约定。

## 调用示例

```java
String postUrl = "http://内网映射主机:端口/<path>";   // 以接入配置为准
JSONObject payload = new JSONObject();
payload.put("apiKey", "约定的校验值");
payload.put("key", msgTypeIsReminder ? "提醒" : "待办");          // 示例键名，以接收方映射为准
payload.put("titile", "【延时提醒】" + title + "【负责人：" + managerName + "】");
payload.put("text", "【延时内容】" + text);
payload.put("date", endTimeLocal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
payload.put("people", msgPeople);                                  // 收件人姓名
payload.put("pcUrl", jumpPcUrl);
payload.put("mobileUrl", jumpMobileUrl);
int responseCode = postJson(postUrl, payload);
```

（除 `apiKey` 外，上面的键名/取值都是那次接入配置的原样快照（含 `titile` 这种拼写），照抄前先和现行映射核对。）

## 表单跳转链接（消息里的 pcUrl / mobileUrl）

```java
String formId = urlBo.getId(); // 目标单据 id（先按关联单据号查出）
String schemaCode = urlBo.getSchemaCode();
String jumpPcUrl     = "https://<门户域名:端口>/form/detail?sheetCode=" + schemaCode + "&objectId=" + formId + "&schemaCode=" + schemaCode;
String jumpMobileUrl = "https://<门户域名:端口>/mobile#/form/detail?sheetCode=" + schemaCode + "&objectId=" + formId + "&schemaCode=" + schemaCode;
```

mobile 路径比 PC 多一个 `#`。门户域名与端口以实际部署为准。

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

- 在 for 循环里对每条数据 `getData().get(...)` 强转 `ArrayList<SelectionValue>`：生产案例如此且可用，但官方文档明确警告第二次循环会报错——**新代码按硬规则 5 走安全助手（references/controls.md）**，别拿生产案例当豁免。
- 循环里对每条目标数据再发一次跨表单 `listBizObjects`（案例查跳转链接）在数据量大时会放大耗时；量大时先批量查出关联单据再内存匹配。
