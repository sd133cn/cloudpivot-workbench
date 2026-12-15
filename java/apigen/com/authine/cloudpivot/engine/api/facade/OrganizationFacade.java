// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 组织架构服务接口，部门、角色、用户
 * 
 * @author longhai
 */
public interface OrganizationFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * Deprecated.
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingByCorpId(String corpId);
    /**
     * Deprecated.
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingById(String id);
    /**
     * Deprecated.
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listAllRelatedCorpSetting();
    /**
     * Deprecated.
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listAllRelatedCorpSettingOrderByOrgType();
    /**
     * Deprecated.
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel saveRelatedCorpSetting(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel model);
    /**
     * Deprecated.
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel updateRelatedCorpSetting(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel model);
    /**
     * Deprecated.
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listRelatedCorpSettingByType(com.authine.cloudpivot.engine.enums.type.CorpRelatedType type);
    /**
     * Deprecated.
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listRelatedCorpSettingByCorpIdIn(java.util.List<String> corpIds);
    /**
     * Deprecated.
     * 
     */
    void deleteRelatedCorpSetting(String id);
    /**
     * Deprecated.
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listAllRelatedCorpSettingByOrgType(com.authine.cloudpivot.engine.enums.type.OrgType type);
    /**
     * Deprecated.
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingByAgentId(Long agentId);
    /**
     * Deprecated.
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getMainRelatedCorpSetting();
    /**
     * 查询组织同步详细日志列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.SynchronizeLogModel> listAllSyncLogByTrackId(String trackId);
    /**
     * 组织同步修复
     * 
     */
    Boolean fixSynchronLog(String logId, String userId);
    /**
     * 分页查询组织同步日志
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel> listAllSynchroLog(org.springframework.data.jpa.domain.Specification<com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel> specification, org.springframework.data.domain.Pageable pageable);
    /**
     * 查询组织同步日志
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel getSynchroLogById(String id);
    /**
     * Deprecated.
     * 
     * @param id 部门ID
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getDepartment(String id);
    /**
     * 根据corpid查询企业下所有部门
     * 
     * @param includeDelete 是否包含删除的部门
     * 
     * @return 部门
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByCorpId(String corpId, Boolean includeDelete);
    /**
     * 根据corpid查询角色组
     * 
     * 
     * @return 部门
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> getRoleGroupByCorpId(String corpId);
    /**
     * 根据部门ID和业务场景对应的type查询部门对象
     * 
     * @param id 部门ID
     * @param  -
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getDepartment(String id, Boolean isDeleted);
    /**
     * 根据父级部门id查询子部门
     * 
     * @param parentId 父级部门id
     * 
     * @return List 返回部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByParentId(String parentId, Boolean isDeleted);
    /**
     * 根据部门id查询部门父节点
     * 
     * @param deptIds 部门id
     * 
     * @return Map<String
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel>> getDepartmentsByParentIds(java.util.List<String> deptIds, Boolean isDeleted);
    /**
     * 根据部门id获取上级部门
     * 
     * @param id 部门id
     * 
     * @return DepartmentModel 返回上级部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getParentDepartment(String id, Boolean isDeleted);
    /**
     * 根据部门id获取所有上级部门
     * 
     * @param id 部门id
     * 
     * @return List 返回上级部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getParentDepartments(String id, Boolean remove);
    /**
     * 根据部门id获取子部门（包含叶子）
     * 
     * @param ids 部门id
     * 
     * @return List 返回部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsChildList(java.util.List<String> ids, Boolean isDeleted);
    /**
     * 通过部门名称获取所有上级部门名称
     * 
     * @param name 部门名称
     * 
     * @return 所有上级部门名称列表
     */
    java.util.Map<String,String> getParentDepartNames(String name, Boolean isDeleted);
    /**
     * 根据部门名称模糊查询部门
     * 
     * @param departmentName 部门名称
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> searchDepartmentByDepartmentName(String departmentName, Boolean isDeleted);
    /**
     * 根据部门名称模糊查询部门
     * 
     * @param departmentName 部门名称
     * 
     * @return List
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> searchDepartmentByDepartmentName(String departmentName, org.springframework.data.domain.Pageable pageable, Boolean isDeleted);
    /**
     * 根据部门名称查询部门和父类部门Id
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> searchDepartmentByDepartmentNameAndParentId(String departmentName, String parentId);
    /**
     * 根据用户id查询部门list
     * 
     * @param userId 用户id
     * 
     * @return List 返回部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByUserId(String userId, Boolean isDeleted);
    /**
     * 根据用户ids查询部门列表
     * 
     * @param userIds 用户id集合
     * 
     * @return Map 返回部门列表
     */
    java.util.Map<String,java.util.List<String>> getDepartmentsByUserIds(java.util.List<String> userIds, Boolean isDeleted);
    /**
     * 分页查询, 根据账号名称或者用户名称模糊查询用户列表
     * 
     * @param keyWord 关键字
     * @param pageable 分页
     * 
     * @return Page
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByName(String keyWord, org.springframework.data.domain.Pageable pageable, Boolean isDeleted);
    /**
     * 分页查询, 在指定的部门内根据账号名称或者用户名称模糊查询用户列表
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByNameAndDepartmentIn(String keyWord, org.springframework.data.domain.Pageable pageable, java.util.List<String> deptIdList);
    /**
     * 根据账号名称或者用户名称模糊查询用户列表
     * 
     * @param name 用户名称
     * 
     * @return Page
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByName(String name, Boolean isDeleted);
    /**
     * 根据用户ID查询用户对象
     * 
     * @param id 用户ID
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUser(String id, Boolean isDeleted);
    /**
     * 通过用户id批量查询用户
     * 
     * @param ids 用户id集合
     * 
     * @return Map
     */
    java.util.Map<String,com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsers(java.util.List<String> ids, Boolean isDeleted);
    /**
     * 根据手机号查询用户对象
     * 
     * @param mobile 手机号码
     * 
     * @return UserModel
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByMobile(String mobile, Boolean isDeleted);
    /**
     * 根据用户名查询用户对象
     * 
     * @param username 用户名
     * 
     * @return UserModel 用户对象
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUsername(String username, Boolean remove);
    /**
     * 根据部门或用户ID查询所有的具有指定角色的用户
     * 
     * @param deptIds 部门id集合
     * @param roleCode 角色编码
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByRole(java.util.List<String> deptIds, String roleCode, String corpId, Boolean isDeleted);
    /**
     * 获取用户的总人数
     * 
     * @return 用户的总人数
     */
    Integer countUser(String corpId, Boolean isDeleted);
    /**
     * 更新部门的编码
     */
    void updateDeptQueryCode(Boolean isDeleted);
    /**
     * 获取部门列表
     * 
     * @return 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartments(Boolean isDeleted);
    /**
     * Deprecated.
     * 
     * @return 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByDeptIds(java.util.List<String> deptIds);
    /**
     * Deprecated.
     * 
     * @param sourceId 钉钉的部门id
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getDepartmentBySourceId(String sourceId, Boolean isDeleted);
    /**
     * Deprecated.
     * 
     * @param sourceId 钉钉用户id
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserBySourceId(String sourceId, Boolean isDeleted);
    /**
     * Deprecated.
     * 
     * @param userId 用户id
     * 
     * @return 用户对象
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUserId(String userId, Boolean isDeleted);
    /**
     * 根据钉钉id 查询用户
     * 
     * @param userId 用户id
     * 
     * @return 用户对象
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUserIdAndCorpId(String userId, String corpId);
    /**
     * 根据钉钉的部门ids 查询部门
     * 
     * @param sourceIds 钉钉部门id列表
     * 
     * @return 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsBySourceIdIn(java.util.List<String> sourceIds, Boolean isDeleted);
    /**
     * 根据手机号查询用户对象
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByMobile(String mobile);
    /**
     * 根据用户手机和corpId获取用户信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByMobileAndCorpId(String mobile, String corpId);
    /**
     * Deprecated.
     * 
     * @return 返回根部门
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getRootDepartment();
    /**
     * 根据父级部门id查询子部门
     * 
     * @param parentId 父级部门id
     * 
     * @return List 返回部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByParentId(String parentId);
    /**
     * 根据部门id查询部门父节点
     * 
     * @param deptIds 部门id
     * 
     * @return Map>
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel>> getDepartmentsByParentIds(java.util.List<String> deptIds);
    /**
     * 根据用户id查询部门父节点
     * 
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel>> getParentDepartmentsByUserIds(java.util.List<String> userIds);
    /**
     * 根据部门id获取上级部门
     * 
     * @param id 部门id
     * 
     * @return DepartmentModel 返回上级部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getParentDepartment(String id);
    /**
     * 根据部门id获取所有上级部门
     * 
     * @param id 部门id
     * 
     * @return List 返回上级部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getParentDepartments(String id);
    /**
     * 根据部门id获取子部门（包含叶子）
     * 
     * @param ids 部门id
     * 
     * @return List 返回部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsChildList(java.util.List<String> ids);
    /**
     * 通过部门名称获取所有上级部门名称
     * 
     * @param name 部门名称
     * 
     * @return 所有上级部门名称列表
     */
    java.util.Map<String,String> getParentDepartNames(String name);
    /**
     * Deprecated.
     * 
     * @param id 部门名称
     * 
     * @return 所有上级部门名称列表
     */
    java.util.Map<String,String> getParentDepartNamesById(String id);
    /**
     * 根据部门名称模糊查询部门
     * 
     * @param departmentName 部门名称
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> searchDepartmentByDepartmentName(String departmentName);
    /**
     * 根据用户和部门关联推送到钉钉组织上
     * 
     */
    com.authine.cloudpivot.engine.api.model.ResponseResult pullDeptToDingDing(java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> departmentUserModels);
    /**
     * 根据用户列表推送到钉钉组织上
     * 
     */
    boolean pullUserToDingDing(java.util.List<String> userIds);
    /**
     * 删除钉钉部门
     * 
     */
    boolean deleteDingDept(String deptId);
    /**
     * 根据corpId获取钉钉所有部门信息
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DingDepartmentModel> getAllDingDepts(String corpId, boolean containEdu);
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getAllSourceDepts(String corpId);
    /**
     * 校验corpid,appkey,appsecret是否正确
     * 
     */
    boolean validateAppKeySecretCorpId(String corpId, String appKey, String appSecret);
    /**
     * Deprecated.
     * 
     */
    java.util.List<String> validateRelatedCorpSetting(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relatedCorpSettingModel);
    /**
     * 删除钉钉用户
     * 
     */
    boolean deleteDingUser(String userId);
    /**
     * 根据用户id查询部门list
     * 
     * @param userId 用户id
     * 
     * @return List 返回部门集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByUserId(String userId);
    /**
     * 根据用户ids查询部门列表
     * 
     * @param userIds 用户id集合
     * 
     * @return Map 返回部门列表
     */
    java.util.Map<String,java.util.List<String>> getDepartmentsByUserIds(java.util.List<String> userIds);
    /**
     * 根据角色编码查询角色组
     * 
     * @param roleCode 角色编码
     * 
     * @return 角色组
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel getRoleGroupByRoleCode(String roleCode);
    /**
     * 根据角色Id查询角色组
     * 
     * @param roleId 角色id
     * 
     * @return 角色组
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel getRoleGroupByRoleId(String roleId);
    /**
     * 查询角色组
     * 
     * @return 角色组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> getRoleGroups();
    /**
     * 查询角色组
     * 
     * @return 角色组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> getRoleGroupsByIds(java.util.List<String> ids);
    /**
     * 根据角色ID查询角色
     * 
     * @param id 角色id
     * 
     * @return 角色
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleModel getRole(String id);
    /**
     * 根据角色ID查询角色
     * 
     * @param groupId 角色id
     * @param name 角色名称
     * 
     * @return 角色
     */
    boolean getRoleInGroupIdAndName(String groupId, String name);
    /**
     * 根据groupId查询角色集合
     * 
     * @param groupId 角色组id
     * 
     * @return List 返回角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> getRolesByGroupId(String groupId);
    /**
     * 根据父级id 来查询相关的字角色组
     * 
     * @param parentId 父级id
     * 
     * @return List 返回角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> getByParentId(String parentId);
    /**
     * 根据角色编码code查询角色
     * 
     * @param code 角色编码
     * 
     * @return 返回角色
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleModel getRoleByCode(String code);
    /**
     * 根据角色ids查找对应的角色
     * 
     * @param ids 角色Id列表
     * 
     * @return List 返回角色列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> getRolesByIds(java.util.List<String> ids);
    /**
     * 根据SortKey正序查询所有的角色集合，
     * 
     * @return List 返回角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> getRoles();
    /**
     * @return List 返回角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> getRolesByBySourceIdIn(java.util.List<String> sourceIds);
    /**
     * 根据sourceIds正序查询指定的企业角色集合
     * 
     * 
     * @return List 返回角色集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> getRolesByBySourceIdInAndCorpId(java.util.List<String> sourceIds, String cropId);
    /**
     * 根据roleId查询角色用户集合
     * 
     * @param roleId 角色Id
     * 
     * @return List 角色用户集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> getRoleUsersByRoleId(String roleId);
    /**
     * 根据部门ID查询corpId列表
     * 
     */
    java.util.List<String> getCorpIdsByDeptIds(java.util.List<String> deptIds);
    /**
     * 根据用户userIds查询每个用户对应角色列表
     * 
     * @param userIds 用户id列表
     * 
     * @return Map 返回每个用户对应角色列表
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel>> getRolesByUserIds(java.util.List<String> userIds);
    /**
     * 根据用户userIds 查询每个用户对应角色用户列表
     * 
     * @param userIds 用户id列表
     * 
     * @return Map 返回每个用户对应角色用户列表
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel>> getRoleUsersByUserIds(java.util.List<String> userIds);
    /**
     * 根据角色id和用户userIds查询角色用户列表
     * 
     * @param roleId 角色id
     * @param userIds 用户id列表
     * 
     * @return Map 返回角色用户列表
     */
    java.util.Map<String,com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> getRoleUsersByRoleIdAndUserIds(String roleId, java.util.List<String> userIds);
    /**
     * 获取角色id下的所有用户id
     * 
     */
    java.util.Set<String> getUserIdsByRoleIds(java.util.List<String> roleIds);
    /**
     * 更新角色用户管理范围
     * 
     * @param roleUserModel 角色用户
     * 
     * @return 角色用户
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleUserModel updateRoleUser(com.authine.cloudpivot.engine.api.model.organization.RoleUserModel roleUserModel);
    /**
     * 批量更新角色用户管理范围
     * 
     * @param roleUserModel 角色用户
     * 
     * @return 角色用户
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> batchUpdateRoleUser(com.authine.cloudpivot.engine.api.model.organization.RoleUserModel roleUserModel);
    /**
     * 更新部门用户关系
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel updateDeptUser(com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel departmentUserModel);
    /**
     * 根据roleId查询角色用户集合
     * 
     * @param roleId 角色Id
     * 
     * @return Page 角色用户集合
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> getRoleUsersByRoleId(String roleId, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据roleId查询角色用户集合
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> getRoleUsersByRoleIdAndUserIdsOrDeptIds(String roleId, java.util.Set<String> userIds, java.util.Set<String> deptIds, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据roleId加载对应角色的用户集合
     * 
     * @param roleId 角色Id
     * 
     * @return List 返回用户集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByRoleId(String roleId);
    /**
     * 根据roleId集合加载对应角色的用户集合
     * 
     * @param roleIds 角色Id集合
     * 
     * @return List 返回用户集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByRoleIds(java.util.List<String> roleIds);
    /**
     * 分页查询，根据roleId加载对应角色的用户集合
     * 
     * @param roleId 角色Id
     * @param pageable 分页条件
     * 
     * @return Page 返回分页查询条件下的用户集合
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByRoleId(String roleId, org.springframework.data.domain.Pageable pageable);
    /**
     * 分页查询, 根据部门id 查询用户列表
     * 
     * @param deptId 部门id
     * @param pageable 分页
     * 
     * @return Page
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByDeptId(String deptId, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param deptId 部门id
     * 
     * @return 用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByDeptId(String deptId);
    /**
     * Deprecated.
     * 
     * @param deptIds 部门id列表
     * 
     * @return 用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByDeptIds(java.util.List<String> deptIds);
    /**
     * 根据部门id查询部门下的用户
     * 
     * @param deptId 部门id
     * 
     * @return 用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByDeptIdAndRoleId(String deptId, String roleId);
    /**
     * 获取部门id下的所有用户id
     * 
     */
    java.util.Set<String> getUserIdsByDepartmentIds(java.util.List<String> deptIds);
    /**
     * 分页查询, 根据账号名称或者用户名称模糊查询用户列表
     * 
     * @param keyWord 关键字
     * @param pageable 分页
     * 
     * @return Page
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByName(String keyWord, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据账号名称或者用户名称模糊查询用户列表
     * 
     * @param name 用户名称
     * 
     * @return Page
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByName(String name);
    /**
     * 根据用户名称查询用户列表
     * 
     * @param name 用户名称
     * 
     * @return Page
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUserListByName(String name);
    /**
     * 根据用户名称和部门ids查询用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByNameAndDepartmentIds(String name, java.util.List<String> departmentIds);
    /**
     * 根据用户ID查询用户对象
     * 
     * @param id 用户ID
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUser(String id);
    /**
     * 通过用户id批量查询用户
     * 
     * @param ids 用户id集合
     * 
     * @return Map
     */
    java.util.Map<String,com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsers(java.util.List<String> ids);
    /**
     * 根据手机号查询用户对象
     * 
     * @param mobile 手机号码
     * 
     * @return UserModel
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByMobile(String mobile);
    /**
     * 根据用户名查询用户对象
     * 
     * @param username 用户名
     * 
     * @return UserModel 用户对象
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUsername(String username);
    /**
     * 根据部门或用户ID查询所有的具有指定角色的用户
     * 
     * @param deptIds 部门id集合
     * @param roleCode 角色编码
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUsersByRole(java.util.List<String> deptIds, String roleCode, String corpId);
    /**
     * 根据用户名CorpId查询用户对象
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUserNameAndCorpId(String username, String corpId);
    /**
     * 发起组织机构同步
     * 
     * @return Object
     */
    Object syncOrganization(String userId, String relatedId, Integer isSyncRoleScope, Integer isSyncDeptSetting, Integer isSyncDirectManager);
    /**
     * Deprecated.
     * 
     * @param parameter 参数
     * 
     * @return 同步结果
     */
    Object incrementalSync(Object parameter);
    /**
     * 增量同步组织机构
     * 
     * @param parameter 参数
     * 
     * @return 同步结果
     */
    String incrementalSync(java.util.Map<String,String> parameter);
    /**
     * 获取用户的总人数
     * 
     * @return 用户的总人数
     */
    Integer countUser(String corpId);
    /**
     * 获取用户的总人数
     */
    Integer countUser();
    /**
     * 获取用户的总人数
     * 
     * @return 云枢用户的总人数
     */
    Integer countCPUser();
    /**
     * Deprecated.
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel getRoleGroupBySourceId(String sourceId);
    /**
     * 新增角色组
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel addRoleGroup(com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel roleGroup);
    /**
     * 修改角色组
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel updateRoleGroup(com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel roleGroup);
    /**
     * Deprecated.
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleModel getRoleBySourceId(String sourceId);
    /**
     * 新增角色
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleModel addRole(com.authine.cloudpivot.engine.api.model.organization.RoleModel role);
    /**
     * 修改角色
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleModel updateRole(com.authine.cloudpivot.engine.api.model.organization.RoleModel role);
    /**
     * 根据角色id和用户userId查询角色用户
     * 
     * @param roleId 角色id
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleUserModel getRoleUserByRoleIdAndUserId(String roleId, String userId);
    /**
     * 删除角色用户
     * 
     * @param roleUser 角色而用户
     */
    void removeRoleUser(com.authine.cloudpivot.engine.api.model.organization.RoleUserModel roleUser);
    /**
     * 通过roleId 删除角色用户关系
     * 
     * @param roleId 角色id
     */
    void removeRoleUserByRoleId(String roleId);
    /**
     * 删除角色
     * 
     * @param roleModel 角色对象
     */
    void removeRole(com.authine.cloudpivot.engine.api.model.organization.RoleModel roleModel);
    /**
     * 删除角色组
     * 
     * @param roleGroupModel 角色组对象
     */
    void removeRoleGroup(com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel roleGroupModel);
    /**
     * 更新部门的编码
     */
    void updateDeptQueryCode();
    /**
     * 获取部门列表
     * 
     * @return 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartments();
    /**
     * 根据部门id 获取部门用户关系列表
     * 
     * @return 部门用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> getDepartmentUsersByDeptId(String departmentId);
    /**
     * Deprecated.
     * 
     * @return 部门用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> getDepartmentUsersByDeptIdsIn(java.util.List<String> deptIds);
    /**
     * Deprecated.
     * 
     * @return 部门用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> getDepartmentUsersByUserIdsIn(java.util.List<String> userIds);
    /**
     * 根据用户id、部门id 获取部门用户关系列表
     * 
     * @return 部门用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> getDepartmentUsersByUserIdsInAndDeptId(java.util.List<String> userIds, String deptId);
    /**
     * 根据用户id 获取部门用户关系列表
     * 
     * @return 部门用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> getDepartmentUsersByUserIdsAndDeptIds(java.util.List<String> userIds, java.util.List<String> deptIds);
    /**
     * 根据用户id 获取部门用户关系列表
     * 
     * @param userId 用户id
     * 
     * @return 部门用户列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> getDepartmentUsersByUserId(String userId);
    /**
     * 根据用户id删除用户
     * 
     * @param userId 用户id
     */
    void removeUserById(String userId);
    /**
     * 删除部门用户关系
     * 
     * @param deptUser 部门用户对象
     */
    void removeDeptUser(com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel deptUser);
    /**
     * 删除部门
     * 
     * @param department 部门
     */
    void removeDepartment(com.authine.cloudpivot.engine.api.model.organization.DepartmentModel department);
    /**
     * 根据钉钉的部门id 查询
     * 
     * @param sourceId 钉钉的部门id2
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getDepartmentBySourceId(String sourceId);
    /**
     * 根据钉钉的部门id和企业corpId 查询
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getDepartmentBySourceIdAndCorpId(String sourceId, String corpId);
    /**
     * 新增部门
     * 
     * @param departmentModel 部门对象
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel addDepartment(com.authine.cloudpivot.engine.api.model.organization.DepartmentModel departmentModel);
    /**
     * 更新部门
     * 
     * @param departmentModel 部门对象
     * 
     * @return 部门
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel updateDepartment(com.authine.cloudpivot.engine.api.model.organization.DepartmentModel departmentModel);
    /**
     * 根据部门ID获取当前部门的主管
     * 
     * @param deptId 部门对象
     * 
     * @return 主管列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getDeptManagersByDeptId(String deptId);
    /**
     * Deprecated.
     * 
     * @param sourceId 钉钉用户id
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserBySourceId(String sourceId);
    /**
     * 通过钉钉的用户unionId 查询用户
     * 
     * @param sourceId 钉钉用户id
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserBySourceIdAndCorpId(String sourceId, String corpId);
    /**
     * 根据部门id 和 用户id 查询部门用户关系记录
     * 
     * @param deptId 部门id
     * @param userId 用户id
     * 
     * @return 部门用户
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel getDepartmentUserByDeptIdAndUserId(String deptId, String userId);
    /**
     * 更新用户
     * 
     * @param deptUser 部门用户
     * 
     * @return 部门用户
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel addDepartmentUser(com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel deptUser);
    /**
     * 新增角色用户
     * 
     * @param roleUserModel 角色用户
     * 
     * @return 角色用户
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleUserModel addRoleUser(com.authine.cloudpivot.engine.api.model.organization.RoleUserModel roleUserModel);
    /**
     * 新增角色用户
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.SimpleRoleUserModel addRoleUser(com.authine.cloudpivot.engine.api.model.organization.SimpleRoleUserModel roleUserModel);
    /**
     * 保存用户
     * 
     * @param userModel 用户
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel addUser(com.authine.cloudpivot.engine.api.model.organization.UserModel userModel);
    /**
     * 保存用户
     * 
     * @param userModel 用户
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel addUserAndDeptRole(com.authine.cloudpivot.engine.api.model.organization.UserModel userModel, java.util.List<String> deptIds, java.util.List<String> roles);
    /**
     * 更新用户
     * 
     * @param userModel 用户对象
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel updateUser(com.authine.cloudpivot.engine.api.model.organization.UserModel userModel);
    /**
     * Deprecated.
     * 
     * @param userId 用户id
     * 
     * @return 用户对象
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUserId(String userId);
    /**
     * 根据id 查询用户
     * 
     * @param id 用户表id
     * 
     * @return 用户对象
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserById(String id);
    /**
     * 根据钉钉的部门ids 查询部门
     * 
     * @param sourceIds 钉钉部门id列表
     * 
     * @return 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsBySourceIdIn(java.util.List<String> sourceIds);
    /**
     * 根据钉钉的部门ids 查询部门
     * 
     * @param sourceIds 钉钉部门id列表
     * @param cropId 企业corpId
     * 
     * @return 部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsBySourceIdInAndCorpId(java.util.List<String> sourceIds, String cropId);
    /**
     * 根据部门id 和用户id 查询部门用户关系
     * 
     * @param userId 用户id
     * 
     * @return 部门用户
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> getRoleUsersByUserId(String userId);
    /**
     * 根据钉钉角色组名查询角色组
     * 
     * @param roleGroupName 角色组名称
     * 
     * @return 角色组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> getRoleGroupsByName(String roleGroupName);
    /**
     * 根据钉钉角色名查询角色
     * 
     * @param roleName 角色名称
     * 
     * @return 角色列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> getRolesByName(String roleName);
    /**
     * 新增用户并关联部门
     * 
     */
    boolean addUserAndUserDept(com.authine.cloudpivot.engine.api.model.organization.UserModel user, java.util.List<String> deptIds);
    /**
     * 根据角色名称模糊查询角色
     * 
     * @param roleName 部门名称
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> searchRoleByRoleName(String roleName);
    /**
     * 根据角色组id查询角色
     * 
     * @param groupId 角色组id
     * @param pageable 分页
     * 
     * @return Page
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.RoleModel> getRolePagesByGroupId(String groupId, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据角色组名称模糊查询角色组
     * 
     * @param roleGroupName 角色组名称
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> searchRoleGroupByRoleName(String roleGroupName);
    /**
     * 根据角色组ID获取角色组
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel getRoleGroup(String id);
    /**
     * 根据角色ID和部门ID获取角色关系
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleUserModel getRoleUserByRoleIdAndDeptId(String roleId, String deptId);
    /**
     * 根据学生id获取家庭成员
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getParentsByChildrenUserIds(java.util.List<String> userIds);
    /**
     * 根据学生id获取家庭成员关联关系
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> getParentsDeptUserByStudentIds(java.util.List<String> userIds);
    /**
     * 根据学生id获取班主任
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getTeacherByStudentIds(java.util.List<String> studentIds);
    /**
     * 根据授权用户配置是否开始
     */
    boolean getLicensePermGateway();
    /**
     * 根据用户信息获取用户是否授权
     * 
     */
    java.util.Map<String,Boolean> getLicensePermUsersByUserIds(java.util.List<String> userIds);
    /**
     * 获取最长的部门等级
     * 
     * @param  -
     */
    int getMaxDepartmentLevel();
    /**
     * 导入的时候保存部门列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DepartmentImportResultBO> saveDepartments(java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> saveDepartments);
    /**
     * 获取所有的用户（包含被删除与冻结的）
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> findAllUser();
    /**
     * 获取所有可用的用户
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> findAllUserExceptDeleted();
    /**
     * 根据员工工号查找主企业的用户
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel searchUserByEmployeeNo(String employeeNo);
    /**
     * 根据员工工号和企业corpId查找企业的用户
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel searchUserByEmployeeNoAndCorpId(String employeeNo, String corpId);
    /**
     * 查询用户
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchUserWithCondition(com.authine.cloudpivot.engine.api.model.organization.UserConditionModel userConditionModel, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getRootDepartmentByCorpId(String corpId);
    /**
     * 同步指定部门下钉钉部门和用户
     * 
     */
    java.util.List<String> syncDingTalkDepartments(String corpId, java.util.List<com.authine.cloudpivot.engine.api.model.organization.DingDepartmentModel> dingDepartmentModels, String userId);
    /**
     * 根据corpid获取accessToken
     * 
     */
    String getAccessToken(String corpId, String dataSourceType);
    /**
     * 根据corpid 获取JsapiTicket
     * 
     */
    String getJsapiTicket(String corpId);
    /**
     * @param filedName 扩展字段名称 extend开头
     * @param value 值
     * @param corpId 组织corpId 可为空
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByExtend(String filedName, String value, String corpId);
    /**
     * @param filedName 扩展字段名称 extend开头
     * @param value 值
     * @param corpId 组织corpId 可为空
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> getDepartmentsByExtend(String filedName, String value, String corpId);
    /**
     * 查询离职用户列表
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchDemissionUsers(org.springframework.data.domain.Pageable pageable);
    /**
     * 查询离职用户列表
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> searchLeaveUsers(String keyword, org.springframework.data.domain.Pageable pageable);
    /**
     * 查询部门列表的corpId列表
     * 
     */
    java.util.List<String> getDepartmentCorpIdsByIds(java.util.List<String> deptIdList);
    /**
     * 获取所有部门列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> findAllDepartments(Boolean isDeleted);
    /**
     * 清除部门缓存
     */
    void cleanAllDepartmentCache();
    /**
     * 清除用户缓存
     */
    void cleanAllUserCache();
    /**
     * 通过corpId获取用户
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> getUsersByCorpId(String corpId);
    /**
     * 通过userId获取直属主管配置
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.OrgDirectManagerModel> listUserManagerByUserId(String userId);
    /**
     * 更新用户直属主管配置
     * 
     */
    void updateUserManagerConfig(String userId, java.util.List<com.authine.cloudpivot.engine.api.model.organization.OrgDirectManagerModel> modelList);
    /**
     * 删除用户相关所有直属主管配置
     * 
     */
    void deleteUserManagerConfig(String userId);
    /**
     * 根据corpId分组统计用户数
     */
    java.util.Map<String,Long> countUserGroupByCorpId();
    /**
     * 根据corpId分组统计部门数
     */
    java.util.Map<String,Long> countDeptGroupByCorpId();
    /**
     * 批量更新用户部门
     * 
     */
    void batchUpdateDeptUser(java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> editDeptUserList, java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> deleteDeptUserList, java.util.List<String> userIdList, String targetDept, java.util.List<String> userIds, String sourceId);
    /**
     * 批量更新用户主部门
     * 
     */
    void batchUpdateUser(java.util.List<String> userIdList, String deptId);
    /**
     * 批量更新用户主部门
     * 
     */
    void deleteAllDeptUser(java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> deleteDeptUserList);
    /**
     * 批量删除用户直属领导关系
     * 
     */
    void deleteDirectManage(java.util.List<String> userIds, String sourceDept);
    /**
     * Deprecated.
     * 
     */
    void registerCallbackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relatedCorpSettingModel);
    /**
     * 根据corpId和角色组名称获取角色组列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> getRoleGroupsByCorpIdAndName(String corpId, String name);
    /**
     * 统计授权用户数
     * 
     */
    Integer countPermUserNum(java.util.List<String> authUsers, java.util.List<String> authDeparts, java.util.List<String> authRoles);
    /**
     * 连接测试钉钉集成
     * 
     */
    void checkDingTalkIntegration(String corpId, String corpSecret, String appKey, String appSecret, String agentId, String pcServerUrl, String mobileServerUrl, String userId);
    /**
     * 测试连接门户访问配置
     * 
     */
    void checkPortalConfig(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel dingTalk);
}
