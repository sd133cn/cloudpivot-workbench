// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.platform.integration.api.facade;

/**
 * 平台集成服务接口
 * 
 * @author luoee
 */
public interface PlatformIntegrationFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 过滤权限分组节点
     * 
     * @param parentId 分组id
     * @param userId 用户id
     * @param permissionGroupModels 权限组模型对象列表
     * @param needFilter 是否需要过滤
     * @param mobile 是否是移动端
     * 
     * @return 权限分组的节点
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByParentId(String parentId, String userId, java.util.List<com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel> permissionGroupModels, Boolean needFilter, Boolean mobile);
    /**
     * 验证模型是否有权限访问
     * 
     * @param parentId 父节点id
     * @param functionCode 目录编码
     * @param userId 用户id
     * @param permissionGroupModels 权限组列表
     * @param needFilter 是否需要过滤
     * @param mobile 是否移动端
     * 
     * @return 有权限的模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByParentIdAndFunctionCode(String parentId, String functionCode, String userId, java.util.List<com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel> permissionGroupModels, Boolean needFilter, Boolean mobile);
    /**
     * 根据用户id获取具有权限的应用 子管理员后台权限
     * 
     * @param userId 用户id
     * 
     * @return 用户有权限的应用
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackagesByUserId(String userId);
    /**
     * 根据用户ID和客户端类型获取有权限的应用
     * 
     * @param userId 用户ID
     * @param isMobile 是否移动端
     * 
     * @return 用户对应客户端有权限的应用
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackagesByUserId2(String userId, Boolean isMobile);
    /**
     * 过滤分组节点
     * 
     * @param parentId 分组id
     * @param needFilter 是否需要过滤
     * 
     * @return 过滤后的分组节点
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByParentId(String parentId, Boolean needFilter);
    /**
     * 获取可发起的流程（可发起的流程）
     * 
     * @param userId 用户id
     * @param isMobile 是否移动端
     * 
     * @return 可发起的流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTreeModel> getOperationalWorkflow(String userId, boolean isMobile);
    /**
     * 根据目录id加载目录下可发起的流程
     * 
     * @param userId 用户id
     * @param folderId 目录id
     * @param isMobile 是否移动端
     * 
     * @return 可发起的流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTreeModel.Node> getWorkflowsByFolderId(String userId, String folderId, boolean isMobile);
    /**
     * 根据目录id加载目录下可发起的流程
     * 
     * @param userId 用户id
     * @param workflowName 流程名称
     * @param isMobile 是否移动端
     * @param language 语言 zh 中文 en 英文
     * 
     * @return 可发起的流程列表
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTreeModel searchWorkflow(String userId, String workflowName, boolean isMobile, String language);
    /**
     * 根据应用分组编码和关键字查询用户可发起的流程
     * 
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTreeModel searchWorkflow(String userId, String appGroupCode, String workflowName, boolean isMobile, String language);
    /**
     * 常用流程权限过滤
     * 
     * @param headerModel 流程模板
     * @param model 常用流程模板
     * @param isMobile 是否移动端
     * @param userId 用户id
     * @param departmentId 部门id
     * @param rootDeptId 跟部门id
     * 
     * @return 流程模板
     */
    com.authine.cloudpivot.engine.workflow.model.WorkflowTemplateHeader filterPermissions(com.authine.cloudpivot.engine.workflow.model.WorkflowTemplateHeader headerModel, com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel model, boolean isMobile, String userId, String departmentId, String rootDeptId);
    /**
     * 删除常用流程
     * 
     * @param userId 用户id
     * @param workflowCode 流程模板编码
     * 
     * @return 成功标识
     */
    Boolean removeFavoritesWorkflow(String userId, String workflowCode);
    /**
     * 获取是否具有流程发起权限
     * 
     * @param workflowCode 流程模板编码
     * @param isMobile 是否移动端
     * @param userId 用户id
     * @param rootDeptId 根部门id
     * @param permissions 流程发起权限列表
     * 
     * @return 是否有权限
     */
    Boolean getWorkflowTemplatePermission(String workflowCode, boolean isMobile, String userId, String rootDeptId, java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel> permissions);
    /**
     * 判断用户是否有流程的权限
     * 
     * @param userId 用户id
     * @param workflowCode 流程模板编码
     * 
     * @return 是否有权限
     */
    boolean checkWorkflowPermissionByUserIdAndWorkflowCode(String userId, String workflowCode);
    /**
     * Deprecated.
     * 
     * @param userId 用户id
     * @param workflowName 流程名称
     * @param isMobile 是否移动端
     * @param language 语言 zh 中文 en 英文
     * 
     * @return 可发起的流程树形结构
     * 
     * @see WorkflowManagementFacade.searchWorkflowTreeByName(String, String, boolean, String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> searchWorkflowTreeByName(String userId, String workflowName, boolean isMobile, String language);
    /**
     * 查询用户收藏类别（可指定最大返回条数）
     * 
     * @param userId 用户ID
     * @param bizObjectType 收藏类型
     * @param limit 最大返回数据条数
     * 
     * @return list 用户收藏列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel> getUserFavoritesModelList(String userId, com.authine.cloudpivot.engine.enums.type.BizObjectType bizObjectType, int limit);
    /**
     * 保存用户收藏
     * 
     * @param userId 用户ID
     * @param list 附件信息
     */
    void saveFavoritesFromAttachment(java.util.List<com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel> list, String userId);
    /**
     * 手写签名，保存至用户收藏
     * 
     * @param attachmentModel 附件信息
     */
    void saveFavoritesFromAttachment(com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel attachmentModel);
    /**
     * 保存用户最近使用流程
     * 
     * @param userId 用户id
     * @param workflowCode 流程模板编码
     * @param appCode 应用编码
     */
    void saveFavoritesFromWorkflowRecentlyUsed(String userId, String workflowCode, String appCode);
    /**
     * 删除用户收藏/常用信息
     * 
     * @param favoritesId 收藏/常用id
     */
    void deleteFavorites(String favoritesId);
    /**
     * 根据关键字分页查询用户有权限的业务模型
     * 
     * @param searchWord 关键字
     * @param userId 用户id
     * @param pageable 分页参数
     * 
     * @return 业务模型列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> searchAppFunctionModels(String searchWord, String userId, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据用户、应用分组编码、回收站标志查询应用分组
     * 
     * @param userId 用户id
     * @param appGroupCode 应用分组编码
     * @param formRecycle 是否来自回收站
     * 
     * @return 应用分组
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel getAppGroupByAppGroupCodeAndFromRecycle(String userId, String appGroupCode, boolean formRecycle);
    /**
     * 根据用户、应用分组编码、回收站标志查询应用分组列表
     * 
     * @param userId 用户id
     * @param appGroupCode 应用分组编码
     * @param formRecycle 是否来自回收站
     * 
     * @return 应用分组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppGroupModel> getAppGroupListByAppGroupCodeAndFromRecycle(String userId, String appGroupCode, boolean formRecycle);
    /**
     * 根据过滤类型查询应用列表
     * 
     * @param userId 用户id
     * @param filterType 过滤类型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAllAppsByUserIdAndFilterType(String userId, String filterType);
    /**
     * 查询应用树形数据
     * 
     * @param appTreeQueryParamModel 应用树形查询参数模型
     * 
     * @return 业务模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionTree(com.authine.cloudpivot.engine.api.model.application.param.AppTreeQueryParamModel appTreeQueryParamModel);
    /**
     * 查询应用分组树形数据
     * 
     * @param appGroupTreeQueryParamModel 应用分组查询参数
     * 
     * @return 业务模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPresentModel> getAppGroupTree(com.authine.cloudpivot.engine.api.model.application.param.AppGroupTreeQueryParamModel appGroupTreeQueryParamModel);
    /**
     * 获取目录列表
     * 
     * @param appCode 应用编码
     * 
     * @return 业务模型列表
     */
    java.util.List<Object> getFoldersByAppCodeAndUserId(String appCode, String userId);
    /**
     * 根据应用编码和模型名称搜索应用模型树
     * 
     * @param appCode 应用编码
     * @param name 模型名称
     * @param userId 用户id
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPresentModel> searchAppByAppCodeAndNameAndUserId(String appCode, String name, String userId);
    /**
     * 查询应用接口--委托用
     * 
     * @param userId 用户id
     * @param trustType 委托类型: START 委托发起, APPROVAL 审批委托
     * @param isMobile 是否移动端
     * 
     * @return 业务模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPresentModel> getAppPackageListForTrust(String userId, String trustType, Boolean isMobile);
    /**
     * 根据用户id和是否移动端获取应用分组列表接口
     * 
     * @param userId 用户id
     * @param isMobile 是否移动端
     * 
     * @return 应用分组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppGroupPresentModel> getAppGroupsByUserId(String userId, Boolean isMobile);
    /**
     * 根据用户id获取最近使用的模型
     * 
     * @param userId 用户id
     * 
     * @return 业务模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getRecentlyUsedModelByUserId(String userId);
    /**
     * 根据用户id查询常用流程
     * 
     * @param userId 用户id
     * @param isMobile 是否移动端
     * 
     * @return 常用流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesWorkflowModel> getFavoritesWorkflowByUserId(String userId, Boolean isMobile);
    /**
     * 根据用户id查询最近使用流程
     * 
     * @param userId 用户id
     * @param isMobile 是否移动端
     * 
     * @return 最近使用流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesWorkflowModel> getRecentlyUsedWorkflowByUserId(String userId, Boolean isMobile);
    /**
     * 通过模型编码查询应用名称和模型名称
     * 
     * @param schemaCode 模型编码
     * 
     * @return map集合
     */
    java.util.Map<String,String> getAppAndSchemaName(String schemaCode);
    /**
     * 根据id查询异常日志详情
     * 
     * @param workflowExceptionLogId 异常日志id
     * 
     * @return 异常详细信息
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogDetailModel getWorkflowExceptionLog(String workflowExceptionLogId);
    /**
     * 通过用户id查找是否展示新手引导
     * 
     * @param userId 用户id
     * @param pageType 页面类型
     * 
     * @return 新手引导
     */
    com.authine.cloudpivot.engine.api.model.system.UserGuideModel getUserGuide(String userId, com.authine.cloudpivot.engine.enums.type.PageType pageType);
    /**
     * 更新用户是否展示新手引导
     * 
     * @param userGuideModel 新手引导模型
     * 
     * @return 新手引导
     */
    com.authine.cloudpivot.engine.api.model.system.UserGuideModel updateUserGuide(com.authine.cloudpivot.engine.api.model.system.UserGuideModel userGuideModel);
    /**
     * ping. 报表所需要的数据库连接信息
     * 
     * @return pong
     */
    String getDataSourceInfo();
    /**
     * 通过条件查询数据规则日志
     * 
     * @param schemaCode 模型编码
     * @param ruleName 数据规则名称
     * @param startTime 开始日志
     * @param endTime 结束日期
     * @param pageable 分页
     * 
     * @return 分页数据规则日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.BizRuleLogModel> queryBizRuleLog(String schemaCode, String ruleName, String startTime, String endTime, Boolean isSuccess, org.springframework.data.domain.PageRequest pageable);
    /**
     * 获取数据规则日志详情
     * 
     * @param id 日志表主键
     * 
     * @return 数据规则日志
     */
    com.authine.cloudpivot.engine.api.model.system.BizRuleLogModel getBizRuleLogDetail(String id);
    /**
     * 搜查组织同步日志
     * 
     * @param model 同步操作日志
     * @param pageable 分页参数
     * 
     * @return 同步操作日志分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel> querySynchronLog(com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel model, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据主键ID获取组织同步日志信息
     * 
     * @param id 同步操作日志主键
     * 
     * @return 同步操作日志
     */
    com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel getSynchronLogDetail(String id);
    /**
     * 通过条件查询业务规则日志
     * 
     * @param schemaCode 模型编码
     * @param businessRuleCode 业务规则编码
     * @param businessRuleName 业务规则名称
     * @param flowInstanceId 流程id
     * @param success 是否成功
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param originator 发起人
     * @param pageable 分页参数
     * 
     * @return 业务规则日志
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel> getBusinessRuleLogList(String schemaCode, String businessRuleCode, String businessRuleName, String flowInstanceId, Boolean success, String startTime, String endTime, String originator, org.springframework.data.domain.Pageable pageable);
    /**
     * 获取业务规则日志
     * 
     * @param flowInstanceId 流程id
     * 
     * @return 业务规则日志
     */
    com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogModel getBusinessRuleLog(String flowInstanceId);
    /**
     * getKey
     * 
     * @return {key: "", index: ""}
     */
    java.util.Map<String,String> getRsaKey();
    /**
     * 获得钉钉同步锁
     * 
     * @return 同步锁
     */
    java.util.concurrent.locks.Lock getDingtalkSyncLock();
    /**
     * 通过条件查询业务服务日志
     * 
     * @param code 业务服务编码
     * @param methodName 业务方法编码
     * @param startTime 开始日志
     * @param endTime 结束日期
     * @param pageable 分页
     * 
     * @return 分页业务集成日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.BizServiceLogModel> queryBizServiceLog(String code, String methodName, String startTime, String endTime, org.springframework.data.domain.Pageable pageable, Integer status);
    /**
     * 搜查登录日志
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param type 登录类型
     * @param name 用户名
     * @param ipAddress IP地址
     * @param pageable 分页
     * 
     * @return 分页登录日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.LoginLogModel> queryLoginLog(String startTime, String endTime, com.authine.cloudpivot.engine.enums.type.LoginSourceType type, String name, String ipAddress, org.springframework.data.domain.Pageable pageable);
    /**
     * 新增登录日志
     * 
     * @param loginLog 登录日志
     * 
     * @return 登录日志
     */
    com.authine.cloudpivot.engine.api.model.system.LoginLogModel addLoginLog(com.authine.cloudpivot.engine.api.model.system.LoginLogModel loginLog);
    /**
     * 通过条件查询异常日志
     * 
     * @param workflowCode 流程编码
     * @param workflowInstanceName 流程实例名称
     * @param originator 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageable 分页信息
     * 
     * @return 分页异常日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel> queryWorkflowExceptionLog(String workflowCode, String workflowInstanceName, String originator, String startTime, String endTime, org.springframework.data.domain.Pageable pageable);
    /**
     * 通过条件查询异常日志
     * 
     * @param querySpec 流程编码
     * 
     * @return 分页异常日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel> queryWorkflowExceptionLog(com.authine.cloudpivot.engine.api.spec.WorkflowExceptionLogQuerySpec querySpec);
    /**
     * 获取最近一次手写签名信息
     * 
     * @param userId 用户id
     * 
     * @return 签名附件信息
     */
    com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel getLatestHandSign(String userId);
    /**
     * 获取视图列表当前用户有权限的自定义按钮
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * @param triggerType 调用方类型
     * @param triggerCode 调用方编码
     * @param systemButtonCodes 已有权限的系统按钮编码
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> getCustomButtonsWithRight(String userId, String schemaCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonTriggerType triggerType, String triggerCode, java.util.List<String> systemButtonCodes);
    /**
     * 获取上一次登录记录
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.LoginLogModel getLatestLoginRecord(String userId);
}
