// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程管理服务接口
 * 
 * @author shild
 */
public interface WorkflowManagementFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据流程编码查询流程信息
     * 
     * @param workflowCode 流程编码
     * 
     * @return 返回流程基础信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel getWorkflowTemplateHeader(String workflowCode);
    /**
     * 根据短码查询流程信息
     * 
     * @param shortCode 短码
     * 
     * @return 返回流程基础信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel getWorkflowTemplateHeaderByShortCode(String shortCode);
    /**
     * 根据schemaCode查询流程基础信息
     * 
     * @param schemaCode 业务模型编
     * @param published 流程是否发布
     * 
     * @return List 返回流程基础信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getWorkflowTemplateHeadersBySchemaCode(String schemaCode, Boolean published);
    /**
     * 查询用户有权限的发布的流程
     * 
     * @param userId 用户ID
     * @param schemaCode 模型编码
     * @param published 是否已发布
     * 
     * @return List 返回流程基础信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getWorkflowTemplateHeadersBySchemaCode(String userId, String schemaCode, Boolean published);
    /**
     * 根据流程编码删除流程
     * 
     * @param workflowCode 流程编码
     * 
     * @return Boolean 返回删除成功的标志
     */
    Boolean removeWorkflowTemplate(String workflowCode);
    /**
     * 更新流程信息
     * 
     * @param workflowTemplateHeaderModel 流程信息
     * 
     * @return WorkflowTemplateHeaderModel 流程信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel updateWorkflowTemplateHeader(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel workflowTemplateHeaderModel);
    /**
     * 保存流程信息
     * 
     * @param workflowTemplateHeaderModel 流程信息
     * 
     * @return WorkflowTemplateHeaderModel 流程信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel addWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel workflowTemplateHeaderModel);
    /**
     * 查询草稿状态的流程模板
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程模板
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getDraftWorkflowTemplate(String workflowCode);
    /**
     * 查询已经发布的最新版本的流程模板
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程模板
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getPublishedWorkflowTemplate(String workflowCode);
    /**
     * 查询发布状态的流程模板，如果版本号为空则返回最新版本的流程模板
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * 
     * @return 流程模板
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getPublishedWorkflowTemplate(String workflowCode, Integer workflowVersion);
    /**
     * 查询最新的流程模板【版本号最大】
     * 
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getLastWorkflowTemplate(String workflowCode);
    /**
     * 根据流程编码和版本号获取流程的发起节点 流程号为空或者等于0时，返回最新版本流程的发起节点
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * 
     * @return ParticipantActivity 流程的发起节点
     */
    com.authine.cloudpivot.engine.workflow.model.activity.ParticipantActivity getOriginateActivity(String workflowCode, Integer workflowVersion);
    /**
     * 获取历史发布的流程模板
     * 
     * @param workflowCode 流程编码
     * 
     * @return 历史发布的流程模板列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel> getHistoryWorkflowTemplates(String workflowCode);
    /**
     * 获取历史发布的流程模板
     * 
     * @param workflowCode 流程编码
     * 
     * @return 历史发布的流程模板列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel> getHistoryWorkflowTemplatesExcludeContent(String workflowCode);
    /**
     * 更新流程模板
     * 
     * @param workflowTemplateModel 流程模板
     * 
     * @return true/false
     */
    Boolean updateWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel);
    /**
     * 校验流程模板
     * 
     * @param workflowTemplateModel 流程模板
     * 
     * @return 校验返回信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.ValidateMessage> validateWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel);
    /**
     * 一键发布校验流程模板
     * 
     * @param workflowTemplateModel 流程模板
     * 
     * @return 校验返回信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.ValidateMessage> validateWorkflowTemplateForPublishAll(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel);
    /**
     * 函数校验
     * 
     * @param schemaCode 业务模型编码
     * @param expression 表达式
     * 
     * @return true/false
     */
    Boolean validateWorkflowFunction(String schemaCode, String expression);
    /**
     * 发布流程模板
     * 
     * @param workflowTemplateModel 流程模板
     * 
     * @return 发布失败的提示消息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.ValidateMessage> publishWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel);
    /**
     * 发布流程模板
     * 
     * @param workflowTemplateRestSupportModel 流程模板
     * 
     * @return 发布失败的提示消息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.ValidateMessage> publishWorkflowTemplateSupport(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateRestSupportModel workflowTemplateRestSupportModel);
    /**
     * 添加流程发起权限
     * 
     * @param workflowPermissionModel 流程权限
     * 
     * @return Boolean
     */
    Boolean addWorkflowPermission(com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel workflowPermissionModel);
    /**
     * 删除流程发起权限
     * 
     * @param id 流程发起权限id
     * 
     * @return Boolean
     */
    Boolean removeWorkflowPermission(String id);
    /**
     * 获取流程发起权限
     * 
     * @param id 流程发起权限ID
     * 
     * @return 流程发起权限
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel getWorkflowPermissionModel(String id);
    /**
     * 查询流程发起权限列表
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程发起权限
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel> getWorkflowPermissions(String workflowCode);
    /**
     * 根据流程名称模糊查询流程
     * 
     * @param workflowName 流程名称
     * @param published 是否发布
     * @param language 语言 zh 中文 en 英文
     * 
     * @return List 流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getWorkflowHeaders(String workflowName, Boolean published, String language);
    /**
     * 根据流程编码查询流程关联列表
     * 
     * @param workflowCode 流程编码
     * 
     * @return List 流程关联列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowRelativeObjectModel> getWorkflowRelativeObjects(String workflowCode, Integer workflowVersion);
    /**
     * 根据关联的表单编码查询流程-业务表单关联表数据
     * 
     * @param relativeType 关联编码类型
     * @param relativeCode 关联的编码
     * 
     * @return List 流程关联列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowRelativeObjectModel> getWorkflowRelativeObjects(com.authine.cloudpivot.engine.enums.type.RelativeType relativeType, String relativeCode);
    /**
     * 通过流程编码和流程版本号删除流程-表单关联表
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * 
     * @return Boolean
     */
    Boolean removeWorkflowRelativeObject(String workflowCode, Integer workflowVersion);
    /**
     * 新增流程-表单关联
     * 
     * @param workflowBizFormModel 流程-表单
     * 
     * @return Boolean
     */
    Boolean addWorkflowRelativeObject(com.authine.cloudpivot.engine.api.model.workflow.WorkflowRelativeObjectModel workflowBizFormModel);
    /**
     * 查询所有流程流程信息
     * 
     * @param published 是否已发布
     * 
     * @return 流程信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getListTemplates(Boolean published);
    /**
     * 查询流程模板
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * 
     * @return 流程模板
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getSimplePublishedWorkflowTemplate(String workflowCode, Integer workflowVersion);
    /**
     * 查询启动活动节点以及相关流程模板数据
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * @param isSimulative 是否模拟
     * 
     * @return SingleActivityWorkflowTemplateModel
     */
    com.authine.cloudpivot.engine.api.model.workflow.SingleActivityWorkflowTemplateModel getOriginateWorkflowTemplate(String workflowCode, Integer workflowVersion, Boolean isSimulative);
    /**
     * 查询活动节点以及相关流程模板数据
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * @param activityCode 节点编码
     * 
     * @return SingleActivityWorkflowTemplateModel
     */
    com.authine.cloudpivot.engine.api.model.workflow.SingleActivityWorkflowTemplateModel getSingleActivityWorkflowTemplate(String workflowCode, Integer workflowVersion, String activityCode);
    /**
     * 根据流程名称加载目录下可发起的流程
     * 
     * @param userId 用户id
     * @param workflowName 流程名称
     * @param isMobile 是否移动端
     * @param language 语言 zh 中文 en 英文
     * 
     * @return 流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> searchWorkflowTreeByName(String userId, String workflowName, boolean isMobile, String language);
    /**
     * 获得事件标识
     * 
     * @param target 事件对象
     * 
     * @return 标识符
     */
    String getEventKey(Object target, Object model);
    /**
     * 保存草稿状态流程模板【用于系统导入】
     * 
     * @param workflowTemplateModel 流程模板
     * 
     * @return Boolean
     */
    Boolean saveDraftNoDefaultCreate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel);
    /**
     * 删除流程（包含草稿状态模板及所有已发布的模板）
     * 
     * 
     * @return Boolean
     */
    Boolean deleteByWorkflowCode(String workflowCode);
    /**
     * 根据模型编码和业务方法编码流程绑定的业务方法
     * 
     * @param schemaCode 流程编码
     * @param bizMethodCode 业务方法编码
     * 
     * @return 流程绑定的业务方法
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowRelativeEventModel> getBySchemaCodeAndBizMethodCode(String schemaCode, String bizMethodCode);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return Boolean
     */
    Boolean deleteWorkflowRelativeEventByWorkflowCode(String workflowCode);
    /**
     * 根据流程名称关键字和应用编码加载目录下可发起的流程
     * 
     * @param appCodes 应用编码
     * @param keyword 关键字
     * @param language 语言
     * 
     * @return 流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> searchWorkflowTreeByAppCodeAndKeyword(java.util.List<String> appCodes, String keyword, String language);
    /**
     * 保存流程管理员【特权人】
     * 
     * @param workflowAdminModel 流程管理员信息
     * 
     * @return 流程管理员ID
     */
    String saveWorkflowAdmin(com.authine.cloudpivot.engine.api.model.workflow.WorkflowAdminModel workflowAdminModel);
    /**
     * 删除流程管理员【特权人】
     * 
     * @param workflowAdminId 流程管理员ID
     * 
     * @return Boolean
     */
    Boolean deleteWorkflowAdmin(String workflowAdminId);
    /**
     * 根据流程编码查询流程管理员【特权人】
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程管理员列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowAdminModel> findWorkflowAdminByWorkflowCode(String workflowCode);
    /**
     * 根据ID查询流程管理员【特权人】
     * 
     * @param workflowAdminId 流程管理员ID
     * 
     * @return 流程管理员
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowAdminModel getWorkflowAdmin(String workflowAdminId);
    /**
     * 判断用户是否为流程管理员【特权人】
     * 
     * @param userId 用户ID
     * 
     * @return Boolean
     */
    Boolean isWorkflowAdmin(String userId);
    /**
     * 查询用户管理的流程【作为流程特权人】
     * 
     * @param userId 用户ID
     * 
     * @return List 流程编码
     */
    java.util.List<String> getWorkflowAdminWorkflowCodes(String userId);
    /**
     * 查询用户管理的某个流程的运维范围
     * 
     * @param userId 用户ID
     * @param workflowCode 流程编码
     * 
     * @return 运维范围
     */
    java.util.List<String> getWorkflowAdminManageScopes(String userId, String workflowCode);
    /**
     * 过滤流程模板无效数据
     * 
     * @param workflowTemplateModel 流程模板
     */
    void filterInvalidData(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel);
    /**
     * 根据appCode查询流程
     * 
     * @param appCode 应用编码
     * 
     * @return List 流程信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> findWorkflowTemplateHeaderByAppCode(String appCode);
    /**
     * 加载函数公式的树形结构
     * 
     * @param schemaCode 模型编码
     * @param type 类型：参与者函数弹窗participant或条件弹窗condition
     * 
     * @return List 函数公式列表
     */
    java.util.List<com.authine.cloudpivot.engine.workflow.model.FunctionTreeModel> listFunction(String schemaCode, String type);
    /**
     * 根据流程编码获取父级节点 拼接成字符串返回。格式：应用-目录-模型
     * 
     * @param workflowCode 流程编码
     * 
     * @return 父级节点
     */
    String getParentByWorkflowCode(String workflowCode);
    /**
     * 获取流程管理员管理的流程列表
     * 
     * @param userId 用户ID
     * 
     * @return List 流程列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getWorkflowAdminManageWorkflowsByUserId(String userId);
    /**
     * 获取用户有发起权限的部门
     * 
     * 
     * @return List 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByWorkflowPermission(String userId, String workflowCode, Boolean isMobile);
}
