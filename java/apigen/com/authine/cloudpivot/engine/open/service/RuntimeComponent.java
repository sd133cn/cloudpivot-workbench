// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.open.service;

/**
 * 通过任务Id获取节点许可的动作
 * 
 * @param workItemId 任务ID
 * 
 * @return 可执行的动作
 */
public interface RuntimeComponent {
    /**
     * 通过任务Id获取节点许可的动作
     * 
     * @param workItemId 任务ID
     * 
     * @return 可执行的动作
     */
    com.authine.cloudpivot.engine.open.domain.workflow.PermittedAction getPermittedActionByWorkItemId(String userId, String workItemId);
    /**
     * 获取当前用户id
     * 
     * @return 当前用户id
     */
    String getCurrentUserId();
    /**
     * 获取当前请求的客户端信息
     * 
     * @return 客户端信息
     */
    String getClientUserAgent();
    /**
     * 获取当前请求的客户端IP
     * 
     * @return 客户端IP
     */
    String getClientIP();
    /**
     * 获取文件存储类型
     */
    com.authine.cloudpivot.engine.enums.type.FileUploadType fileStorageType();
}
