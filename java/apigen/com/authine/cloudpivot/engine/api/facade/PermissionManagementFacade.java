// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 权限管理服务接口 系统管理员、应用管理员、数据管理员
 * 
 * @author luoee
 */
public interface PermissionManagementFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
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
     * 通过管理员类型查询已启用管理员列表分页
     * 
     * @param adminType 管理员类型
     * @param searchWord 搜索的姓名或者账号
     * @param createdBy 子管理员创建人
     * @param pageable 分页信息
     * 
     * @return 管理员分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.AdminModel> searchAdminByType(com.authine.cloudpivot.engine.enums.type.AdminType adminType, String createdBy, String searchWord, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据用户id查询管理员
     * 
     * @param userId 用户id
     * 
     * @return 管理员分页列表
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
     * @return List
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
     * 根据 appPackageCode 查询应用权限
     * 
     * @param appPackageCode 应用编码
     * 
     * @return 应用权限
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel getAppPackagePermission(String appPackageCode);
    /**
     * 修改应用权限
     * 
     * @param appPackagePermissionModel 应用权限
     * 
     * @return AppPackagePermissionModel
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel updateAppPackagePermission(com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel appPackagePermissionModel);
    /**
     * 添加权限组
     * 
     * @param permissionGroupModel 权限组
     * 
     * @return 权限组
     */
    com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel addPermissionGroup(com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel permissionGroupModel);
    /**
     * 修改权限组
     * 
     * @param permissionGroupModel 权限组
     * 
     * @return 权限组
     */
    com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel updatePermissionGroup(com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel permissionGroupModel);
    /**
     * 删除权限组
     * 
     * @param permissionGroupId 权限组id
     * 
     * @return 删除的成功的数据数量
     */
    Integer removePermissionGroup(String permissionGroupId);
    /**
     * 通过权限组 id 获取权限组下的模型权限
     * 
     * @param permissionGroupId 权限组id
     * 
     * @return 权限组
     */
    com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel getPermissionGroup(String permissionGroupId);
    /**
     * 通过appCode获取初始化权限组信息
     * 
     * @param appCode 应用编码
     * 
     * @return 应用权限组
     */
    com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel getInitPermissionGroupByAppCode(String appCode);
    /**
     * 通过权限组id批量查询已经配置的数据权限
     * 
     * @param permissionGroupIds 权限组id
     * 
     * @return 根据权限组分组的业务模型权限列表
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel>> getAppFunctionPermissions(java.util.List<String> permissionGroupIds);
    /**
     * 根据模型编码查询模型权限
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 业务模型权限
     */
    com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel getAppFunctionPermission(String schemaCode);
    /**
     * 通过模型编码查询数据权限
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 业务模型数据项授权定义
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionConditionModel> getAppFunctionPermissionConditions(String schemaCode);
    /**
     * 获取自定义条件
     * 
     * @param functionId 数据项权限id
     * 
     * @return 数据项权限自定义条件
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionConditionModel> getAppFunctionPermissionConditionsByFunctionId(String functionId);
    /**
     * 通过用户 id 获取应用权限
     * 
     * @param userId 用户id
     * 
     * @return 应用权限列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel> getAppPackagePermissionsByUserId(String userId);
    /**
     * 获取权限组及其内部信息
     * 
     * @param appCode 应用编码
     * @param userId 用户id
     * 
     * @return 权限组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel> getPermissionGroupsByAppCodeAndUserId(String appCode, String userId);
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
     * 添加登录授权用户/部门/角色
     * 
     * @param createLicensePermModel 新增授权数据
     * 
     * @return 成功标识
     */
    boolean addLicensePerm(com.authine.cloudpivot.engine.api.model.permission.CreateLicensePermModel createLicensePermModel);
    /**
     * 根据授权类型查询授权数据
     * 
     * @param bizType 授权类型
     * 
     * @return 授权登录用户
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.license.LicensePermModel> findLicensePermByBizType(com.authine.cloudpivot.engine.enums.status.LicensePermBizType bizType);
    /**
     * Deprecated. 迁移至license模块
     * 
     * @return true/false
     * 
     * @see LicenseFacade.getLicensePermGateway()
     */
    boolean getLicensePermGateway();
    /**
     * Deprecated. 迁移至license模块
     * 
     * @return 授权用户数
     * 
     * @see LicenseFacade.countEnabledUserNum()
     */
    int countPermUserNum();
    /**
     * Deprecated. 迁移至license模块
     * 
     * @param userId 用户id
     * 
     * @return true/false
     * 
     * @see LicenseFacade.checkUserOfAuthority(String)
     */
    boolean checkUserOfAuthority(String userId);
    /**
     * Deprecated. 迁移至组织模块
     * 
     * @param scopeModel 部门可见性
     * 
     * @return 选人控件权限域详情
     * 
     * @see DepartmentFacade.saveSelectionScope(SelectionScopeModel)
     */
    com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel saveSelectionScope(com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel scopeModel);
    /**
     * Deprecated. 迁移至组织模块
     * 
     * @param departmentId 部门id
     * 
     * @return 选人控件权限model
     * 
     * @see DepartmentFacade.getSelectionScope(String)
     */
    com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel getSelectionScope(String departmentId);
    /**
     * Deprecated. 迁移至组织模块
     * 
     * @param deptIdList 部门id列表
     * 
     * @return 选人控件权限model
     * 
     * @see DepartmentFacade.listSelectionScopeByDeptIdList(List)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel> listSelectionScopeByDeptIdList(java.util.List<String> deptIdList);
    /**
     * Deprecated. 迁移至组织模块
     * 
     * @param departmentId 部门id
     * 
     * @return 成功标识
     * 
     * @see DepartmentFacade.deleteSelectionScope(String)
     */
    boolean deleteSelectionScope(String departmentId);
    /**
     * 查询报表数据源权限
     * 
     * @param userId 用户id
     * 
     * @return 报表数据源权限模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel> listByUserId(String userId);
    /**
     * 查询某条数据流的具体权限信息
     * 
     * @param objectId 报表数据源权限id
     * 
     * @return 报表数据源权限模型
     */
    com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel getByObjectId(String objectId);
    /**
     * 批量查询数据流的具体权限信息
     * 
     * @param objectIdList 报表数据源权限列表
     * 
     * @return 报表数据源权限模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel> findByObjectIds(java.util.List<String> objectIdList);
    /**
     * 批量查询数据流的具体权限信息
     * 
     * @param model 报表数据源权限模型
     */
    void updateReportPermission(com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel model);
    /**
     * 新增数据流节点
     * 
     * @param model 报表数据源权限模型
     */
    void addReportPermission(com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel model);
    /**
     * 删除数据流节点
     * 
     * @param objectIdList 报表数据源权限id列表
     */
    void deleteReportPermission(java.util.List<String> objectIdList);
    /**
     * Deprecated. 迁移至系统权限模块
     * 
     * @param admin 管理员model
     * 
     * @see AdminFacade.updateAdminGroups(AdminModel)
     */
    void updateAdminGroups(com.authine.cloudpivot.engine.api.model.system.AdminModel admin);
    /**
     * 新增数据项权限组
     * 
     * @param bizPermGroupModel 数据项权限组
     * 
     * @return 数据项权限组
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel addBizPermGroup(com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel bizPermGroupModel);
    /**
     * 删除数据项权限组
     * 
     * @param groupId 数据项权限组id
     * 
     * @return 成功标识
     */
    Boolean removeBizPermGroupByGroupId(String groupId);
    /**
     * 根据schemaCode and propertyCode移除BizPermProperty
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * 
     * @return true/false
     */
    Boolean removeBizPermPropertyBySchemaCodeAndCode(String schemaCode, String propertyCode);
    /**
     * 获取权限组信息
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 权限组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsBySchemaCode(String schemaCode);
    /**
     * 根据应用管理权限组获取数据模型权限组信息
     * 
     * @param appPermGroupId 应用权限组id
     * 
     * @return 数据项权限组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsByAppPermGroupId(String appPermGroupId);
    /**
     * 获取权限组下的数据项权限信息
     * 
     * @param groupId 数据项权限组id
     * 
     * @return 数据项权限
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermPropertyModel> getBizPermPropertiesByGroupId(String groupId);
    /**
     * 通过用户信息和模型编码获取数据项权限组信息
     * 
     * @param userId 用户id
     * @param schemaCode 数据模型编码
     * 
     * @return 数据项权限组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsByUserIdAndSchemaCode(String userId, String schemaCode);
    /**
     * 根据应用编码查询权限
     * 
     * @param appPackageCode 应用编码
     * 
     * @return AppPackagePermissionModel 应用权限
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel getAppPackagePermissionByAppPackageCode(String appPackageCode);
    /**
     * 根据应用编码列表查询权限
     * 
     * @param appPackageCodes 应用编码列表
     * 
     * @return List 应用权限列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel> getAppPackagePermissionByAppPackageCodes(java.util.List<String> appPackageCodes);
    /**
     * 根据用户id和可见类型查询应用权限
     * 
     * @param userId 用户id
     * @param visibleType 可见类型
     * 
     * @return List 应用权限列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel> getAppPackagePermissionByUserIdAndVisibleType(String userId, com.authine.cloudpivot.engine.enums.type.VisibleType visibleType);
    /**
     * 根据可见类型查询应用权限
     * 
     * @param visibleType 可见类型
     * 
     * @return List 应用权限列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel> getAppPackagePermissionByVisibleType(com.authine.cloudpivot.engine.enums.type.VisibleType visibleType);
    /**
     * 保存应用权限
     * 
     * @param appPackagePermissionModel 应用权限模型
     * 
     * @return 应用权限
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel saveAppPackagePermission(com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel appPackagePermissionModel);
    /**
     * 更新应用权限
     * 
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel updateAppPermission(com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel appPackagePermissionModel);
    /**
     * 删除应用权限
     * 
     * @param id 应用权限id
     */
    void deleteAppPackagePermission(String id);
    void deleteAppPackagePermissionByAppCode(String appCode);
    /**
     * 根据权限组id查询权限列表
     * 
     * @param permissionGroupId 权限组id
     * 
     * @return 业务模型权限列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel> getAppFunctionPermissionListByPermissionGroupId(String permissionGroupId);
    /**
     * Deprecated. 迁移至系统权限模块
     * 
     * @param appPackageCode 应用编码
     * 
     * @return 应用可见模型
     * 
     * @see AdminFacade.getAppPackageScopeListByAppPackageCode(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel> getAppPackageScopeListByAppPackageCode(String appPackageCode);
    /**
     * Deprecated. 迁移至系统权限模块
     * 
     * @param id id
     * 
     * @see AdminFacade.deleteAppPackageScope(String)
     */
    void deleteAppPackageScope(String id);
    /**
     * Deprecated. 迁移至系统权限模块
     * 
     * @param adminId 管理员id
     * 
     * @return 应用可见模型
     * 
     * @see AdminFacade.getAppPackageScopeListByAdminId(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel> getAppPackageScopeListByAdminId(String adminId);
    /**
     * Deprecated. 迁移至系统权限模块
     * 
     * @param adminId 管理员id
     * 
     * @return 管理员-前台权限列表
     * 
     * @see AdminFacade.getAdminPermissionGroupListByAdminId(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AdminPermissionGroupModel> getAdminPermissionGroupListByAdminId(String adminId);
    /**
     * 根据编码查询权限组列表
     * 
     * @param appPackageCode 应用编码
     * 
     * @return 应用权限组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel> getPermissionGroupListByAppPackageCode(String appPackageCode);
    /**
     * 保存数据项授权定义
     * 
     * @param condition 数据项权限自定义条件
     * 
     * @return 业务模型权限
     */
    com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionConditionModel saveAppFunctionPermissionCondition(com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionConditionModel condition);
    /**
     * 保存业务模型权限
     * 
     * @param appFunctionPermissionModel 业务模型权限
     * 
     * @return 业务模型权限
     */
    com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel saveAppFunctionPermission(com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel appFunctionPermissionModel);
    /**
     * 更新业务模型权限
     * 
     * @param appFunctionPermissionModel 业务模型权限
     * 
     * @return 业务模型权限
     */
    com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel updateAppFunctionPermission(com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel appFunctionPermissionModel);
    /**
     * 根据业务模型id删除自定义权限条件
     * 
     * @param functionId 权限id
     */
    void deleteAppFunctionPermissionConditionByFunctionId(String functionId);
    /**
     * Deprecated. 迁移至系统权限模块
     * 
     * @param appPackageScopeModel 应用可见范围
     * 
     * @return 应用可见范围
     * 
     * @see AdminFacade.saveAppPackageScope(AppPackageScopeModel)
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel saveAppPackageScope(com.authine.cloudpivot.engine.api.model.permission.AppPackageScopeModel appPackageScopeModel);
    /**
     * 根据数据模型编码查询权限
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 业务模型权限
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel> getAppFunctionPermissionListBySchemaCode(String schemaCode);
    /**
     * 根据数据模型编码删除数据项权限
     * 
     * @param code 数据模型编码
     */
    void deleteAppFunctionPermissionByCode(String code);
    /**
     * Deprecated. 迁移至系统权限模块
     * 
     * @param adminId 管理员id
     * 
     * @see AdminFacade.deleteAppPackageScopeByAdminId(String)
     */
    void deleteAppPackageScopeByAdminId(String adminId);
    /**
     * 保存权限组并返回新旧权限组id对应关系
     * 
     * @param permissionGroups 应用权限组
     * @param appCode 应用编码
     * @param override 是否覆盖
     * @param codeChangeMap 旧新模型code的map
     * 
     * @return 新旧权限组id对应关系
     */
    java.util.Map<String,String> savePermissionGroups(java.util.List<com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel> permissionGroups, String appCode, Boolean override, java.util.Map<String,String> codeChangeMap);
    /**
     * 保存数据项权限
     * 
     * @param bizPermPropertyModel 数据项权限
     * 
     * @return 数据项权限
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPermPropertyModel saveBizPermProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPermPropertyModel bizPermPropertyModel);
    /**
     * 更新数据项权限
     * 
     * @param bizPermPropertyModel 数据项权限
     * 
     * @return 数据项权限
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPermPropertyModel updateBizPermProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPermPropertyModel bizPermPropertyModel);
    /**
     * 构建权限查询条件
     * 
     * @param userId 用户id
     * @param schemaCode 数据模型编码
     * @param isOwner 是否修改拥有者
     * 
     * @return 查询条件
     */
    com.authine.cloudpivot.engine.component.query.api.FilterExpression getQueryFilterExpression(String userId, String schemaCode, boolean isOwner);
    /**
     * 校验按钮权限
     * 
     * @param userId 用户id
     * @param schemaCode 数据模型编码
     * @param queryActionType 按钮类型
     * 
     * @return true/false
     */
    boolean checkButtonPermission(String userId, String schemaCode, com.authine.cloudpivot.engine.enums.type.QueryActionType queryActionType);
    /**
     * 根据schemaCode获取应用授权信息
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 应用授权信息
     */
    com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel getAppPackagePermissionBySchemaCode(String schemaCode);
    /**
     * 根据schemaCode创建默认模型权限信息
     * 
     * @param appFunction 模型信息
     */
    void createDefaultFunctionPerm(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunction);
    /**
     * 根据权限组id或者应用编码查询权限组
     * 
     * @param permissionGroupId 权限组id
     * @param appCode 应用编码
     */
    com.authine.cloudpivot.engine.api.model.permission.PermissionGroupModel getPermissionGroupByIdOrAppCode(String permissionGroupId, String appCode);
    /**
     * 更新应用权限组排序
     * 
     */
    Boolean updatePermissionGroupSort(com.authine.cloudpivot.engine.api.model.AppPermissionSortModel appPermissionSortModel);
    /**
     * 根据用户id和数据模型编码获取有权限的业务规则编码集合
     * 
     */
    java.util.Set<String> getCustomBusinessRuleWithPerm(String userId, String schemaCode);
}
