// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 待办任务服务接口
 * 
 * @author zhaozm
 */
public interface BizWorkitemFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 查询待办任务
     * 
     * @param workItemQuerySpec 查询参数
     * @param pageable 分页信息
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> searchWorkitems(com.authine.cloudpivot.engine.api.spec.WorkItemQuerySpec workItemQuerySpec, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据处理人和流程实例查询待办列表
     * 
     * @param participant 处理人ID
     * @param instanceId 流程实例ID
     * 
     * @return 待办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByParticipantAndInstanceId(String participant, String instanceId);
    /**
     * 根据流程实例查询待办列表
     * 
     * @param instanceId 流程实例ID
     * 
     * @return List 待办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByInstanceId(String instanceId);
    /**
     * 根据流程实例查询待办列表
     * 
     * @param instanceIds 流程实例ID
     * 
     * @return List 待办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByInstanceIds(java.util.List<String> instanceIds);
    /**
     * 根据流程实例与节点编码查询待办列表
     * 
     * 
     * @return List 待办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByInstanceIdAndActivityCode(String instanceId, String activityCode);
    /**
     * 查询我的待办列表数量
     * 
     * @param participant 处理人ID
     * 
     * @return int
     */
    int countByParticipant(String participant);
    /**
     * 查询应用下的待办待阅数量
     * 
     * @param participant 处理人ID
     * @param appCode 应用编码
     * 
     * @return int
     */
    int countByParticipantAndAppCode(String participant, String appCode);
    /**
     * 删除待办
     * 
     * @param instanceId 流程实例ID
     * @param activityCode 节点编码
     * @param workflowTokenId tokenID
     */
    void deleteByInstanceIdAndActivityCodeAndWorkflowTokenId(String instanceId, String activityCode, String workflowTokenId);
    /**
     * 删除待办
     * 
     * @param instanceId 流程实例ID
     * @param activityCode 节点编码
     * @param workflowTokenId tokenID
     * @param participant 处理人ID
     */
    void deleteByInstanceIdAndActivityCodeAndWorkflowTokenIdAndParticipant(String instanceId, String activityCode, String workflowTokenId, String participant);
    /**
     * 删除待办
     * 
     * @param instanceId 流程实例ID
     * @param activityCode 节点编码
     */
    void deleteByInstanceIdAndActivityCode(String instanceId, String activityCode);
    /**
     * 查询我的待办
     * 
     * @param userId 任务处理人
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 处理开始时间
     * @param endTime 处理结束时间
     * @param instanceState 流程状态
     * @param state 待办状态
     * @param pageable 分页信息
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> searchWorkitems(String userId, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus instanceState, com.authine.cloudpivot.engine.enums.status.WorkItemStatus state, org.springframework.data.domain.Pageable pageable);
    /**
     * 查询我的待办
     * 
     * @param userId 任务处理人-取当前用户id
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 处理开始时间
     * @param endTime 处理结束时间
     * @param instanceState 流程状态
     * @param state 待办状态
     * @param appCode 应用编码
     * @param pageable 分页信息
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> searchWorkitems(String userId, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus instanceState, com.authine.cloudpivot.engine.enums.status.WorkItemStatus state, String appCode, org.springframework.data.domain.Pageable pageable, String sequenceNo);
    /**
     * 根据workflowTokenId取得待办总数
     * 
     * 
     * @return int
     */
    int countByWorkflowTokenId(String workflowTokenId);
    /**
     * 查询我的待办列表
     * 
     * @param instanceId 流程编码
     * @param participant 参与人ID
     * @param activityCode 节点编码
     * 
     * @return List 待办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListByInstanceIdAndParticipantAndActivityCode(String instanceId, String participant, String activityCode);
    /**
     * 根据InstanceId和ActivityCode取得待办总数
     * 
     * @param instanceId 流程编码
     * @param activityCode 活动节点编码
     * 
     * @return int
     */
    int countByInstanceIdAndActivityCode(String instanceId, String activityCode);
    /**
     * 根据设置的超时时间取得待办列表
     * 
     * @param timeoutMinute 超时分钟数
     * 
     * @return List 待办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getTimeoutLists(int timeoutMinute);
    /**
     * 根据流程实例、节点编码、tokenID、参与人查询待办任务
     * 
     * @param instanceId 流程编码
     * @param activityCode 活动节点编码
     * @param workflowTokenId tokenID
     * @param participant 参与人
     * 
     * @return WorkItemModel 待办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel getOneByInstanceIdAndActivityCodeAndWorkflowTokenIdAndParticipant(String instanceId, String activityCode, String workflowTokenId, String participant);
    /**
     * 根据sourceId和任务类型查询待办
     * 
     * @param sourceId 源ID
     * @param workItemType 待办任务类型
     * 
     * @return List 待办任务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getListBySourceIdAndWorkItemType(String sourceId, com.authine.cloudpivot.engine.enums.type.WorkItemType workItemType);
    /**
     * 根据workflowTokenId取得待办的参与人列表
     * 
     * @param workflowTokenId workflowTokenId
     * 
     * @return Set 参与人集合
     */
    java.util.Set<String> getParticipantListByWorkflowTokenId(String workflowTokenId);
    /**
     * 更新待办任务的流程实例名称
     * 
     * @param wfInstanceId 流程实例ID
     * @param wfInstanceName 流程实例名称
     */
    int updateInstanceNameByInstanceId(String wfInstanceId, String wfInstanceName);
    /**
     * 根据处理人查询我的待办列表
     * 
     * @param participant 参与人
     * 
     * @return List 待办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> findByParticipant(String participant);
    /**
     * 保存待办任务【事件订阅过来的待办任务】
     * 
     * @param workItemModel 待办任务
     * 
     * @return 待办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel saveFromEvent(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 更新待办任务【事件订阅过来的待办任务】
     * 
     * 
     * @return 更新后的待办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel updateFromEvent(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 更新待办任务
     * 
     * @param workItemModel 待办任务
     * 
     * @return 更新后的待办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel update(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 删除待办任务
     * 
     * @param workItemModel 待办任务
     */
    void deleteFromEvent(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 根据ID查询待办任务
     * 
     * @param workItemId 待办任务ID
     * 
     * @return 待办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel get(String workItemId);
    /**
     * 根据处理人查询任务列表
     * 
     * @param participantList 处理人ID集合
     * 
     * @return map {key=处理ID, value=待办任务列表}
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel>> mapByParticipant(java.util.List<String> participantList);
    /**
     * 根据用户获取可催办的用户ID
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * 
     * @return 可催办用户ID集合
     */
    java.util.List<String> getTodoUrgeUser(String userId, String workflowInstanceId);
}
