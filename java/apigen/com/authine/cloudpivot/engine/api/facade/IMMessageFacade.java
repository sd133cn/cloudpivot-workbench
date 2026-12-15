// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 消息服务类
 * 
 * @author LuoJingHua
 */
public interface IMMessageFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据消息id 获取消息
     * 
     * @param messageId 消息id
     * 
     * @return 消息对象
     */
    com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel getMessageHistory(String messageId);
    /**
     * 发送文本消息
     * 
     * @param messageModel 消息模型
     */
    void sendTextMessage(com.authine.cloudpivot.engine.api.model.im.MessageModel messageModel);
    /**
     * 发送工作通知消息
     * 
     * @param messageModel 消息模型
     * 
     * @return true/false
     */
    boolean sendMessage(com.authine.cloudpivot.engine.api.model.im.MessageModel messageModel);
    /**
     * 发送验证码
     * 
     */
    boolean sendVerificationCode(String mobile, String code);
}
