package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;
import java.util.Map;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets; // 如果支持的话
import org.json.JSONObject; // 这是你正在使用的库
import com.authine.cloudpivot.engine.open.service.OpenEngine;

public class MDL202512039538postJsonHandler extends BaseHandler {

    // 内网映射地址 + 路径以接收方 webhook 接入配置为准；母版不携带真实地址，真实值只在副本里配
    String WEBHOOK_URL = "http://内网映射主机:端口/你的webhook路径?access_token=";

    @Override
    public Object handle(Request request) {
        // 获取bo
        BizObject bizObject = request.getData().getBizObject();
        // 获取自定义业务规则执行参数
        Map<String, Object> param = request.getData().getCustomParams();
        OpenEngine engine = this.getOpenEngine(request);
        // do something
        // 测试
        String token = (String) param.get("token");// 获取表单发送过来的参数
        String title = (String) param.get("title");// 获取表单发送过来的参数
        String msg = (String) param.get("msg"); // 获取表单发送过来的参数
        StringBuilder webhookUrlBuilder = new StringBuilder(WEBHOOK_URL);
        webhookUrlBuilder.append(token);
        String response = sendWebhookMarkdown(webhookUrlBuilder.toString(), title, msg);// 把 Markdown 消息 POST 到接收方 webhook

        return response; // 返回请求结果
    }

    /**
     * 发送 Markdown 消息到接收方 webhook
     * 
     * @param title 消息标题
     * @param text  Markdown格式的消息正文
     * @return 接收方服务器返回的响应内容
     */
    public String sendWebhookMarkdown(String webhookUrl, String title, String text) {

        try {
            // 1. 构建接收方要求的JSON格式
            JSONObject markdownContent = new JSONObject();
            markdownContent.put("title", title);
            markdownContent.put("text", text);

            JSONObject fullMessage = new JSONObject();
            fullMessage.put("msgtype", "markdown");
            fullMessage.put("markdown", markdownContent);

            // 2. 调用上面修改后的postJson方法
            // 注意：这里调用的是实例方法，不需要static
            String response = postJson(webhookUrl, fullMessage);

            System.out.println("接收方返回结果: " + response);
            return response;

        } catch (Exception e) {
            e.printStackTrace();
            return "构建消息失败: " + e.getMessage();
        }
    }

    /**
     * PostJson数据
     */
    private String postJson(String urlString, JSONObject jsonObject) {
        int responseCode = 0;
        // 变量名为了兼容性先不改，但它将存储完整的响应内容
        String responseBody = null;
        StringBuilder fullContentBuilder = new StringBuilder();
        String line = null;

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
            System.out.println("Response Code : " + responseCode);

            InputStream inputStream = null;
            try {
                // 决定读取哪个流
                if (responseCode >= 200 && responseCode < 300) {
                    inputStream = connection.getInputStream();
                } else {
                    inputStream = connection.getErrorStream();
                }

                // 读取完整的响应内容
                if (inputStream != null) {
                    try (BufferedReader br = new BufferedReader(
                            new InputStreamReader(inputStream, "UTF-8"))) {

                        // 循环读取，直到 null (流结束)
                        while ((line = br.readLine()) != null) {
                            fullContentBuilder.append(line);
                            // 注意：这里没有添加换行符，因为大多数API返回的是压缩后的JSON。
                            // 如果你需要保留原始换行，可以加上：fullContentBuilder.append("\n");
                        }
                        responseBody = fullContentBuilder.toString();
                    }
                } else {
                    // 如果流为null（某些服务器配置），给一个明确的提示
                    responseBody = "[服务器未返回响应体]";
                }
            } catch (IOException e) {
                responseBody = "[读取响应体失败: " + e.getMessage() + "]";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "Exception: " + e.getMessage();
        }

        return responseBody;
    }

}
