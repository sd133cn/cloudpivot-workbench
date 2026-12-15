package com.authine.cloudpivot.engine.service.bizrule.hander;

import com.authine.cloudpivot.engine.component.query.api.FilterExpression;
import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery;
import com.authine.cloudpivot.engine.open.service.OpenEngine;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;
import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * 示例：定时任务扫描目标表单 → POST 钉钉 AI 表格 webhook → 成功(200)后回写状态防重发。
 * 要点与网络口径（内网映射 /webhook/flow/<id>、key=关键词1）见技能 references/dingtalk-webhook.md。
 * 本目录只是参考示例；业务规则只写在 src/BizRuleMainHandler.java。
 */
public class DingTalkWebhookDemoHandler extends BaseHandler {

    /** 内网映射地址 = https://connector.dingtalk.com；flow 后是钉钉 AI 表格 Webhook 地址 */
    private static final String POST_URL = "http://内网映射主机:端口/webhook/flow/示例webhookId";

    @Override
    public Object handle(Request request) {
        BizObject bizObject = request.getData().getBizObject();
        OpenEngine engine = this.getOpenEngine(request);
        LocalDateTime now = LocalDateTime.now();

        // 查目标表单：进度仍为"请选择"的工单
        BizObjectQuery query = new BizObjectQuery() {
            @Override
            public String getSchemaCode() { return "MDL示例表单"; }
            @Override
            public FilterExpression getFilterExpression() {
                return new FilterExpression.Item("Radio进度字段", FilterExpression.Op.Eq, "请选择");
            }
        };
        List<BizObject> list = engine.listBizObjects(query);
        if (list == null || list.isEmpty()) {
            return bizObject;
        }

        for (BizObject bo : list) {
            Map<String, Object> dataMap = bo.getData();
            Timestamp endTime = (Timestamp) dataMap.get("Date结束时间");
            if (endTime == null || endTime.toLocalDateTime().isAfter(now)) {
                continue; // 未到结束时间
            }
            // 限频闸门：距"上次提醒时间"不足 60 分钟跳过（上次提醒时间控件判空略）
            Timestamp last = (Timestamp) dataMap.get("Date上次提醒时间");
            if (last != null && java.time.Duration.between(last.toLocalDateTime(), now).toMinutes() < 60) {
                continue;
            }

            // JSON 的 key/value 以钉钉 AI 表 connector 字段映射为准；apiKey 是约定的校验字段
            JSONObject payload = new JSONObject();
            payload.put("apiKey", "xxx"); // 约定校验值，按 AI 表侧约定填写
            payload.put("key", "提醒");
            payload.put("titile", "【延时提醒】" + dataMap.get("ShortText标题"));
            payload.put("date", endTime.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
            payload.put("people", "负责人姓名");

            if (postJson(POST_URL, payload) == 200) {
                dataMap.put("Date上次提醒时间", toTimestamp(now));
                engine.updateBizObject(bo, false);
            }
        }
        return bizObject;
    }

    private int postJson(String urlString, JSONObject jsonObject) {
        int responseCode = 0;
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(urlString).openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; utf-8");
            connection.setRequestProperty("Accept", "application/json");
            connection.setDoOutput(true);
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
            responseCode = connection.getResponseCode();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return responseCode;
    }

    private Timestamp toTimestamp(LocalDateTime localDateTime) {
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return new Timestamp(instant.toEpochMilli());
    }
}
