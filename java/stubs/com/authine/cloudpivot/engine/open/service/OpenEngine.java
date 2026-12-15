package com.authine.cloudpivot.engine.open.service;

import com.authine.cloudpivot.engine.component.query.api.FilterExpression;
import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.enums.type.SettingType;
import com.authine.cloudpivot.engine.open.OpenEngineContext;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectOptions;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizSchema;
import com.authine.cloudpivot.engine.open.domain.comment.BizComment;
import com.authine.cloudpivot.engine.open.domain.common.BizAttachment;
import com.authine.cloudpivot.engine.open.domain.common.Dictionary;
import com.authine.cloudpivot.engine.open.domain.common.DictionaryRecord;
import com.authine.cloudpivot.engine.open.domain.common.Job;
import com.authine.cloudpivot.engine.open.domain.common.SystemSetting;
import com.authine.cloudpivot.engine.open.domain.integration.BizService;
import com.authine.cloudpivot.engine.open.domain.integration.BizServiceMethod;
import com.authine.cloudpivot.engine.open.domain.message.Message;
import com.authine.cloudpivot.engine.open.domain.message.SimpleTextMessage;
import com.authine.cloudpivot.engine.open.domain.organization.Department;
import com.authine.cloudpivot.engine.open.domain.organization.DepartmentUser;
import com.authine.cloudpivot.engine.open.domain.organization.Role;
import com.authine.cloudpivot.engine.open.domain.organization.RoleGroup;
import com.authine.cloudpivot.engine.open.domain.organization.RoleUser;
import com.authine.cloudpivot.engine.open.domain.organization.User;
import com.authine.cloudpivot.engine.open.domain.permission.Admin;
import com.authine.cloudpivot.engine.open.domain.permission.BizPropertyPermissionGroup;
import com.authine.cloudpivot.engine.open.domain.permission.PermissionGroup;
import com.authine.cloudpivot.engine.open.domain.workflow.PermittedAction;
import com.authine.cloudpivot.engine.open.domain.workflow.WorkItem;
import com.authine.cloudpivot.engine.open.domain.workflow.WorkflowInstance;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 业务规则引擎门面（与云枢运行时反编译接口对齐，去掉 javax.annotation 注解）。
 * 业务规则里通过 this.getOpenEngine(request) 获取实例。
 */
public interface OpenEngine {
    // ---- 业务对象 CRUD ----
    String createBizObject(BizObject bizObject);

    List<String> batchCreateBizObjects(List<BizObject> bizObjects, boolean invokeBizRule);

    void deleteBizObject(String schemaCode, String bizObjectId);

    void updateBizObject(BizObject bizObject, boolean invokeCalculateRule);

    void updateBizObject(BizObject bizObject, BizObjectOptions options);

    long countBizObject(BizObjectQuery bizObjectQuery);

    List<BizObject> listBizObjects(BizObjectQuery bizObjectQuery);

    BizObject getBizObject(String schemaCode, String bizObjectId, List<String> queryChildCodes);

    Object executeCustomBizRule(String schemaCode, String bizRuleCode, Object request);

    BizSchema getSchemaByCode(String schemaCode);

    // ---- 流程 ----
    WorkflowInstance getWorkflowInstance(String workflowInstanceId);

    WorkflowInstance getWorkflowInstanceByBizObjectId(String bizObjectId);

    WorkItem getWorkItem(String workItemId);

    List<WorkItem> listWorkItems(String workflowInstanceId, boolean isFinished);

    String startWorkflowInstance(String departmentId, String userId, String workflowCode, BizObject bizObject, boolean finishStart);

    boolean submitWorkItem(String workItemId, boolean approval);

    boolean rejectWorkItem(String workItemId, String rejectToActivityCode, boolean submitToReject);

    boolean forwardWorkItem(String workItemId, String participant);

    boolean assistWorkItem(String workItemId, List<String> participants);

    boolean circulateWorkItem(String workItemId, List<String> participants);

    boolean adjustWorkItem(String workItemId, List<String> participants);

    boolean retrieveWorkItem(String workflowInstanceId, String activityCode);

    boolean canRetrieve(String workflowInstanceId, String activityCode);

    PermittedAction getPermittedActionByWorkItemId(String workItemId);

    boolean activateActivity(String workflowInstanceId, String activityCode);

    boolean adjustActivity(String workflowInstanceId, String activityCode, List<String> participants);

    boolean cancelActivity(String workflowInstanceId, String activityCode);

    boolean finishWorkflowInstance(String workflowInstanceId);

    boolean deleteWorkflowInstance(String workflowInstanceId);

    boolean cancelWorkflowInstance(String workflowInstanceId);

    // ---- 评论 ----
    String createBizComment(BizComment bizComment);

    List<BizComment> listBizComments(String workflowInstanceId);

    // ---- 业务服务 ----
    BizService getBizServiceByCode(String serviceCode);

    List<BizServiceMethod> getBizServiceMethods(String serviceCode);

    BizServiceMethod getBizServiceMethodByCode(String serviceCode, String methodCode);

