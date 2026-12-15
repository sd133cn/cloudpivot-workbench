// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 查询角色编码列表
 * 
 */
public interface RoleFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 查询角色编码列表
     * 
     */
    java.util.List<String> listRoleCodeByIds(java.util.List<String> ids);
    /**
     * 查询角色用户关系列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> listDeptTypeRoleUserByUserId(String userId);
    /**
     * 查询角色
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleModel get(String id);
    /**
     * 查询角色列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> listByIds(java.util.List<String> ids);
    /**
     * 根据角色编码查询角色信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleModel getByRoleCode(String roleCode);
    /**
     * 判断记录是否存在
     * 
     */
    Boolean existRecord(String id);
    /**
     * 根绝角色列表查询角色用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> listRoleUserByRoleIds(java.util.List<String> roleIds);
    /**
     * 根据角色查询角色用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> listRoleUserByRoleId(String roleId);
    /**
     * 根据角色与部门列表分页查询角色用户列表
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> listRoleUsersByRoleIdAndDeptIdList(String roleId, java.util.List<String> deptIdList, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据用户查询角色用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> listRoleUserByUserId(String userId);
    /**
     * 根据用户查询角色用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleUserModel> listRoleUserByUserIds(java.util.List<String> userIds);
    /**
     * 根据用户id与角色id查询角色用户关系记录
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.RoleUserModel getRoleUserByRoleIdAndUserId(String roleId, String userId);
    /**
     * 查询用户的角色用户关系列表
     * 
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel>> mapByUserIds(java.util.List<String> userIds);
    /**
     * 更新组织id
     * 
     */
    void updateCorpId(String oldId, String corpId);
    /**
     * 更新角色组的组织id
     * 
     */
    void updateRoleGroupCorpId(String oldId, String corpId);
    /**
     * 查询组织下的角色组列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> listRoleGroupByCorpId(String corpId);
    /**
     * 根据角色组id删除角色
     * 
     */
    void deleteByGroupId(String groupId);
    /**
     * 删除角色组
     * 
     */
    void deleteRoleGroup(String groupId);
    /**
     * 根绝角色id和用户id列表删除角色用户关系
     * 
     */
    void deleteRoleUserByRoleIdAndUserIds(String roleId, java.util.List<String> userIdList);
    /**
     * 根据角色组编码查询角色列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> listByRoleGroupIdList(java.util.List<String> roleGroupIdList);
    /**
     * 查询所有字角色组
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> listChildGroupByParentId(String parentId);
    /**
     * 批量插入角色
     * 
     */
    void batchInsertRole(java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> roleList);
    /**
     * 查询所有角色
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleModel> listAll();
    /**
     * 查询所有角色组
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel> listAllRoleGroup();
    com.authine.cloudpivot.engine.api.model.organization.RoleGroupModel getRoleGroupByCorpIdAndSourceId(String corpId, String sourceId);
}
