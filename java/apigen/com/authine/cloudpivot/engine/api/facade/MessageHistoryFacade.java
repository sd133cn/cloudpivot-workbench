// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 定时任务，获取消息历史的钉钉推送结果
 * 
 */
public interface MessageHistoryFacade {
    /**
     * 定时任务，获取消息历史的钉钉推送结果
     */
    void getMessageHistoryResult();
    /**
     * 根据消息发送状态获取列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel> getListByStatus(com.authine.cloudpivot.engine.enums.status.MessageStatus status);
    /**
     * 根据消息发送状态获取分页
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel> getPageByStatus(org.springframework.data.domain.Pageable pageable, com.authine.cloudpivot.engine.enums.status.MessageStatus status);
    com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel save(com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel model);
    com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel update(com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel model);
    void delete(com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel model);
}