    Object invokeBizServiceMethod(String schemaCode, String bizObjectId, String serviceCode, String methodCode, Map<String, Object> args, long milliSeconds);

    // ---- 部门 ----
    Department createDepartment(Department department);

    Department updateDepartment(Department department);

    void removeDepartment(Department department);

    Department getDepartment(String departmentId);

    List<Department> getParentDepartments(String departmentId, boolean excludedRemove);

    List<Department> getDepartmentsByDepartmentIds(List<String> departmentIds);

    List<Department> getDepartmentsByUserId(String userId);

    List<Department> getChildDepartmentsByDepartmentId(String departmentId, boolean recursive, boolean excludedRemove);

    String getDepartmentPathByDepartmentId(String departmentId);

    DepartmentUser createDepartmentUser(DepartmentUser departmentUser);

    DepartmentUser updateDepartmentUser(DepartmentUser departmentUser);

    void deleteDepartmentUser(DepartmentUser departmentUser);

    List<DepartmentUser> getDepartmentUsersByDepartmentIds(List<String> departmentIds);

    List<DepartmentUser> getDepartmentUsersByUserIds(List<String> userIds);

    // ---- 角色 ----
    RoleGroup createRoleGroup(RoleGroup roleGroup);

    RoleGroup updateRoleGroup(RoleGroup roleGroup);

    void deleteRoleGroup(RoleGroup roleGroup);

    List<RoleGroup> getRoleGroupsByIds(List<String> ids);

    RoleGroup getRoleGroupByRoleCode(String roleCode);

    List<RoleGroup> getRoleGroupsByParentId(String parentId);

    List<RoleGroup> getRoleGroupsByName(String roleGroupName);

    @Deprecated
    RoleGroup getRoleGroupBySourceId(String sourceId);

    RoleGroup getRoleGroupByCorpIdAndSourceId(String corpId, String sourceId);

    List<RoleGroup> getRoleGroupsByCorpId(String corpId);

    Role createRole(Role role);

    Role updateRole(Role role);

    void deleteRole(Role role);

    Role getRole(String id);

    Role getRoleByCode(String code);

    List<Role> getRolesByRoleGroupId(String roleGroupId);

    List<Role> getRolesBySourceIds(String cropId, List<String> sourceIds);

    Map<String, List<Role>> getUserRolesByUserIds(List<String> userIds);

    RoleUser createRoleUser(RoleUser roleUser);

    RoleUser updateRoleUser(RoleUser roleUser);

    void deleteRoleUser(RoleUser roleUser);

    void deleteRoleUserByRoleId(String roleId);

    List<RoleUser> getRoleUsersByUserId(String userId);

    List<RoleUser> getRoleUsersByRoleId(String roleId);

    RoleUser getRoleUserByRoleIdAndUserId(String roleId, String userId);

    // ---- 用户 ----
    User createUser(User user);

    User updateUser(User user);

    void removeUser(User user);

    User getUserById(String id);

    User getUserByMobile(String mobile, boolean excludedRemove);

    User getUserByUsername(String username, boolean excludedRemove);

    Map<String, User> getUsers(List<String> ids);

    List<User> getUsersByRoleId(String roleId);

    List<User> getUsersByDepartmentId(String departmentId);

    List<User> searchUsersByName(String keyword, int offset, int limit);

    // ---- 权限 ----
    List<Admin> getAdminsByUserId(String userId);

    List<PermissionGroup> getPermissionGroups(String userId, String appCode);

    List<BizPropertyPermissionGroup> getPropertyPermissionGroups(String userId, String schemaCode);

    FilterExpression getFilterExpression(String userId, String schemaCode);

    Set<String> getPermittedBizRuleCodes(String userId, String schemaCode);

    // ---- 附件 ----
    String uploadFile(String originalFilename, InputStream inputStream);

    InputStream downloadFile(String refId);

    BizAttachment getBizAttachmentByRefId(String refId);

    // ---- 字典 ----
    Dictionary getDictionaryById(String id);

    Dictionary getDictionaryByCode(String code);

    List<DictionaryRecord> getDictionaryRecordsByDictionaryId(String dictionaryId);

    List<DictionaryRecord> getDictionaryRecordsByParentId(String parentId);

    // ---- 系统设置 ----
    SystemSetting getSystemSettingBySettingCode(String settingCode);

    List<SystemSetting> getSystemSettingsBySettingType(SettingType settingType);

    // ---- 定时任务 ----
    Job createJob(String groupCode, Job job);

    Job updateJob(String groupCode, String code, Job job);

    boolean deleteJob(String groupCode, String code);

    List<Job> getJobs(String groupCode);

    Job getJob(String groupCode, String code);

    boolean pauseJob(String groupCode, String code);

    boolean resumeJob(String groupCode, String code);

    // ---- 消息 ----
    void sendMessage(Message message);

    void sendSimpleTextMessage(SimpleTextMessage message);

    // ---- 上下文 ----
    String getUserId();

    void setContext(OpenEngineContext context);

    OpenEngineContext getContext();
}
