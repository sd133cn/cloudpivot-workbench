// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程实例接口
 * 
 * @author longhai
 */
public interface WorkflowInstanceFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 暂存流程
     * 
     * @param userId 用户ID
     * @param workitemId 任务ID
     * @param bizObjectModel BO对象
     * @param commentModel 审批意见
     * @param clientIp 客户端IP
     * @param userAgent 浏览器
     * 
     * @return BO对象ID
     */
    String temporaryStoreWorkflow(String userId, String workitemId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel commentModel, String clientIp, String userAgent);
    /**
     * 发起流程
     * 
     * @param departmentId 发起人部门ID
     * @param userId 发起人ID
     * @param trustor 委托人ID
     * @param workflowCode 流程编码
     * @param bizObjectModel BO对象
     * @param commentModel 审批意见
     * @param clientIp 客户端IP
     * @param userAgent 浏览器
     * @param finishStart 是否结束发起节点
     * 
     * @return 流程实例ID
     */
    String startWorkflowInstance(String departmentId, String userId, String trustor, String workflowCode, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel commentModel, String clientIp, String userAgent, Boolean finishStart);
    /**
     * 发起流程
     * 
     * @param departmentId 发起人部门ID
     * @param userId 发起人ID
     * @param trustor 委托人ID
     * @param workflowCode 流程编码
     * @param bizObjectModel BO对象
     * @param commentModel 审批意见
     * @param clientIp 客户端IP
     * @param userAgent 浏览器
     * @param finishStart 是否结束发起节点
     * @param isSimulative 是否流程模拟
     * @param runMode 运行模式：自动或者手动
     * 
     * @return 流程实例ID
     */
    String startWorkflowInstance(String departmentId, String userId, String trustor, String workflowCode, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel commentModel, String clientIp, String userAgent, Boolean finishStart, Boolean isSimulative, com.authine.cloudpivot.engine.enums.type.ProcessRunMode runMode);
    /**
     * 流程发起【内部使用】 1.保证保存BO与流程实例在一个事务 2.不处理审批意见
     * 
     * @param userId 发起ID
     * @param departmentId 发起人部门ID
     * @param bizObjectModel BO对象
     * @param workflowTemplateModel 流程模板
     * @param trustor 委托人ID
     * @param clientIp 客户端IP
     * @param userAgent 浏览器
     * @param finishStart 是否结束发起节点
     * @param isSimulative 是否流程模拟
     * @param runMode 运行模式：自动或手动
     * 
     * @return 流程实例信息
     */
    Object startWorkflowInstance(String userId, String departmentId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel, String trustor, String clientIp, String userAgent, Boolean finishStart, Boolean isSimulative, com.authine.cloudpivot.engine.enums.type.ProcessRunMode runMode);
    /**
     * 提交待办任务
     * 
     * @param userId 用户ID
     * @param workItemId 任务ID
     * @param wfInstanceId 流程实例ID
     * @param bizObjectModel BO对象
     * @param commentModel 审批意见
     * @param clientIp 客户端IP
     * @param userAgent 浏览器
     * @param agree 同意或不同意
     * 
     * @return true/false
     */
    Boolean submitWorkItem(String userId, String workItemId, String wfInstanceId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel commentModel, String clientIp, String userAgent, Boolean agree);
    /**
     * 提交审批事务处理【内部使用】
     * 
     * @param userId 用户ID
     * @param workItemId 任务ID
     * @param bizObjectModel BO对象
     * @param commentModel 审批已经
     * @param clientIp 客户端IP
     * @param userAgent 浏览器
     * @param agree 同意或不同意
     * 
     * @return 流程相关数据：包括流程实例、待办任务、BO数据、节点token等信息
     */
    java.util.Map<String,Object> submitWorkItemChangedInTransaction(String userId, String workItemId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel commentModel, String clientIp, String userAgent, Boolean agree);
    /**
     * 查询参与者 包括待办、已办、待阅、已阅
     * 
     * @param wfInstanceIds 流程实例ID集合
     * 
     * @return 参与者ID集合
     */
    java.util.List<String> findParticipants(java.util.List<String> wfInstanceIds);
    /**
     * 按模型编码与数据类型查询流程ID
     * 
     * @param schemaCode 模型编码
     * @param dataType 数据类型：NORMAL正常 SIMULATIVE模拟
     * 
     * @return 流程实例ID集合
     */
    java.util.List<String> findIdListBySchemaCodeAndDataType(String schemaCode, com.authine.cloudpivot.engine.enums.type.ProcessDataType dataType);
    /**
     * 批量提交待办任务
     * 
     * @param userId 用户ID
     * @param taskIds 任务ID集合
     * @param approval 审批意见
     * 
     * @return true/false
     */
    com.authine.cloudpivot.engine.api.model.runtime.HandleTaskValiteMessageResponse batchSubmit(String userId, java.util.List<String> taskIds, com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel approval);
    /**
     * 发起流程
     * 
     * @param departmentId 当前用户部门Id
     * @param userId 当前用户Id
     * @param workflowCode 流程编码
     * @param objectId 业务对象id
     * @param finishStart 是否结束发起节点
     * 
     * @return 流程实例Id
     */
    String startWorkflowInstance(String departmentId, String userId, String workflowCode, String objectId, Boolean finishStart);
    /**
     * Deprecated.
     * 
     * @param userId 用户ID
     * @param workItemId 任务ID
     * 
     * @return true/false
     */
    Boolean submitWorkItem(String userId, String workItemId);
    /**
     * 提交待办任务
     * 
     * @param userId 用户ID
     * @param workItemId 待办任务id
     * @param agree 是否同意 true/false
     * 
     * @return true/false
     */
    Boolean submitWorkItem(String userId, String workItemId, Boolean agree);
    /**
     * 驳回待办任务
     * 
     * @param userId 用户ID
     * @param workItemId 待办任务ID
     * @param rejectToActivityCode 驳回到指定的节点
     * @param submitToReject 是否可以直接提交到驳回的节点
     * @param bizObject 运行时业务数据对象
     * 
     * @return true/false
     */
    Boolean rejectWorkItem(String userId, String workItemId, String rejectToActivityCode, Boolean submitToReject, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject);
    /**
     * 转办待办任务
     * 
     * @param userId 用户ID
     * @param workItemId 待办任务ID
     * @param participator 任务接收人ID
     * @param comment 转办意见
     * 
     * @return true/false
     */
    Boolean forwardWorkItem(String userId, String workItemId, String participator, String comment);
    /**
     * 转办待办任务【不发消息】
     * 
     * @param userId 用户ID
     * @param workItemId 待办任务ID
     * @param participator 任务接收人ID
     * @param transferDeptId 交接部门ID
     * @param comment 交接意见
     * 
     * @return true/false
     */
    Boolean forwardWordItemWithNoMessage(String userId, String workItemId, String participator, String transferDeptId, String comment);
    /**
     * 协办待办任务
     * 
     * @param userId 用户ID
     * @param workItemId 待办任务ID
     * @param participators 协办人ID
     * @param comment 协办意见
     * 
     * @return true/false
     */
    Boolean assistWorkItem(String userId, String workItemId, java.util.List<String> participators, String comment);
    /**
     * 传阅待办任务
     * 
     * @param userId 用户ID
     * @param workItemId 待办任务ID
     * @param participators 待阅人id
     * 
     * @return true/false
     */
    Boolean circulateWorkItem(String userId, String workItemId, java.util.List<String> participators, String comment);
    /**
     * 加签待办任务
     * 
     * @param userId 用户ID
     * @param workItemId 待办任务ID
     * @param participators 任务接收人id
     * @param comment 加签意见
     * 
     * @return true/false
     */
    Boolean adjustWorkItemParticipants(String userId, String workItemId, java.util.List<String> participators, String comment);
    /**
     * 撤回已办任务
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    Boolean retrieveWorkItem(String userId, String workflowInstanceId, String activityCode);
    /**
     * 撤回协办任务
     * 
     * @param workItemModel 待办任务【撤回它协办的任务，并非撤回它自己】
     * 
     * @return true/false
     */
    Boolean revokeAssistWorkItem(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    /**
     * 激活指定活动 同时会取消前置节点未完成的任务
     * 
     * @param userId 用户id
     * @param workflowInstanceId 流程实例id
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    Boolean activateActivity(String userId, String workflowInstanceId, String activityCode);
    /**
     * 激活指定活动 同时会取消前置节点未完成的任务
     * 
     * @param userId 用户id
     * @param workflowInstanceId 流程实例id
     * @param activityCode 节点编码
     * @param participants 参与者
     * 
     * @return true/false
     */
    Boolean activateActivity(String userId, String workflowInstanceId, String activityCode, java.util.List<String> participants);
    /**
     * 调整当前活动处理人
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     * @param participators 参与者
     * 
     * @return true/false
     */
    Boolean adjustActivityParticipants(String userId, String workflowInstanceId, String activityCode, java.util.List<String> participators);
    /**
     * 取消当前节点活动
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    Boolean cancelActivity(String userId, String workflowInstanceId, String activityCode);
    /**
     * 取消当前节点的所有前置节点活动
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    Boolean cancelPreviousActivity(String userId, String workflowInstanceId, String activityCode);
    /**
     * 结束流程
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * 
     * @return true/false
     */
    Boolean finishWorkflowInstance(String userId, String workflowInstanceId);
    /**
     * 删除流程 流程相关所有数据都会被删除，包括BO数据
     * 
     * @param userId 用户id
     * @param workflowInstanceId 流程实例id
     * 
     * @return true/false
     */
    Boolean removeWorkflowInstance(String userId, String workflowInstanceId);
    /**
     * 作废流程
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * 
     * @return true/false
     */
    Boolean cancelWorkflowInstance(String userId, String workflowInstanceId);
    /**
     * 根据传入参数参数区分是批量已阅还是全部已阅 如果接口传入待阅任务id，则根据id更新待阅状态；否则将当前用户下所有待阅任务更新为已阅
     * 
     * @param userId 待阅用户-取当前用户ID
     * @param circulateItemIds 待阅ID
     * 
     * @return true/false
     */
    Boolean updateCirculateRead(String userId, java.util.List<String> circulateItemIds);
    /**
     * Deprecated.
     * 
     * @param userId 任务处理人
     * @param appCode 应用编码
     * @param keyWord 流程名称/发起人
     * @param pageable 分页信息
     * 
     * @return 分页数据
     * 
     * @see queryWorkItems(WorkItemQuerySpec)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryWorkItems(String userId, String appCode, String keyWord, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param userId 用户ID
     * @param appCode 应用编码
     * @param keyWord 流程名称/发起人
     * @param pageable 分页信息
     * 
     * @return 分页数据
     * 
     * @see queryWorkItems(WorkItemQuerySpec, PageableSupport)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryWorkItemsSupport(String userId, String appCode, String keyWord, com.authine.cloudpivot.engine.api.model.PageableSupport pageable);
    /**
     * 查询我的待办
     * 
     * @param workItemQuerySpec 查询参数
     * @param pageable 分页参数
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryWorkItems(com.authine.cloudpivot.engine.api.spec.WorkItemQuerySpec workItemQuerySpec, com.authine.cloudpivot.engine.api.model.PageableSupport pageable);
    /**
     * Deprecated.
     * 
     * @param userId 任务处理人-取当前用户id
     * @param appCode 应用编码
     * @param keyWord 流程名称/发起人
     * @param pageable 分页信息
     * 
     * @return 分页数据
     * 
     * @see queryCirculateItems(WorkItemQuerySpec, PageableSupport)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel> queryCirculateItems(String userId, String appCode, String keyWord, org.springframework.data.domain.Pageable pageable);
    /**
     * 查询待阅
     * 
     * @param workItemQuerySpec 查询参数
     * @param pageable 分页信息
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel> queryCirculateItems(com.authine.cloudpivot.engine.api.spec.WorkItemQuerySpec workItemQuerySpec, com.authine.cloudpivot.engine.api.model.PageableSupport pageable);
    /**
     * Deprecated.
     * 
     * @param userId 用户ID
     * @param appCode 应用编码
     * @param keyWord 流程名称/发起人
     * @param pageable 分页信息
     * 
     * @return 分页数据
     * 
     * @see queryCirculateItems(WorkItemQuerySpec, PageableSupport)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel> queryCirculateItemsSupport(String userId, String appCode, String keyWord, com.authine.cloudpivot.engine.api.model.PageableSupport pageable);
    /**
     * Deprecated.
     * 
     * @param userId 用户ID
     * @param appCode 应用编码
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 开始时间，格式YYYY-MM-DD
     * @param endTime 结束时间，格式YYYY-MM-DD
     * @param instanceState 流程状态
     * @param itemStatus 任务状态
     * @param pageable 分页信息
     * @param activityName 节点名称
     * @param participantName 处理人名称
     * @param participant 处理人ID
     * @param sequenceNo 单据号
     * 
     * @return 分页数据
     * 
     * @see queryFinishedWorkItems(WorkItemQuerySpec)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryFinishedWorkItems(String userId, String appCode, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus instanceState, com.authine.cloudpivot.engine.enums.status.WorkItemStatus itemStatus, org.springframework.data.domain.Pageable pageable, String activityName, String participantName, String participant, String sequenceNo);
    /**
     * 查询已办任务 userId不为空时，查询对应的已办任务；为空时，查询所有的已办任务
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryFinishedWorkItems(com.authine.cloudpivot.engine.api.spec.WorkItemQuerySpec workItemQuerySpec);
    /**
     * 查询已办任务
     * 
     * @param workItemQuerySpec 查询参数
     * @param pageable 分页信息
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryFinishedWorkItems(com.authine.cloudpivot.engine.api.spec.WorkItemQuerySpec workItemQuerySpec, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param appCode 应用编码
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 开始时间，格式YYYY-MM-DD
     * @param endTime 结束时间，格式YYYY-MM-DD
     * @param instanceState 流程状态
     * @param itemStatus 任务状态
     * @param pageable 分页信息
     * @param activityName 节点名称
     * @param participantName 处理人名称
     * @param participant 处理人ID
     * @param sequenceNo 单据号
     * 
     * @return 分页数据
     * 
     * @see queryFinishedWorkItems(WorkItemQuerySpec)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryFinishedWorkItemsSupport(String userId, String appCode, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus instanceState, com.authine.cloudpivot.engine.enums.status.WorkItemStatus itemStatus, com.authine.cloudpivot.engine.api.model.PageableSupport pageable, String activityName, String participantName, String participant, String sequenceNo);
    /**
     * 查询我的已阅
     * 
     * @param userId 用户ID
     * @param appCode 应用编码
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 开始-接收时间
     * @param endTime 结束-接收时间
     * @param sequenceNo 单据号
     * @param pageable 分页信息
     * 
     * @return 分页数据
     * 
     * @see queryFinishedCirculateItems(WorkItemQuerySpec)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel> queryFinishedCirculateItems(String userId, String appCode, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, String sequenceNo, org.springframework.data.domain.Pageable pageable);
    /**
     * 查询待阅
     * 
     * @param workItemQuerySpec 查询参数
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel> queryFinishedCirculateItems(com.authine.cloudpivot.engine.api.spec.WorkItemQuerySpec workItemQuerySpec);
    /**
     * Deprecated.
     * 
     * @param userId 用户ID
     * @param appCode 应用编码
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 开始-接收时间
     * @param endTime 结束-接收时间
     * @param sequenceNo 单据号
     * @param pageable 分页信息
     * 
     * @return 分页数据
     * 
     * @see queryFinishedCirculateItems(WorkItemQuerySpec)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel> queryFinishedCirculateItemsSupport(String userId, String appCode, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, String sequenceNo, com.authine.cloudpivot.engine.api.model.PageableSupport pageable);
    /**
     * Deprecated.
     * 
     * @param userId 流程发起人-不为空时，查询当前用户的流程实例，为空时查询所有用户的流程实例
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param startTime 开始-发起时间
     * @param endTime 结束-发起时间
     * @param instanceState 流程状态的数组
     * @param pageable 分页信息
     * 
     * @return 分页数据
     * 
     * @see queryWorkflowInstances(WorkflowInstanceQuerySpec, Boolean)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel> queryWorkflowInstances(String userId, String workflowName, String workflowCode, String startTime, String endTime, java.util.List<com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus> instanceState, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param userId 流程发起人-不为空时，查询当前用户的流程实例，为空时查询所有用户的流程实例
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param startTime 开始-发起时间
     * @param endTime 结束-发起时间
     * @param supportModel 流程状态及分页信息
     * 
     * @return 分页数据
     * 
     * @see queryWorkflowInstances(WorkflowInstanceQuerySpec, Boolean)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel> queryWorkflowInstancesBySupportModel(String userId, String workflowName, String workflowCode, String startTime, String endTime, com.authine.cloudpivot.engine.api.model.workflow.WorkflowInstanceStatusPageSupportModel supportModel);
    /**
     * 查询流程实例
     * 
     * @param spec 查询参数
     * @param isMobile 是否移动端
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel> queryWorkflowInstances(com.authine.cloudpivot.engine.api.spec.WorkflowInstanceQuerySpec spec, Boolean isMobile);
    /**
     * 查询我的待办列表数量
     * 
     * @param participant 任务参与者
     * @param appCode 应用编码
     * 
     * @return 待办任务数量
     */
    Integer countWorkItem(String participant, String appCode);
    /**
     * 按任务来源查询我的待办列表数量
     * 
     * @param participant 任务参与者
     * @param workItemSource 任务来源
     * 
     * @return 待办任务数量
     */
    Integer countWorkItemByWorkItemSource(String participant, java.util.List<com.authine.cloudpivot.engine.enums.type.WorkItemSource> workItemSource);
    /**
     * 查询我的待阅列表数量
     * 
     * @param participant 参与者
     * @param appCode 应用编码
     * 
     * @return 待阅数量
     */
    Integer countCirculateItem(String participant, String appCode);
    /**
     * 查询我的工作记录 包括待办数、待阅数、无参与者链路待办数、我发起的流程数
     * 
     * @param participant 参与者
     * @param appCode 应用编码
     * 
     * @return WorkflowRecordModel
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowRecordModel getWorkCount(String participant, String appCode);
    /**
     * 根据ID查询流程实例【不存在会抛出异常】
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return 流程实例
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel getWorkflowInstance(String workflowInstanceId);
    /**
     * 根据流程实例Id查询实例对象
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return 流程实例
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel getWorkflowInstanceById(String workflowInstanceId);
    /**
     * 根据流程实例Id list批量查询实例对象
     * 
     * @param workflowInstanceIds ID集合
     * 
     * @return 流程实例集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel> getWorkflowInstanceByIds(java.util.List<String> workflowInstanceIds);
    /**
     * 根据流程ID查询子流程
     * 
     * @param parentInstanceId 父流程实例ID
     * 
     * @return 流程实例集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel> getWorkflowInstanceByParentId(String parentInstanceId);
    /**
     * 根据流程Id 和tokenId 获取 子流程
     * 
     * @param parentInstanceId 父流程id
     * @param workflowTokenId 流程token id
     * 
     * @return 子流程实例
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel getWorkflowInstanceByParentTokenId(String parentInstanceId, String workflowTokenId);
    /**
     * 根据业务表单ID查询流程实例对象
     * 
     * @param bizObjectIds 业务对象id集合
     * 
     * @return 流程实例
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel> getWorkflowInstancesByBizObjectId(java.util.List<String> bizObjectIds);
    /**
     * 根据任务ID查询任务对象
     * 
     * @param workItemId 任务id
     * 
     * @return 待办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel getWorkItem(String workItemId);
    /**
     * 根据流程实例和用户查询任务
     * 
     * @param userId 用户ID
     * @param workflowInstanceId 流程实例ID
     * @param isFinish true 已办任务 false 待办任务
     * 
     * @return 流程任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel getWorkItem(String userId, String workflowInstanceId, Boolean isFinish);
    /**
     * 更新待办任务状态为进行中 同时设置token不可被取回
     * 
     * @param workItemId 任务id
     * 
     * @return 待办任务
     */
    Boolean updateWorkItemStateAndSetToken(String workItemId);
    /**
     * 更新待办任务下节点审批人信息
     * 
     * @param workItemId 任务id
     * @param participants 下节点审批人
     * 
     * @return 待办任务
     */
    Boolean updateWorkItemManualParticipants(String workItemId, String participants);
    /**
     * 根据实例ID查询任务 如果isFinish为true，加载待办任务；为false，加载已办任务.
     * 
     * @param workflowInstanceId 流程实例id
     * @param isFinish 是否已办
     * 
     * @return 任务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> getWorkItems(String workflowInstanceId, Boolean isFinish);
    /**
     * 根据任务ID查询已办任务对象
     * 
     * @param workItemId 任务ID
     * 
     * @return 已办任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel getFinishedWorkItem(String workItemId);
    /**
     * 根据待阅任务id查询待阅
     * 
     * @param circulteItemId 传阅任务id
     * 
     * @return 待阅任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel getCirculateItem(String circulteItemId);
    /**
     * 根据已阅任务id查询已阅
     * 
     * @param circulteItemId 传阅任务id
     * 
     * @return 已阅任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel getFinsishedCirculateItem(String circulteItemId);
    /**
     * 根据实例ID查询传阅任务， 如果isRead为true，加载待阅任务；为false，加载已阅任务.
     * 
     * @param workflowInstanceId 流程实例id
     * @param isRead 是否已阅
     * 
     * @return 任务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel> getCirculateItems(String workflowInstanceId, Boolean isRead);
    /**
     * 根据流程实例 id 查询流程操作日志
     * 
     * @param instanceId 流程实例id
     * 
     * @return 流程日志列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel> queryBizObjectLogs(String instanceId);
    /**
     * 根据流程实例 id 和操作类型查询流程操作日志
     * 
     * @param instanceId 流程实例ID
     * @param operationType 操作类型
     * 
     * @return 流程日志列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel> queryBizObjectLogs(String instanceId, com.authine.cloudpivot.engine.enums.type.OperationType operationType);
    /**
     * 根据日志ID查询BO日志
     * 
     * @param id 日志ID
     * 
     * @return BO日志
     */
    com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel getBizObjectLog(String id);
    /**
     * 流程实例id 获取流程token信息
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return token列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTokenModel> getWorkflowTokens(String workflowInstanceId);
    /**
     * Deprecated.
     * 
     * @param userId 任务处理人
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 开始-处理时间
     * @param endTime 结束-处理时间
     * @param instanceState 流程状态
     * @param itemStatus 任务状态
     * @param appCode 应用编码
     * @param pageable 分页信息
     * @param sequenceNo 单据号
     * 
     * @return 待办任务列表
     * 
     * @see queryWorkItems(WorkItemQuerySpec)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryWorkItems(String userId, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus instanceState, com.authine.cloudpivot.engine.enums.status.WorkItemStatus itemStatus, String appCode, org.springframework.data.domain.Pageable pageable, String sequenceNo);
    /**
     * Deprecated.
     * 
     * @param userId 任务处理人
     * @param workflowName 流程名称
     * @param workflowCode 流程编码
     * @param originator 流程发起人
     * @param unitType 组织单位：DEPARTMENT时查询发起人所在部门及以下部门 USER时查单个发起人
     * @param startTime 开始-处理时间
     * @param endTime 结束-处理时间
     * @param instanceState 流程状态
     * @param itemStatus 任务状态
     * @param appCode 应用编码
     * @param pageable 分页信息
     * @param activityName 节点名称
     * @param participantName 处理人名称
     * @param participant 处理人ID
     * @param sequenceNo 单据号
     * @param participantUnitType 组织单位：DEPARTMENT时查询处理人所在部门及以下部门 USER时查单个处理人
     * 
     * @return 待办任务列表
     * 
     * @see queryWorkItems(WorkItemQuerySpec)
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryWorkItems(String userId, String workflowName, String workflowCode, String originator, com.authine.cloudpivot.engine.enums.type.UnitType unitType, String startTime, String endTime, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus instanceState, com.authine.cloudpivot.engine.enums.status.WorkItemStatus itemStatus, String appCode, org.springframework.data.domain.Pageable pageable, String activityName, String participantName, String participant, String sequenceNo, com.authine.cloudpivot.engine.enums.type.UnitType participantUnitType);
    /**
     * 查询待办
     * 
     * @return 待办任务列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> queryWorkItems(com.authine.cloudpivot.engine.api.spec.WorkItemQuerySpec workItemQuerySpec);
    /**
     * 保存审批意见【包含审批附件】
     * 
     * @param model 审批意见对象
     * 
     * @return 审批意见id
     */
    String saveComment(com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel model);
    /**
     * 保存审批意见
     * 
     * @param userId 用户ID
     * @param schemaCode 业务ID
     * @param objectId 模型编码
     * @param commentModel 审批意见
     * @param formActionType 审批结果
     */
    void saveBizComment(String userId, String schemaCode, String objectId, com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel commentModel, com.authine.cloudpivot.engine.enums.type.FormActionType formActionType);
    /**
     * 增加审批意见
     * 
     * @param userId 用户id
     * @param workItemId 任务id
     * @param participantors 参与者
     * @param comment 审批意见内容
     * @param actionType 工作项动作类型 1 审批 2: 协办 3: 加签 4: 转办 5: 作废 6: 结束流程 7: 系统自动添加
     * @param result 审批结果 1 同意 2 不同意 3 转办
     * @param bizPropertyCode 数据项编码
     * 
     * @return 审批意见ID
     */
    String saveComment(String userId, String workItemId, java.util.List<String> participantors, String comment, com.authine.cloudpivot.engine.enums.type.ActionType actionType, com.authine.cloudpivot.engine.enums.type.FormActionType result, String bizPropertyCode);
    /**
     * 根据tokenId返回token序号
     * 
     * @param workflowTokenId 流程tokenId
     * 
     * @return Integer
     */
    Integer getTokenId(String workflowTokenId);
    /**
     * 是否可以撤回
     * 
     * @param userId 用户id
     * @param workflowInstanceId 流程实例id
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    Boolean isRetrieve(String userId, String workflowInstanceId, String activityCode);
    /**
     * 记录流程操作日志
     * 
     * @param userId 用户id
     * @param instanceId 流程实例id
     * @param workItemId 任务id
     * @param activityCode 流程节点编码
     * @param operationType 操作类型
     * @param client 客户端
     * @param clientIp 客户端IP
     * @param logDetail 日志修改详情
     */
    void writeBizObjectLog(String userId, String instanceId, String workItemId, String activityCode, com.authine.cloudpivot.engine.enums.type.OperationType operationType, String client, String clientIp, String logDetail);
    /**
     * 根据流程实例id和节点编码获取参与者
     * 
     * @param workflowInstanceId 流程实例id
     * @param activityCode 节点编码
     * 
     * @return 流程节点参与者
     */
    java.util.Set<String> getParticipants(String workflowInstanceId, String activityCode);
    /**
     * 获取流程参与者
     * 
     * @param originator 发起人
     * @param departmentId 发起人部门
     * @param bizObjectModel BO对象
     * @param participles 参与者表达式
     */
    java.util.Set<String> getParticipants(String originator, String departmentId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, String participles);
    /**
     * 获取下一流程节点
     * 
     * @param bizObjectModel BO对象
     * @param workflowTemplateModel 流程模板
     * @param activityCode 节点编码
     * 
     * @return 下一节点集合
     */
    java.util.Set<String> getNextActivitys(com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel, com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel, String activityCode);
    /**
     * Deprecated.
     * 
     * @param appCode 应用编码
     * @param override 是否覆盖
     */
    void checkWorkflowMetadata(String appCode, boolean override);
    /**
     * Deprecated.
     * 
     * @param appcode 应用编码
     * @param override 是否覆盖
     */
    void importWorkflowMetadata(String appcode, boolean override);
    /**
     * 获取节点的参与者数据，包括待办、已办、委托
     * 
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     */
    com.authine.cloudpivot.engine.api.model.runtime.ParticipantModel getFullParticipants(String workflowInstanceId, String activityCode);
    /**
     * 根据流程编码查询流程实例数量
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程实例数量
     */
    int countWorkflowInstance(String workflowCode);
    /**
     * 根据id生成修复异常日志详情
     * 
     * @param workflowInstanceId 流程实例id
     * @param fixer 修复人id
     * @param fixNotes 修复说明
     * 
     * @return true/false
     */
    Boolean fixWorkflowExceptionLog(String workflowInstanceId, String fixer, String fixNotes);
    /**
     * 判断当前任务的下级审批任务是否结束
     * 
     * @param workflowInstanceId 流程实例id
     * @param activityCode 当前任务节点编码
     * 
     * @return true/false
     */
    Boolean nextWorkItemIsFinished(String workflowInstanceId, String activityCode);
    /**
     * 保存催办
     * 
     * @param urgeTaskModel 催办信息
     */
    void saveUrgeTask(com.authine.cloudpivot.engine.api.model.im.UrgeTaskModel urgeTaskModel);
    /**
     * 根据流程实例查询我的催办
     * 
     * @param instanceId 流程实例ID
     * @param userId 用户ID
     * 
     * @return 催办列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.im.UrgeTaskModel> findAllUrgeTask(String instanceId, String userId);
    /**
     * 判断当前流程实例是否已经提交
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return true/false
     */
    Boolean judgeWorkflowInstanceIsSubmit(String workflowInstanceId);
    /**
     * 根据流程实例id获取流程参与者 范围：（待办、已办、待阅、已阅）
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return 流程参与者
     */
    java.util.List<String> listWorkflowInstanceParticipant(String workflowInstanceId);
    /**
     * Deprecated.
     * 
     * @param bizObjectModel BO对象
     */
    void handleBeforeSubmit(com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel);
    /**
     * Deprecated.
     * 
     * @param workitemId 待办任务ID
     */
    void handleDraftState(String workitemId);
    /**
     * 判断是否被催办过
     * 
     * @param workitemIds 待办任务ID集合
     * 
     * @return map {key=任务ID , value=true/false}
     */
    java.util.Map<String,Integer> findUrgeWorkItem(java.util.List<String> workitemIds);
    /**
     * 查询催办待办
     * 
     * @param workItemIds 待办任务ID集合
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.im.UrgeWorkItemModel> listUrgeWorkItems(java.util.List<String> workItemIds);
    /**
     * 手动发送信息
     * 
     * 
     * @return map {success=true/false}
     */
    java.util.Map<String,Object> sendMessage(com.authine.cloudpivot.engine.api.model.im.MessageHistoryModel messageHistoryModel);
    /**
     * Deprecated.
     * 
     * @param userId 云枢用户id
     * @param workItemId 任务id
     * @param title 通知消息标题，可空
     * @param content 通知消息内容
     */
    boolean sendTaskMessage(String userId, String workItemId, String title, String content);
    /**
     * 创建流程委托
     * 
     * @param workflowTrustRuleModel 委托参数
     */
    void createWorkflowTrust(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 修改流程委托
     * 
     * @param workflowTrustRuleModel 委托参数
     */
    void updateWorkflowTrust(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 批量删除流程委托
     * 
     * @param workflowTrustRuleIds 流程委托ID集合
     */
    void deleteWorkflowTrusts(java.util.List<String> workflowTrustRuleIds);
    /**
     * 获取流程委托
     * 
     * @param workflowTrustRuleId 流程委托ID
     * 
     * @return 委托信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel getWorkflowTrust(String workflowTrustRuleId);
    /**
     * 查找流程委托
     * 
     * @param workflowTrustRuleModel 查询参数
     * @param pageable 分页参数
     * 
     * @return 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel> queryWorkflowTrust(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param workflowTrustRuleModel 参数参数
     * 
     * @return 委托信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel getWorkflowTrustRangeOverlop(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 查找流程委托
     * 
     * @param workflowTrustRuleModel 查询参数
     * 
     * @return 委托列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel> getWorkflowTrustRangeOverlopByRangeType(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 查询历程委托规则数据，包括子表数据
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel> queryFullWorkflowTrust(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据作废流程Ids删除数据
     * 
     * @param workflowInstanceIds 流程ID
     * @param state 流程状态
     * 
     * @return true/false
     */
    boolean deleteCanceledWorkflowInstancesByIds(java.util.List<String> workflowInstanceIds, com.authine.cloudpivot.engine.enums.status.WorkflowInstanceStatus state);
    /**
     * 根据流程实例查询当前待办任务
     * 
     * @param instanceId 流程实例ID
     * 
     * @return 任务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> listUnfinishedItemByInstanceId(String instanceId);
    /**
     * 删除流程数据【包括BO数据】
     * 
     * @param workflowInstanceId 流程实例ID
     */
    void deleteObjectWorkFlow(String workflowInstanceId);
    /**
     * 根据BO Id获取流程实例
     * 
     * @param objectId BO id
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel getByObjectId(String objectId);
    /**
     * 更新流程实例
     * 
     * @param workflowInstanceModel 流程实例
     * 
     * @return 更新后的流程实例
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel update(com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel workflowInstanceModel);
    /**
     * 保存流程实例
     * 
     * @param workflowInstanceModel 流程实例
     * 
     * @return 流程实例
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel save(com.authine.cloudpivot.engine.api.model.runtime.WorkflowInstanceModel workflowInstanceModel);
    /**
     * 删除流程实例 不会删除其他相关数据
     * 
     * @param workflowInstanceId 流程实例ID
     */
    void delete(String workflowInstanceId);
    /**
     * 判断版本号是否一致
     * 
     * @param workItemId 待办任务ID
     * @param version 当前BO版本号
     * 
     * @return 校验结果
     */
    com.authine.cloudpivot.foundation.orm.api.model.BizObjectOptions checkBizObjectVersion(String workItemId, Object version);
    /**
     * 保存待阅
     * 
     * @param circulateItemModel 待阅任务
     * 
     * @return 待阅任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel saveCirculateItem(com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel circulateItemModel);
    /**
     * 保存已阅
     * 
     * @param circulateItemModel 已阅任务
     * 
     * @return 已阅任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel saveCirculateItemFinished(com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel circulateItemModel);
    /**
     * 更新待阅
     * 
     * @param circulateItemModel 待阅任务
     * 
     * @return 更新后的待阅任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel updateCirculateItem(com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel circulateItemModel);
    /**
     * 更新已阅
     * 
     * @param circulateItemModel 已阅任务
     * 
     * @return 更新后的已阅任务
     */
    com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel updateCirculateItemFinished(com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel circulateItemModel);
    /**
     * 删除待阅
     * 
     * @param circulateItemModel 待阅任务
     */
    void deleteCirculateItem(com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel circulateItemModel);
    /**
     * 删除已阅
     * 
     * @param circulateItemModel 已阅任务
     */
    void deleteCirculateItemFinished(com.authine.cloudpivot.engine.api.model.runtime.CirculateItemModel circulateItemModel);
    /**
     * 流程运维
     * 
     * @param userId 用户ID
     * @param workflowOperationModel 运维参数
     * 
     * @return true/false
     */
    boolean workflowOperation(String userId, com.authine.cloudpivot.engine.api.model.runtime.WorkflowOperationModel workflowOperationModel);
    /**
     * 统计我发起的流程数据
     * 
     * @param originator 发起人ID
     * 
     * @return 流程数据
     */
    Long countWorkflowByOriginator(String originator);
    /**
     * 我的流程统计
     * 
     * @param originator 发起人ID
     * @param dateUnitType 时间单位： 天、周、月
     * 
     * @return 统计数据
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowStatisticsModel workflowStatisticsByOriginator(String originator, com.authine.cloudpivot.engine.enums.type.bizrule.DateUnitType dateUnitType);
    /**
     * 修复异常流程
     * 
     * @param userId 用ID
     * @param workflowInstanceId 流程实例ID
     * @param exceptionCode 异常节点编码
     * 
     * @return true/false
     */
    Boolean fixActivity(String userId, String workflowInstanceId, String exceptionCode);
    /**
     * 根据流程实例Id集合查询待办
     * 
     * @param workflowInstanceIds ID集合
     * 
     * @return 流程实例集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> listWorkItemsByInstanceIds(java.util.List<String> workflowInstanceIds);
    /**
     * 查询该待办的所有协办
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel> listAssistWorkItemByWorkItem(com.authine.cloudpivot.engine.api.model.runtime.WorkItemModel workItemModel);
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowSummaryModel> listWorkflowSummaries(com.authine.cloudpivot.engine.api.spec.WorkflowSummaryQuerySpec querySpec);
}
