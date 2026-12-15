// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程异常处理服务接口
 * 
 * @author zhaozm
 */
public interface WorkflowExceptionFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 设置流程实例为异常状态并记录异常日志 注意: 异常状态流程则挂起
     * 
     * @param workflowInstanceId 发生异常流程实例的id
     * @param workflowTokenId 发生异常流程活动的id
     * @param creater 异常创建人. 系统设置的填充null或者'system'即可
     * @param summary 异常概要信息
     * @param exception 异常详细信息
     */
    void setExceptioned(String workflowInstanceId, String workflowTokenId, String creater, String summary, Exception exception);
    /**
     * 去除流程实例异常状态并更新修复日志
     * 
     * @param workflowInstanceId 已修复的流程实例id
     * @param fixer 异常修复者id
     * @param fixNotes 修复说明
     */
    void fixedException(String workflowInstanceId, String fixer, String fixNotes);
    /**
     * 查询指定流程实例下的异常日志
     * 
     * @param workflowInstanceId 流程实例ID
     * 
     * @return List 异常日志列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel> listWorkflowExceptionLogs(String workflowInstanceId);
    /**
     * 根据条件查询并返回对应的分页异常日志记录
     * 
     * @param workflowCode 流程编码
     * @param workflowInstanceName 流程实例名称
     * @param creater 创建人id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageable 分页信息
     * 
     * @return Page 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel> getList(String workflowCode, String workflowInstanceName, String creater, String startTime, String endTime, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据条件查询并返回对应的分页异常日志记录
     * 
     * @param querySpec 查询参数
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel> getList(com.authine.cloudpivot.engine.api.spec.WorkflowExceptionLogQuerySpec querySpec);
    /**
     * 根据ID查询异常日志
     * 
     * @param id 异常日志ID
     * 
     * @return 异常日志
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel get(String id);
}
