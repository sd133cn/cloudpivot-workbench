// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 消息分发处理类
 */
public interface MessageRouteFacade {
    /**
     * 消息推送接口（默认失败不重试、失败用户不重发）
     * 
     * @param title 消息标题
     * @param content 消息内容
     * @param messageType 消息类型
     * @param workitemIdOrObjectId 工作/传阅任务id或业务对象id
     * @param workflowInstanceId 流程实例id
     * @param receivers 消息接收人
     * 
     * @return true/false
     */
    boolean sendMessage(String title, String content, com.authine.cloudpivot.engine.enums.type.IMMessageType messageType, String workitemIdOrObjectId, String workflowInstanceId, java.util.List<String> receivers);
    /**
     * 消息推送接口,带参数 失败是否重试、失败用户是否重发
     * 
     * @param title 消息标题
     * @param content 消息内容
     * @param messageType 消息类型
     * @param workitemIdOrObjectId 工作/传阅任务id或业务对象id
     * @param workflowInstanceId 流程实例id
     * @param receivers 消息接收人
     * @param failRetry 推送失败是否重试
     * @param failUserRetry 发送失败用户是否重发
     * 
     * @return true/false
     */
    boolean sendMessage(String title, String content, com.authine.cloudpivot.engine.enums.type.IMMessageType messageType, String workitemIdOrObjectId, String workflowInstanceId, java.util.List<String> receivers, boolean failRetry, boolean failUserRetry);
    /**
     * 根据消息类型(EMAIL、WECHAT) 发送指定类型消息
     * 
     * @param messageDTO 消息体
     * 
     * @return true/false
     */
    boolean sendMessage(com.authine.cloudpivot.engine.api.model.dto.MessageDTO messageDTO);
    /**
     * 根据消息类型(EMAIL、WECHAT) 发送指定类型消息
     * 
     * @param messageDTO 消息体
     * 
     * @return true/false
     */
    boolean sendChannelMessage(com.authine.cloudpivot.engine.api.model.dto.MessageDTO messageDTO);
    /**
     * 发送本文消息
     * 
     * @param message 消息模型
     */
    void sendSimpleTextMessage(com.authine.cloudpivot.engine.api.model.im.MessageModel message);
    /**
     * 发送本文消息
     * 
     * @param userId 用户id
     * @param content 消息内容
     * @param bizId 业务id
     * @param messageType 消息类型
     */
    void sendSimpleTextMessage(String userId, String content, String bizId, com.authine.cloudpivot.engine.enums.type.IMMessageType messageType);
    /**
     * 处理消息
     * 
     * @param message 消息模型
     */
    void handleMessage(com.authine.cloudpivot.engine.api.model.im.MessageModel message);
    /**
     * 定时任务，推送失败的消息重试接口
     * 
     * @return true/false
     */
    boolean retryMessageToFailUserIds();
    /**
     * 定时任务，消息推送
     */
    void sendMessageByScheduler();
    /**
     * 删除消息
     * 
     * @param message 消息模型
     */
    void delete(com.authine.cloudpivot.engine.api.model.im.MessageModel message);
    /**
     * 消息保存
     * 
     * @param message 消息模型
     */
    com.authine.cloudpivot.engine.api.model.im.MessageModel save(com.authine.cloudpivot.engine.api.model.im.MessageModel message);
    /**
     * 更新消息
     * 
     * @param message 消息模型
     * 
     * @return 消息模型
     */
    com.authine.cloudpivot.engine.api.model.im.MessageModel update(com.authine.cloudpivot.engine.api.model.im.MessageModel message);
    /**
     * 通过渠道查询消息
     * 
     * @param channel 渠道
     * 
     * @return 消息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.im.MessageModel> findByChannel(com.authine.cloudpivot.engine.enums.type.IMMessageChannelType channel);
    /**
     * 编辑消息
     * 
     * @param id 消息id
     * @param status 状态
     */
    void editMessage(String id, int status);
}
