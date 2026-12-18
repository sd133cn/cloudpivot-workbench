# OpenEngine 全量接口（业务规则内 `this.getOpenEngine(request)` 取得）

签名对齐运行时反编译类（脚手架 `stubs/.../open/service/OpenEngine.java` 与此一致）。

**诚实边界**：分组 1、2 是业务规则日常面，桩完整可用。分组 3-10 的返回值/参数领域类（`User`/`Department`/`WorkItem`/`Message`/`Dictionary` 等）在桩里是**无成员占位类**：能声明、能作为参数传，但调用它们的 getter/setter **编译不过**——真实成员需查云枢文档或反编译运行时 jar 后再用。

## 1. 业务对象 CRUD（日常核心）

```java
String createBizObject(BizObject bo);                       // 返回新数据 id
List<String> batchCreateBizObjects(List<BizObject> bos, boolean invokeBizRule);
void deleteBizObject(String schemaCode, String bizObjectId);
void updateBizObject(BizObject bo, boolean invokeCalculateRule); // 常用 false
void updateBizObject(BizObject bo, BizObjectOptions options);    // options 为占位类
long countBizObject(BizObjectQuery query);
List<BizObject> listBizObjects(BizObjectQuery query);
BizObject getBizObject(String schemaCode, String id, List<String> queryChildCodes);
Object executeCustomBizRule(String schemaCode, String bizRuleCode, Object request);
BizSchema getSchemaByCode(String schemaCode);               // BizSchema 为占位类
```

## 2. 查询（见 references/query.md，此处不重复）

**规则 → 规则调用**（`executeCustomBizRule`，2026-12-18 用户提供的平台官方编码示例）：第三参为 `Object`——官方示例传**目标规则要操作的 BizObject**，不需要 BO 时传 `null`；`schemaCode`/`ruleCode` = 被调用规则的模型编码与规则编码：

```java
OpenEngine openEngine = this.getOpenEngine(request);
// 调用可视化（默认）方式开发的规则：先取得目标规则要执行的 BO
List<BizObject> bizObjectList = openEngine.listBizObjects(new BizObjectQuery() {
    @Override
    public String getSchemaCode() { return "LPTt5Oue"; }
});
if (bizObjectList.size() == 0) return;
openEngine.executeCustomBizRule("LPTt5Oue", "kBIcSofe", bizObjectList.get(0)); // 第三参 = 目标 BizObject

// 调用编码方式开发的自定义业务规则：不需要 BO 直接传 null
openEngine.executeCustomBizRule("LPTt5Oue", "MoxcSDsd", null);
```

诚实边界：官方示例只演示传 BizObject/null，传 `Request` 实例是否被运行时接受未实测；customParams 如何透传官方示例未展示。

**被调方视角**（2026-12-18 用户提供的第二份官方示例）：类名口径 `[模型编码][规则编码]Handler`（模型 `LPTt5Oue` + 规则 `MoxcSDsd` → `LPTt5OueMoxcSDsdHandler`）。调用方传 `null` 时，被调规则 `handle(Request)` 里 `request.getData().getBizObject()` 仍能取到当前 BO；典型用法是读当前单据数据、拼目标模型数据项、`createBizObject` 写入另一模型：

```java
BizObject bizObject = request.getData().getBizObject();   // 当前 bo（调用方传 null 也取得到）
Map<String, Object> targetBoData = new HashMap<>();
targetBoData.put("ShortText1678094601671", "自定义按钮执行编码方式规则");
openEngine.createBizObject(new BizObject("LPTt5Oue", null, targetBoData)); // 写目标模型
return bizObject;
```

## 3. 流程

```java
WorkflowInstance getWorkflowInstance(String workflowInstanceId);
WorkflowInstance getWorkflowInstanceByBizObjectId(String bizObjectId);
WorkItem getWorkItem(String workItemId);
List<WorkItem> listWorkItems(String workflowInstanceId, boolean isFinished);
String startWorkflowInstance(String deptId, String userId, String workflowCode, BizObject bo, boolean finishStart);
boolean submitWorkItem(String workItemId, boolean approval);          // 审批通过并提交
boolean rejectWorkItem(String workItemId, String rejectToActivityCode, boolean submitToReject);
boolean forwardWorkItem(String workItemId, String participant);       // 转办
boolean assistWorkItem(String workItemId, List<String> participants); // 加签
boolean circulateWorkItem(String workItemId, List<String> participants); // 传阅
boolean adjustWorkItem(String workItemId, List<String> participants); // 调整参与者
boolean retrieveWorkItem(String workflowInstanceId, String activityCode); // 撤回
boolean canRetrieve(String workflowInstanceId, String activityCode);
PermittedAction getPermittedActionByWorkItemId(String workItemId);
boolean activateActivity(String workflowInstanceId, String activityCode);
boolean adjustActivity(String workflowInstanceId, String activityCode, List<String> participants);
boolean cancelActivity(String workflowInstanceId, String activityCode);
boolean finishWorkflowInstance(String workflowInstanceId);
boolean deleteWorkflowInstance(String workflowInstanceId);
boolean cancelWorkflowInstance(String workflowInstanceId);
```

