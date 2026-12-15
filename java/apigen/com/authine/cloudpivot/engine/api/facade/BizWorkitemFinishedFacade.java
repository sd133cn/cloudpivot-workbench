// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 已办任务服务接口
 * 
 * @author zhaozm
 */
public interface BizWorkitemFinishedFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据处理人和流程实例查询已办任务
     * 
     * @param participant 处理人
     * @param instanceId 流程实例ID
     * 
     * @return List 已办任务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByParticipantAndInstanceId(String participant, String instanceId);
    /**
     * 根据流程实例查询已办任务
     * 
     * @param instanceId 流程实例ID
     * 
     * @return List 已办任务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByInstanceId(String instanceId);
    /**
     * 查询我的已办任务
     * 
     * @param userId 任务处理人
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 处理开始时间
     * @param endTime 处理结束时间
     * @param instanceState 流程状态
     * @param state 任务状态
     * @param appCode 应用编码
     * @param pageable 分页信息
     * @param activityName 节点名称
     * @param participantName 处理人名称
     * @param participant 处理ID
     * @param sequenceNo 单据号
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> searchFinishedWorkItems(String userId, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus instanceState, com.authine.cloudpivot.engine.enums.status.WorkItemStatus state, String appCode, org.springframework.data.domain.Pageable pageable, String activityName, String participantName, String participant, String sequenceNo);
    /**
     * 根据workflowTokenId查找出已办数量
     * 
     * 
     * @return int
     */
    int countByWorkflowTokenId(String workflowTokenId);
    /**
     * 根据流程实例和节点编码删除已办
     * 
     * @param instanceId 流程实例id
     * @param activityCode 活动节点编码
     */
    void deleteByInstanceIdAndActivityCode(String instanceId, String activityCode);
    /**
     * 根据流程实例、处理人、节点编码查询已办
     * 
     * @param instanceId 流程实例id
     * @param participant 参与人编码
     * @param activityCode 活动节点编码
     * 
     * @return List 已办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByInstanceIdAndParticipantAndActivityCode(String instanceId, String participant, String activityCode);
    /**
     * 根据流程实例和节点编码查询已办任务
     * 
     * @param instanceId 流程实例id
     * @param activityCode 活动节点编码
     * 
     * @return 已办任务
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByInstanceIdAndActivityCode(String instanceId, String activityCode);
    /**
     * 根据tokenID查询已办
     * 
     * @param workflowTokenId tokenID
     * 
     * @return List 已办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByWorkflowTokenId(String workflowTokenId);
    /**
     * 根据tokenID和处理人查询已办
     * 
     * @param workflowTokenId tokenID
     * @param participant 处理人
     * 
     * @return 已办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel getByWorkflowTokenIdAndParticipant(String workflowTokenId, String participant);
    /**
     * 根据tokenID查询已办处理人
     * 
     * @param workflowTokenId tokenID
     * 
     * @return Set 处理人集合
     */
    java.util.Set<String> getParticipantListByWorkflowTokenId(String workflowTokenId);
    /**
     * 根据流程实例更新已办任务流程实例名称
     * 
     * @param wfInstanceId 流程实例ID
     * @param wfInstanceName 流程实例名称
     * 
     * @return int
     */
    int updateInstanceNameByInstanceId(String wfInstanceId, String wfInstanceName);
    /**
     * 查询我的已办列表
     * 
     * @param participant 处理人
     * 
     * @return List 已办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> findByParticipant(String participant);
    /**
     * 保存已办【事件订阅过来的已办任务】
     * 
     * @param workItemModel 已办任务
     * 
     * @return 已办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel saveFromEvent(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 更新已办【事件订阅过来的已办任务】
     * 
     * @param workItemModel 已办任务
     * 
     * @return 跟新后的已办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel updateFromEvent(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 删除已办【事件订阅过来的已办任务】
     * 
     * @param workItemModel 已办任务
     */
    void deleteFromEvent(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 根据ID查询已办
     * 
     * @param workItemId 任务ID
     * 
     * @return 已办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel get(String workItemId);
}
