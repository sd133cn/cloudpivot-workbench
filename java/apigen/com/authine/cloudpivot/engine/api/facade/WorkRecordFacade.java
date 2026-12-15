// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 定时任务 待办事项推送到渠道商
 * 
 * @param workItemId 代办id
 */
public interface WorkRecordFacade {
    boolean sendWorkRecord(String title, String formTitle, String content, com.authine.cloudpivot.engine.enums.type.IMMessageType messageType, String workItemIdOrObjectId, String workflowInstanceId, java.util.List<String> receivers, Long allowedTime);
    boolean sendWorkRecord(String title, String formTitle, String content, com.authine.cloudpivot.engine.enums.type.IMMessageType messageType, String workItemIdOrObjectId, String workflowInstanceId, java.util.List<String> receivers, boolean failRetry, boolean failUserRetry);
    boolean retryWorkRecordToFailUserIds();
    /**
     * 定时任务 待办事项推送到渠道商
     */
    void sendWorkRecordToChannel();
    /**
     * 流程待办完成后操作 取消钉钉的待办
     * 
     * @param workItemId 代办id
     */
    void finishWork(String workItemId);
    /**
     * 待办异常处理
     */
    void handleException();
}
