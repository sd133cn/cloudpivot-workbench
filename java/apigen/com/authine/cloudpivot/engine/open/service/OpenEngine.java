// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.open.service;

/**
 * 公开引擎
 * 
 * @param bizObject 业务对象
 * 
 * @return 业务对象id
 */
public interface OpenEngine {
    /**
     * 新增
     * 
     * @param bizObject 业务对象
     * 
     * @return 业务对象id
     */
    String createBizObject( com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject);
    /**
     * 批量新增
     * 
     * @param bizObjects 业务对象列表
     * @param invokeBizRule 是否执行业务规则
     * 
     * @return 业务数据id列表(仅当执行业务规则时返回)
     */
    java.util.List<String> batchCreateBizObjects(java.util.List<com.authine.cloudpivot.engine.domain.runtime.BizObject> bizObjects, boolean invokeBizRule);
    /**
     * 删除
     * 
     * @param schemaCode 模型编码
     * @param bizObjectId 业务数据id
     */
    void deleteBizObject( String schemaCode, String bizObjectId);
    /**
     * 更新
     * 
     * @param bizObject 业务对象
     * @param invokeCalculateRule 是否执行计算规则
     */
    void updateBizObject( com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, boolean invokeCalculateRule);
    /**
     * 统计，仅支持本地数据库统计
     * 
     * @param bizObjectQuery 查询对象
     * 
     * @return 数量
     */
    long countBizObject( com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery bizObjectQuery);
    /**
     * 列表查询
     * 
     * @param bizObjectQuery 查询对象
     * 
     * @return 业务对象列表
     */
    java.util.List<com.authine.cloudpivot.engine.domain.runtime.BizObject> listBizObjects(com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery bizObjectQuery);
    /**
     * 查询
     * 
     * @param schemaCode 模型编码
     * @param bizObjectId 业务对象id
     * @param queryChildCodes 查询的子表编码
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.domain.runtime.BizObject getBizObject( String schemaCode, String bizObjectId, java.util.List<String> queryChildCodes);
    /**
     * 执行自定义业务规则
     * 
     * @param schemaCode 模型编码
     * @param bizRuleCode 规则编码
     * @param request 请求参数(类型根据业务规则参数类型指定)
     * 
     * @return 业务规则返回值
     */
    Object executeCustomBizRule( String schemaCode, String bizRuleCode, Object request);
    /**
     * 查询模型元数据
     * 
     * @param schemaCode 模型编码
     * 
     * @return 模型元数据
     */
    com.authine.cloudpivot.engine.open.domain.bizmodel.BizSchema getSchemaByCode( String schemaCode);
    /**
     * 根据id查询流程实例
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return 流程实例
     */
    com.authine.cloudpivot.engine.open.domain.workflow.WorkflowInstance getWorkflowInstance( String workflowInstanceId);
    /**
     * 根据业务数据id查询流程实例
     * 
     * @param bizObjectId 业务数据id
     * 
     * @return 流程实例
     */
    com.authine.cloudpivot.engine.open.domain.workflow.WorkflowInstance getWorkflowInstanceByBizObjectId( String bizObjectId);
    /**
     * 根据任务id查询任务
     * 
     * @param workItemId 任务id
     * 
     * @return 流程任务
     */
    com.authine.cloudpivot.engine.open.domain.workflow.WorkItem getWorkItem( String workItemId);
    /**
     * 根据流程实例id查询任务
     * 
     * @param workflowInstanceId 流程实例id
     * @param isFinished 是否已完成
     * 
     * @return 流程任务列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.workflow.WorkItem> listWorkItems(String workflowInstanceId, boolean isFinished);
    /**
     * 发起流程
     * 
     * @param departmentId 用户部门Id
     * @param userId 用户Id
     * @param workflowCode 流程编码
     * @param bizObject 业务对象
     * @param finishStart 是否结束发起节点
     * 
     * @return 流程实例Id
     */
    String startWorkflowInstance( String departmentId, String userId, String workflowCode, com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, boolean finishStart);
    /**
     * 提交待办任务
     * 
     * @param workItemId 待办任务id
     * @param approval 是否同意 true/false
     * 
     * @return true/false
     */
    boolean submitWorkItem( String workItemId, boolean approval);
    /**
     * 驳回待办任务
     * 
     * @param workItemId 待办任务ID
     * @param rejectToActivityCode 驳回到指定的节点
     * @param submitToReject 是否可以直接提交到驳回的节点
     * 
     * @return true/false
     */
    boolean rejectWorkItem( String workItemId, String rejectToActivityCode, boolean submitToReject);
    /**
     * 转办待办任务
     * 
     * @param workItemId 待办任务ID
     * @param participant 任务接收人ID
     * 
     * @return true/false
     */
    boolean forwardWorkItem( String workItemId, String participant);
    /**
     * 协办待办任务
     * 
     * @param workItemId 待办任务ID
     * @param participants 协办人ID
     * 
     * @return true/false
     */
    boolean assistWorkItem( String workItemId, java.util.List<String> participants);
    /**
     * 传阅待办任务
     * 
     * @param workItemId 待办任务ID
     * @param participants 待阅人id
     * 
     * @return true/false
     */
    boolean circulateWorkItem( String workItemId, java.util.List<String> participants);
    /**
     * 加签待办任务
     * 
     * @param workItemId 待办任务ID
     * @param participants 任务接收人id
     * 
     * @return true/false
     */
    boolean adjustWorkItem( String workItemId, java.util.List<String> participants);
    /**
     * 撤回已办任务
     * 
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    boolean retrieveWorkItem( String workflowInstanceId, String activityCode);
    /**
     * 是否可以撤回
     * 
     * @param workflowInstanceId 流程实例id
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    boolean canRetrieve( String workflowInstanceId, String activityCode);
    /**
     * 通过任务Id获取节点许可的动作
     * 
     * @param workItemId 任务ID
     * 
     * @return 可执行的动作
     */
    com.authine.cloudpivot.engine.open.domain.workflow.PermittedAction getPermittedActionByWorkItemId( String workItemId);
    /**
     * 激活指定活动 同时会取消前置节点未完成的任务
     * 
     * @param workflowInstanceId 流程实例id
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    boolean activateActivity( String workflowInstanceId, String activityCode);
    /**
     * 调整当前活动处理人
     * 
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     * @param participants 参与者
     * 
     * @return true/false
     */
    boolean adjustActivity( String workflowInstanceId, String activityCode, java.util.List<String> participants);
    /**
     * 取消当前节点活动
     * 
     * @param workflowInstanceId 流程实例ID
     * @param activityCode 节点编码
     * 
     * @return true/false
     */
    boolean cancelActivity( String workflowInstanceId, String activityCode);
    /**
     * 结束流程
     * 
     * @param workflowInstanceId 流程实例ID
     * 
     * @return true/false
     */
    boolean finishWorkflowInstance( String workflowInstanceId);
    /**
     * 删除流程 流程相关所有数据都会被删除，包括BO数据
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return true/false
     */
    boolean deleteWorkflowInstance( String workflowInstanceId);
    /**
     * 取消流程
     * 
     * @param workflowInstanceId 流程实例ID
     * 
     * @return true/false
     */
    boolean cancelWorkflowInstance( String workflowInstanceId);
    /**
     * 保存审批意见
     * 
     * @param bizComment 审批意见对象
     * 
     * @return 审批意见id
     */
    String createBizComment( com.authine.cloudpivot.engine.open.domain.comment.BizComment bizComment);
    /**
     * 根据流程实例id查询审批意见
     * 
     * @param workflowInstanceId 流程实例id
     * 
     * @return 审批意见集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.comment.BizComment> listBizComments(String workflowInstanceId);
    /**
     * 根据业务服务编码获取业务服务
     * 
     * @param serviceCode 业务服务编码
     * 
     * @return 业务服务
     */
    com.authine.cloudpivot.engine.open.domain.integration.BizService getBizServiceByCode( String serviceCode);
    /**
     * 根据业务服务编码查询方法列表
     * 
     * @param serviceCode 业务服务编码
     * 
     * @return 业务方法列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.integration.BizServiceMethod> getBizServiceMethods(String serviceCode);
    /**
     * 根据业务服务编码、集成方法编码查询方法
     * 
     * @param serviceCode 业务服务编码
     * @param methodCode 集成方法编码
     * 
     * @return 业务服务方法
     */
    com.authine.cloudpivot.engine.open.domain.integration.BizServiceMethod getBizServiceMethodByCode( String serviceCode, String methodCode);
    /**
     * 调用业务集成方法
     * 
     * @param schemaCode 调用对象模型编码
     * @param bizObjectId 调用对象id
     * @param serviceCode 集成服务编码
     * @param methodCode 集成方法编码
     * @param args 参数
     * @param milliSeconds 调用控制参数配置，ms
     * 
     * @return 调用返回值(返回协议适配器层调用的返回结果)
     */
    Object invokeBizServiceMethod( String schemaCode, String bizObjectId, String serviceCode, String methodCode, java.util.Map<String,Object> args, long milliSeconds);
    /**
     * 新增部门
     * 
     * @param department 部门对象
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.open.domain.organization.Department createDepartment( com.authine.cloudpivot.engine.open.domain.organization.Department department);
    /**
     * 更新部门
     * 
     * @param department 部门对象
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.open.domain.organization.Department updateDepartment( com.authine.cloudpivot.engine.open.domain.organization.Department department);
    /**
     * 逻辑删除部门
     * 
     * @param department 部门对象
     */
    void removeDepartment( com.authine.cloudpivot.engine.open.domain.organization.Department department);
    /**
     * 根据部门id查询部门信息
     * 
     * @param departmentId 部门id
     * 
     * @return 部门对象
     */
    com.authine.cloudpivot.engine.open.domain.organization.Department getDepartment( String departmentId);
    /**
     * 根据部门id获取所有上级部门至根部门
     * 
     * @param departmentId 部门id
     * @param excludedRemove 是否排除逻辑删除
     * 
     * @return 部门对象集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.Department> getParentDepartments(String departmentId, boolean excludedRemove);
    /**
     * 根据id列表查询部门列表
     * 
     * @param departmentIds 部门id集合
     * 
     * @return 部门对象集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.Department> getDepartmentsByDepartmentIds(java.util.List<String> departmentIds);
    /**
     * 根据用户id获取所属的部门列表
     * 
     * @param userId 用户id
     * 
     * @return 部门对象集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.Department> getDepartmentsByUserId(String userId);
    /**
     * 根据部门id查询子部门列表
     * 
     * @param departmentId 部门id
     * @param recursive 是否递归查询
     * @param excludedRemove 是否排除逻辑删除
     * 
     * @return 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.Department> getChildDepartmentsByDepartmentId(String departmentId, boolean recursive, boolean excludedRemove);
    /**
     * 获取部门的全名路径
     * 
     * @param departmentId 部门
     * 
     * @return 部门的全名路径
     */
    String getDepartmentPathByDepartmentId( String departmentId);
    /**
     * 新增部门用户
     * 
     * @param departmentUser 部门用户
     * 
     * @return 部门用户
     */
    com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser createDepartmentUser( com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser departmentUser);
    /**
     * 更新部门用户
     * 
     * @param departmentUser 部门用户
     * 
     * @return 部门用户
     */
    com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser updateDepartmentUser( com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser departmentUser);
    /**
     * 删除部门用户
     * 
     * @param departmentUser 部门用户对象
     */
    void deleteDepartmentUser( com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser departmentUser);
    /**
     * 根据部门列表查询部门用户关系列表
     * 
     * @param departmentIds 部门id集合
     * 
     * @return 部门用户对象集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser> getDepartmentUsersByDepartmentIds(java.util.List<String> departmentIds);
    /**
     * 根据用户列表查询部门用户关系列表
     * 
     * @param userIds 用户id集合
     * 
     * @return 部门用户对象集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser> getDepartmentUsersByUserIds(java.util.List<String> userIds);
    /**
     * 新增角色组
     * 
     * @param roleGroup 角色组
     * 
     * @return 角色组
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleGroup createRoleGroup( com.authine.cloudpivot.engine.open.domain.organization.RoleGroup roleGroup);
    /**
     * 修改角色组
     * 
     * @param roleGroup 角色组
     * 
     * @return 角色组
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleGroup updateRoleGroup( com.authine.cloudpivot.engine.open.domain.organization.RoleGroup roleGroup);
    /**
     * 删除角色组
     * 
     * @param roleGroup 角色组对象
     */
    void deleteRoleGroup( com.authine.cloudpivot.engine.open.domain.organization.RoleGroup roleGroup);
    /**
     * 查询角色组
     * 
     * @param ids 角色组id
     * 
     * @return 角色组集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.RoleGroup> getRoleGroupsByIds(java.util.List<String> ids);
    /**
     * 根据角色编码查询角色组
     * 
     * @param roleCode 角色编码
     * 
     * @return 角色组
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleGroup getRoleGroupByRoleCode( String roleCode);
    /**
     * 根据父级id 来查询相关的字角色组
     * 
     * @param parentId 父级id
     * 
     * @return 角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.RoleGroup> getRoleGroupsByParentId(String parentId);
    /**
     * 根据钉钉角色组名查询角色组
     * 
     * @param roleGroupName 角色组名称
     * 
     * @return 角色组列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.RoleGroup> getRoleGroupsByName(String roleGroupName);
    /**
     * Deprecated.
     * 
     * @param sourceId 钉钉的角色组id
     * 
     * @return 角色组
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleGroup getRoleGroupBySourceId( String sourceId);
    /**
     * 根据钉钉的角色组id查询角色组
     * 
     * @param corpId 钉钉的角色组id
     * @param sourceId 钉钉的角色组id
     * 
     * @return 角色组
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleGroup getRoleGroupByCorpIdAndSourceId( String corpId, String sourceId);
    /**
     * 查询组织下的角色组列表
     * 
     * @param corpId corpId
     * 
     * @return 角色组列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.RoleGroup> getRoleGroupsByCorpId(String corpId);
    /**
     * 新增角色
     * 
     * @param role 角色
     * 
     * @return 角色
     */
    com.authine.cloudpivot.engine.open.domain.organization.Role createRole( com.authine.cloudpivot.engine.open.domain.organization.Role role);
    /**
     * 修改角色
     * 
     * @param role 角色
     * 
     * @return 角色
     */
    com.authine.cloudpivot.engine.open.domain.organization.Role updateRole( com.authine.cloudpivot.engine.open.domain.organization.Role role);
    /**
     * 删除角色
     * 
     * @param role 角色
     */
    void deleteRole( com.authine.cloudpivot.engine.open.domain.organization.Role role);
    /**
     * 根据角色ID查询角色
     * 
     * @param id 角色id
     * 
     * @return 角色
     */
    com.authine.cloudpivot.engine.open.domain.organization.Role getRole( String id);
    /**
     * 根据角色编码查询角色
     * 
     * @param code 角色编码
     * 
     * @return 角色
     */
    com.authine.cloudpivot.engine.open.domain.organization.Role getRoleByCode( String code);
    /**
     * 根据角色组id查询角色
     * 
     * @param roleGroupId 角色组id
     * 
     * @return 角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.Role> getRolesByRoleGroupId(String roleGroupId);
    /**
     * 根据sourceIds正序查询指定的企业角色集合
     * 
     * @param cropId cropId
     * @param sourceIds sourceIds
     * 
     * @return 角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.Role> getRolesBySourceIds(String cropId, java.util.List<String> sourceIds);
    /**
     * 根据用户userIds查询每个用户对应角色列表
     * 
     * @param userIds 用户id列表
     * 
     * @return 每个用户对应角色列表
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.open.domain.organization.Role>> getUserRolesByUserIds( java.util.List<String> userIds);
    /**
     * 新增角色用户
     * 
     * @param roleUser 角色用户
     * 
     * @return 角色用户
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleUser createRoleUser( com.authine.cloudpivot.engine.open.domain.organization.RoleUser roleUser);
    /**
     * 更新角色用户
     * 
     * @param roleUser 角色用户
     * 
     * @return 角色用户
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleUser updateRoleUser( com.authine.cloudpivot.engine.open.domain.organization.RoleUser roleUser);
    /**
     * 删除角色用户
     * 
     * @param roleUser 角色用户
     */
    void deleteRoleUser( com.authine.cloudpivot.engine.open.domain.organization.RoleUser roleUser);
    /**
     * 通过roleId 删除角色用户关系
     * 
     * @param roleId 角色id
     */
    void deleteRoleUserByRoleId( String roleId);
    /**
     * 根据用户id 查询角色用户关系
     * 
     * @param userId 用户id
     * 
     * @return 部门用户
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.RoleUser> getRoleUsersByUserId(String userId);
    /**
     * 根据roleId查询角色用户集合
     * 
     * @param roleId 角色Id
     * 
     * @return 角色用户集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.RoleUser> getRoleUsersByRoleId(String roleId);
    /**
     * 根据角色id和用户userId查询角色用户
     * 
     * @param roleId 角色id
     * @param userId 用户id
     * 
     * @return 角色用户
     */
    com.authine.cloudpivot.engine.open.domain.organization.RoleUser getRoleUserByRoleIdAndUserId( String roleId, String userId);
    /**
     * 新增用户
     * 
     * @param user 用户
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.open.domain.organization.User createUser( com.authine.cloudpivot.engine.open.domain.organization.User user);
    /**
     * 更新用户
     * 
     * @param user 用户对象
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.open.domain.organization.User updateUser( com.authine.cloudpivot.engine.open.domain.organization.User user);
    /**
     * 逻辑删除用户
     * 
     * @param user 用户对象
     */
    void removeUser( com.authine.cloudpivot.engine.open.domain.organization.User user);
    /**
     * 根据id 查询用户
     * 
     * @param id 用户表id
     * 
     * @return 用户对象
     */
    com.authine.cloudpivot.engine.open.domain.organization.User getUserById( String id);
    /**
     * 根据手机号查询用户对象
     * 
     * @param mobile 手机号码
     * @param excludedRemove 是否排除逻辑删除
     * 
     * @return 用户对象
     */
    com.authine.cloudpivot.engine.open.domain.organization.User getUserByMobile( String mobile, boolean excludedRemove);
    /**
     * 根据用户名查询用户对象
     * 
     * @param username 用户名
     * @param excludedRemove 是否排除逻辑删除
     * 
     * @return 用户对象
     */
    com.authine.cloudpivot.engine.open.domain.organization.User getUserByUsername( String username, boolean excludedRemove);
    /**
     * 通过用户id批量查询用户
     * 
     * @param ids 用户id集合
     * 
     * @return 用户id, 用户集合
     */
    java.util.Map<String,com.authine.cloudpivot.engine.open.domain.organization.User> getUsers(java.util.List<String> ids);
    /**
     * 根据roleId查询对应角色的用户集合
     * 
     * @param roleId 角色Id
     * 
     * @return 用户集合
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.User> getUsersByRoleId(String roleId);
    /**
     * 根据部门id 查询用户列表
     * 
     * @param departmentId 部门id
     * 
     * @return 用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.User> getUsersByDepartmentId(String departmentId);
    /**
     * 根据账号名称或者用户名称模糊查询用户列表
     * 
     * @param keyword 关键字
     * @param offset 偏移量
     * @param limit 查询条数
     * 
     * @return 用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.organization.User> searchUsersByName(String keyword, int offset, int limit);
    /**
     * 根据用户id查询管理员
     * 
     * @param userId 用户id
     * 
     * @return 管理员列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.permission.Admin> getAdminsByUserId(String userId);
    /**
     * 获取权限组及其内部信息
     * 
     * @param userId 用户id
     * @param appCode 应用编码
     * 
     * @return 权限组列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.permission.PermissionGroup> getPermissionGroups(String userId, String appCode);
    /**
     * 通过用户信息和模型编码获取数据项权限组信息
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * 
     * @return 数据项权限组列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.permission.BizPropertyPermissionGroup> getPropertyPermissionGroups(String userId, String schemaCode);
    /**
     * 构建权限查询条件
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * 
     * @return 查询条件
     */
    com.authine.cloudpivot.engine.component.query.api.FilterExpression getFilterExpression( String userId, String schemaCode);
    /**
     * 根据用户id和数据模型编码获取有权限的业务规则编码集合
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * 
     * @return 有权限的业务规则编码集合
     */
    java.util.Set<String> getPermittedBizRuleCodes(String userId, String schemaCode);
    /**
     * 文件上传
     * 
     * @param originalFilename 文件名
     * @param inputStream 文件流
     * 
     * @return 文件refId
     */
    String uploadFile( String originalFilename, java.io.InputStream inputStream);
    /**
     * 文件下载
     * 
     * @param refId 文件refId
     * 
     * @return 文件流
     */
    java.io.InputStream downloadFile( String refId);
    /**
     * 获取附件信息
     * 
     * @param refId 文件refId
     * 
     * @return 附件信息
     */
    com.authine.cloudpivot.engine.open.domain.common.BizAttachment getBizAttachmentByRefId( String refId);
    /**
     * 根据id 查询字典信息
     * 
     * @param id 字典主键id
     * 
     * @return 字典模型
     */
    com.authine.cloudpivot.engine.open.domain.common.Dictionary getDictionaryById( String id);
    /**
     * 根据编码查询字典信息
     * 
     * @param code 字典编码
     * 
     * @return 字典模型
     */
    com.authine.cloudpivot.engine.open.domain.common.Dictionary getDictionaryByCode( String code);
    /**
     * 根据字典id获取字典数据
     * 
     * @param dictionaryId 字典id
     * 
     * @return 字典数据项列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.common.DictionaryRecord> getDictionaryRecordsByDictionaryId(String dictionaryId);
    /**
     * 根据字典数据ID查询其子级数据
     * 
     * @param parentId 字典父级id
     * 
     * @return 字典数据项列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.common.DictionaryRecord> getDictionaryRecordsByParentId(String parentId);
    /**
     * 查询系统设置参数
     * 
     * @param settingCode 系统设置项编码
     * 
     * @return 系统设置项
     */
    com.authine.cloudpivot.engine.open.domain.common.SystemSetting getSystemSettingBySettingCode( String settingCode);
    /**
     * 根据类型查询系统设置参数
     * 
     * @param settingType 系统设置类型
     * 
     * @return 系统设置项列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.common.SystemSetting> getSystemSettingsBySettingType(com.authine.cloudpivot.engine.enums.type.SettingType settingType);
    /**
     * 创建job
     * 
     * @param groupCode 调度分组编码
     * @param job 调度任务对象
     * 
     * @return 调度任务对象
     */
    com.authine.cloudpivot.engine.open.domain.common.Job createJob( String groupCode, com.authine.cloudpivot.engine.open.domain.common.Job job);
    /**
     * 根据组名和任务名更新job
     * 
     * @param groupCode 调度分组编码
     * @param code 调度任务编码
     * @param job 调度对象
     * 
     * @return 调度对象
     */
    com.authine.cloudpivot.engine.open.domain.common.Job updateJob( String groupCode, String code, com.authine.cloudpivot.engine.open.domain.common.Job job);
    /**
     * 删除job
     * 
     * @param groupCode 调度分组编码
     * @param code 调度任务编码
     * 
     * @return true/false
     */
    boolean deleteJob( String groupCode, String code);
    /**
     * 获取一个调度分组下所有的jobs
     * 
     * @param groupCode 调度分组编码
     * 
     * @return 调度分组下所有Job的列表
     */
    java.util.List<com.authine.cloudpivot.engine.open.domain.common.Job> getJobs(String groupCode);
    /**
     * 根据组名和任务名获取job详情
     * 
     * @param groupCode 调度分组编码
     * @param code 调度任务编码
     * 
     * @return 如果存在则返回Job，否则返回null
     */
    com.authine.cloudpivot.engine.open.domain.common.Job getJob( String groupCode, String code);
    /**
     * 根据groupCode和code暂停一个job
     * 
     * @param groupCode 调度分组编码
     * @param code 调度任务编码
     * 
     * @return true/false
     */
    boolean pauseJob( String groupCode, String code);
    /**
     * 根据groupCode和code重启一个job
     * 
     * @param groupCode 调度分组编码
     * @param code 调度任务编码
     * 
     * @return true/false
     */
    boolean resumeJob( String groupCode, String code);
    /**
     * 发送消息
     * 
     * @param message 消息模型
     */
    void sendMessage( com.authine.cloudpivot.engine.open.domain.message.Message message);
    /**
     * 发送简单文本消息
     * 
     * @param message 简单文本消息模型
     */
    void sendSimpleTextMessage( com.authine.cloudpivot.engine.open.domain.message.SimpleTextMessage message);
    /**
     * 获取当前用户id
     * 
     * @return 用户id
     */
    String getUserId();
    /**
     * 设置上下文
     * 
     * @param context 上下文
     */
    void setContext(com.authine.cloudpivot.engine.open.OpenEngineContext context);
    /**
     * 获取上下文
     * 
     * @return 上下文
     */
    com.authine.cloudpivot.engine.open.OpenEngineContext getContext();
}