## 4. 评论与业务服务

```java
String createBizComment(BizComment bizComment);
List<BizComment> listBizComments(String workflowInstanceId);
BizService getBizServiceByCode(String serviceCode);
List<BizServiceMethod> getBizServiceMethods(String serviceCode);
BizServiceMethod getBizServiceMethodByCode(String serviceCode, String methodCode);
Object invokeBizServiceMethod(String schemaCode, String bizObjectId, String serviceCode, String methodCode, Map<String, Object> args, long milliSeconds);
```

## 5. 组织：部门

```java
Department createDepartment(Department d); / updateDepartment / removeDepartment
Department getDepartment(String departmentId);
List<Department> getParentDepartments(String departmentId, boolean excludedRemove);
List<Department> getDepartmentsByDepartmentIds(List<String> ids);
List<Department> getDepartmentsByUserId(String userId);
List<Department> getChildDepartmentsByDepartmentId(String departmentId, boolean recursive, boolean excludedRemove);
String getDepartmentPathByDepartmentId(String departmentId);
DepartmentUser createDepartmentUser(DepartmentUser du); / updateDepartmentUser / deleteDepartmentUser
List<DepartmentUser> getDepartmentUsersByDepartmentIds(List<String> departmentIds);
List<DepartmentUser> getDepartmentUsersByUserIds(List<String> userIds);
```

## 6. 组织：角色

```java
RoleGroup createRoleGroup(RoleGroup g); / updateRoleGroup / deleteRoleGroup
List<RoleGroup> getRoleGroupsByIds(List<String> ids);
RoleGroup getRoleGroupByRoleCode(String roleCode);
List<RoleGroup> getRoleGroupsByParentId(String parentId);
List<RoleGroup> getRoleGroupsByName(String name);
RoleGroup getRoleGroupByCorpIdAndSourceId(String corpId, String sourceId); // 另有 @Deprecated 的 getRoleGroupBySourceId(sourceId)
List<RoleGroup> getRoleGroupsByCorpId(String corpId);
Role createRole(Role r); / updateRole / deleteRole
Role getRole(String id); / getRoleByCode(String code)
List<Role> getRolesByRoleGroupId(String roleGroupId);
List<Role> getRolesBySourceIds(String corpId, List<String> sourceIds);
Map<String, List<Role>> getUserRolesByUserIds(List<String> userIds);
RoleUser createRoleUser(RoleUser ru); / updateRoleUser / deleteRoleUser / deleteRoleUserByRoleId(String roleId)
List<RoleUser> getRoleUsersByUserId(String userId); / getRoleUsersByRoleId(String roleId)
RoleUser getRoleUserByRoleIdAndUserId(String roleId, String userId);
```

## 7. 组织：用户

```java
User createUser(User u); / updateUser / removeUser
User getUserById(String id);
User getUserByMobile(String mobile, boolean excludedRemove);
User getUserByUsername(String username, boolean excludedRemove);
Map<String, User> getUsers(List<String> ids);
List<User> getUsersByRoleId(String roleId);
List<User> getUsersByDepartmentId(String departmentId);
List<User> searchUsersByName(String keyword, int offset, int limit);
```

## 8. 权限与附件

```java
List<Admin> getAdminsByUserId(String userId);
List<PermissionGroup> getPermissionGroups(String userId, String appCode);
List<BizPropertyPermissionGroup> getPropertyPermissionGroups(String userId, String schemaCode);
FilterExpression getFilterExpression(String userId, String schemaCode);
Set<String> getPermittedBizRuleCodes(String userId, String schemaCode);
String uploadFile(String originalFilename, InputStream inputStream);   // 返回 refId
InputStream downloadFile(String refId);
BizAttachment getBizAttachmentByRefId(String refId);
```

## 9. 字典 / 系统设置 / 定时任务

```java
Dictionary getDictionaryById(String id); / getDictionaryByCode(String code)
List<DictionaryRecord> getDictionaryRecordsByDictionaryId(String dictionaryId);
List<DictionaryRecord> getDictionaryRecordsByParentId(String parentId);
SystemSetting getSystemSettingBySettingCode(String settingCode);
List<SystemSetting> getSystemSettingsBySettingType(SettingType settingType);
Job createJob(String groupCode, Job job); / updateJob(groupCode, code, job) / deleteJob(groupCode, code)
List<Job> getJobs(String groupCode); / getJob(groupCode, code)
boolean pauseJob(String groupCode, String code); / resumeJob(groupCode, code)
```

## 10. 消息与上下文

```java
void sendMessage(Message message);
void sendSimpleTextMessage(SimpleTextMessage message); // 两者成员均为占位，构造前先核实字段
String getUserId();                                     // 当前上下文用户 id
void setContext(OpenEngineContext context);
OpenEngineContext getContext();
```
