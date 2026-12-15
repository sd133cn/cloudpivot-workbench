// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 通过用户id查询管理员信息
 * 
 * @param userId 用户id
 * 
 * @return 管理员信息
 */
public interface AdminFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 通过用户id查询管理员信息
     * 
     * @param userId 用户id
     * 
     * @return 管理员信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getByUserId(String userId);
    /**
     * 通过parentId查询管理员信息
     * 
     * @param parentId 父id
     * 
     * @return 管理员信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getByParentId(String parentId);
    /**
     * 通过管理员类型查询管理员列表
     * 
     * @param adminType 管理员类型
     * 
     * @return 管理员信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getByAdminType(com.authine.cloudpivot.engine.enums.type.AdminType adminType);
    /**
     * 通过管理员类型查询管理员列表 分页
     * 
     * @param adminType 管理员类型
     * @param pageable 分页参数
     * 
     * @return 管理员信息分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.AdminModel> getByAdminType(com.authine.cloudpivot.engine.enums.type.AdminType adminType, org.springframework.data.domain.Pageable pageable);
    /**
     * 通过管理员类型及搜索条件查询管理员列表
     * 
     * @param adminType 管理员类型
     * @param createdBy 创建者
     * @param searchWord 关键字
     * @param pageable 分页参数
     * 
     * @return 管理员信息分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.AdminModel> searchAdminByType(com.authine.cloudpivot.engine.enums.type.AdminType adminType, String createdBy, String searchWord, org.springframework.data.domain.Pageable pageable);
    /**
     * 通过用户id，管理员类型批量查询管理员
     * 
     * @param userIds 用户id集合
     * @param adminType 管理员类型
     * @param pageable 分页参数
     * 
     * @return 管理员信息分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.AdminModel> getByUserIdsAndAdminType(java.util.List<String> userIds, com.authine.cloudpivot.engine.enums.type.AdminType adminType, org.springframework.data.domain.Pageable pageable);
    /**
     * 通过用户id和管理员类型获取系统管理员和应用管理员
     * 
     * @param adminType 管理员类型
     * @param userId 用户id
     * 
     * @return 管理员信息
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel getByAdminTypeAndUserId(com.authine.cloudpivot.engine.enums.type.AdminType adminType, String userId);
    /**
     * 查找所有管理员列表
     * 
     * @return 管理员信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getList();
    /**
     * 通过id查询管理员列表
     * 
     * @param ids 管理员id
     * 
     * @return 管理员信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getList(java.util.List<String> ids);
    /**
     * 通过id删除管理员
     * 
     * @param id 管理员id
     * 
     * @return Integer
     */
    Integer deleteById(String id);
    /**
     * Deprecated. 已没有数据管理员
     * 
     * @param departmentId 流程发起部门
     * @param schemaCode 模型编码
     * @param isDeleted 删除标识
     * 
     * @return 数据管理员集合
     */
    java.util.List<String> getDataAdmin(String departmentId, String schemaCode, Boolean isDeleted);
    /**
     * Deprecated. 已没有数据管理员
     * 
     * @param departmentId 流程发起部门
     * @param schemaCode 模型编码
     * @param isDeleted 删除标识
     * @param appCode 应用编码
     * 
     * @return 数据管理员集合
     */
    java.util.List<String> getDataAdmin(String departmentId, String schemaCode, Boolean isDeleted, String appCode);
    /**
     * 查找系统管理员
     * 
     * @param isDeleted 删除标识
     * 
     * @return 管理员id集合
     */
    java.util.List<String> getSystemAdmin(Boolean isDeleted);
    /**
     * Deprecated.
     */
    java.util.List<String> getDataAdmin(String appCode);
    /**
     * Deprecated. 已没有数据管理员
     * 
     * @param departmentId 流程发起部门
     * @param schemaCode 模型编码
     * @param appCode 应用编码
     * 
     * @return 数据管理员集合
     */
    java.util.List<String> getDataAdmin(String departmentId, String schemaCode, String appCode);
    /**
     * 查找系统管理员
     * 
     * @return 系统管理员id集合
     */
    java.util.List<String> getSystemAdmin();
    /**
     * 保存管理员
     * 
     * @param model 管理员信息
     * 
     * @return 管理员信息
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel save(com.authine.cloudpivot.engine.api.model.system.AdminModel model);
    /**
     * 修改管理员
     * 
     * @param model 管理员信息
     * 
     * @return 管理员信息
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel update(com.authine.cloudpivot.engine.api.model.system.AdminModel model);
    /**
     * 根据id获取管理员信息
     * 
     * @param id 管理员信息表主键
     * 
     * @return 管理员信息
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel get(String id);
    /**
     * 删除管理员
     * 
     * @param model 管理员信息
     */
    void delete(com.authine.cloudpivot.engine.api.model.system.AdminModel model);
    /**
     * 根据id删除管理员
     * 
     * @param id 管理员信息表主键
     */
    void delete(String id);
    /**
     * 保存管理员权限组
     * 
     * @param model 应用管理关联对象
     * 
     * @return 应用管理关联对象
     */
    com.authine.cloudpivot.engine.api.model.permission.AdminPermissionGroupModel saveAdminPermissionGroup(com.authine.cloudpivot.engine.api.model.permission.AdminPermissionGroupModel model);
    /**
     * 更新管理员权限组
     * 
     * @param model 应用管理关联对象
     * 
     * @return 应用管理关联对象
     */
    com.authine.cloudpivot.engine.api.model.permission.AdminPermissionGroupModel updateAdminPermissionGroup(com.authine.cloudpivot.engine.api.model.permission.AdminPermissionGroupModel model);
    /**
     * 删除管理员权限组
     * 
     * @param model 应用管理关联对象
     */
    void deleteAdminPermissionGroup(com.authine.cloudpivot.engine.api.model.permission.AdminPermissionGroupModel model);
    /**
     * 根据管理员id获取权限组列表
     * 
     * @param id 应用管理关联对象id
     * 
     * @return 应用管理关联对象列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AdminPermissionGroupModel> getAdminPermissionGroupListByAdminId(String id);
    /**
     * 通过管理员类型查询管理员列表
     * 
     * @param adminType 管理员类型
     * 
     * @return 管理员列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getAdminsByAdminType(com.authine.cloudpivot.engine.enums.type.AdminType adminType);
    /**
     * 通过用户id批量查询管理员
     * 
     * @param ids 管理员id
     * @param adminType 管理员类型
     * @param pageable 管理员分页列表
     * 
     * @return Page
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.AdminModel> getAdminsByUserIds(java.util.List<String> ids, com.authine.cloudpivot.engine.enums.type.AdminType adminType, org.springframework.data.domain.Pageable pageable);
    /**
     * 通过管理员类型查询管理员列表分页
     * 
     * @param adminType 管理员类型
     * @param pageable 分页信息
     * 
     * @return Page
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.AdminModel> getAdminsByAdminType(com.authine.cloudpivot.engine.enums.type.AdminType adminType, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据用户id查询管理员
     * 
     * @param userId 用户id
     * 
     * @return 管理员列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getAdminByUserId(String userId);
    /**
     * 通过 id 查询管理员
     * 
     * @param id 管理员id
     * 
     * @return 管理员
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel getAdmin(String id);
    /**
     * 通过 parentId 查询管理员
     * 
     * @param parentId 上级id
     * 
     * @return 管理员列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getAdminByParentId(String parentId);
    /**
     * 更新管理员
     * 
     * @param adminModels 待更新的管理员
     * 
     * @return 更新后的管理员
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> updateAdmins(java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> adminModels);
    /**
     * 通过管理员id删除管理员
     * 
     * @param id 管理员id
     * 
     * @return 删除的成功的数据数量
     */
    Integer removeAdmin(String id);
    /**
     * 根据管理员类型和用户id 查找管理员
     * 
     * @param adminType 管理员类型
     * @param userId 用户id
     * 
     * @return 管理员
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel getAdminByAdminTypeAndUserId(com.authine.cloudpivot.engine.enums.type.AdminType adminType, String userId);
    /**
     * 根据历史数据更新前台权限组
     * 
     * @param admin 管理员model
     */
    void updateAdminGroups(com.authine.cloudpivot.engine.api.model.system.AdminModel admin);
    /**
     * 根据编码查询应用权限
     * 
     * @param appPackageCode 编码
     * 
     * @return 管理员管理范围列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel> getAppPackageScopeListByAppPackageCode(String appPackageCode);
    /**
     * 根据id删除应用权限
     * 
     * @param id 管理范围id
     */
    void deleteAppPackageScope(String id);
    /**
     * 根据管理员id查询应用权限
     * 
     * @param adminId 管理员id
     * 
     * @return 管理员管理范围列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel> getAppPackageScopeListByAdminId(String adminId);
    /**
     * 保存管理员配置
     * 
     * @param appPackageScopeModel 管理员管理范围列表
     * 
     * @return 管理员管理范围
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel saveAppPackageScope(com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel appPackageScopeModel);
    /**
     * 根据管理员id删除应用范围
     * 
     * @param adminId 管理员id
     */
    void deleteAppPackageScopeByAdminId(String adminId);
    /**
     * 添加登录授权用户/部门/角色
     * 
     * @param createLicensePermModel 新增授权数据
     * 
     * @return true/false
     */
    boolean addLicensePerm(com.authine.cloudpivot.engine.api.model.permission.CreateLicensePermModel createLicensePermModel);
    /**
     * 根据授权类型查询授权数据
     * 
     * @param bizType 授权类型
     * 
     * @return 授权类型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.license.LicensePermModel> findLicensePermByBizType(com.authine.cloudpivot.engine.enums.status.LicensePermBizType bizType);
    /**
     * 授权开关是否打开
     * 
     * @return true/false
     */
    boolean getLicensePermGateway();
    /**
     * 授权用户数
     * 
     * @return int
     */
    int countPermUserNum();
    /**
     * 用户是否被授权
     * 
     * @param userId 用户id
     * 
     * @return true/false
     */
    boolean checkUserOfAuthority(String userId);
    /**
     * 通过用户id获取管理员信息
     * 
     * @param userIdList 用户id集合
     * 
     * @return Map>
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel>> mapByUserIdList(java.util.List<String> userIdList);
    /**
     * 是否管理员
     * 
     * @param userId 用户id
     * 
     * @return true/false
     */
    Boolean isAdmin(String userId);
    /**
     * 是否系统管理员
     * 
     * @param userId 用户id
     * 
     * @return true/false
     */
    Boolean isSysManager(String userId);
    /**
     * 是否子管理员
     * 
     * @param userId 用户id
     * 
     * @return true/false
     */
    Boolean isSubManager(String userId);
    /**
     * Deprecated.
     * 
     * @param userId 用户Id
     * @param schemaCode 模型编码
     * 
     * @return true/false
     */
    Boolean isDataManagerForApp(String userId, String schemaCode);
    /**
     * Deprecated. 已没有数据管理员
     * 
     * @param userId 用户id
     * @param appCode 应用编码
     * 
     * @return true/false
     */
    Boolean isDataManagerForApp2(String userId, String appCode);
    /**
     * 获取用户所有管理员类型
     * 
     * @param userId 用户id
     * 
     * @return 管理员类型枚举列表
     */
    java.util.List<com.authine.cloudpivot.engine.enums.type.AdminType> getAllAdminType(String userId);
    /**
     * 获取应用管理员及超级管理员信息
     * 
     * @param userId user Id
     * @param isNeedAdmin 是否需要获取到超级管理员
     * 
     * @return 管理员配置模型
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel getAppAdminByUserId(String userId, boolean isNeedAdmin);
    /**
     * Deprecated. 已没有数据管理员
     * 
     * @param userId user Id
     * 
     * @return 管理员配置模型
     */
    com.authine.cloudpivot.engine.api.model.system.AdminModel getDataManaerByUserId(String userId);
    /**
     * 检验管理员是否配置有模型权限
     * 
     * @param manager 管理员
     * @param schemaCode 业务模型编码
     * 
     * @return Boolean
     */
    Boolean checkManagerApp(com.authine.cloudpivot.engine.api.model.system.AdminModel manager, String schemaCode);
    /**
     * 检验管理员是否配置对应模型权限
     * 
     * @param manager 管理员
     * @param appCode 应用编码
     * 
     * @return Boolean
     */
    Boolean checkManagerAppWithAppCode(com.authine.cloudpivot.engine.api.model.system.AdminModel manager, String appCode);
    /**
     * Deprecated. 已没有数据管理员
     * 
     * @param manager 管理员
     * @param schemaCode 业务模型编码
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.DepartmentScopeModel> getDataManagerForDepartments(com.authine.cloudpivot.engine.api.model.system.AdminModel manager, String schemaCode);
    /**
     * 获取用户管理员类型,适用要拿到多个类型
     * 
     * @param userId 用户Id
     * 
     * @return String[]
     */
    String[] getAdminTypes(String userId);
    /**
     * 获取用户管理员列表
     * 
     * @param userId 用户id
     * 
     * @return 用户管理员信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.AdminModel> getUserAdminList(String userId);
}
