// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 应用管理服务接口类 应用 |- 业务模型 |- 流程
 * 
 * @author longhai
 */
public interface AppManagementFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 获取所有未被逻辑删除的应用列表
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackages();
    /**
     * 获取所有的应用列表
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAllAppPackages();
    /**
     * 根据删除标识获取应用列表
     * 
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackagesByHasDelete(boolean hasDelete);
    /**
     * 根据应用id获取应用
     * 
     * @param id 应用id
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackage(String id);
    /**
     * 通过微应用标示查询数据
     * 
     * @param agentId 钉钉微应用标识
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByAgentId(String agentId);
    /**
     * 根据应用编码获取应用
     * 
     * @param appCode 应用编码
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByCode(String appCode);
    /**
     * 忽略删除属性，根据应用编码获取应用
     * 
     * @param appCode 应用编码
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByCodeIgnoreDelete(String appCode);
    /**
     * 根据应用编码列表获取应用列表
     * 
     * @param appCodes 应用编码
     * 
     * @return 应用对象
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackagesByCodes(java.util.List<String> appCodes);
    /**
     * 更新应用
     * 
     * @param appPackage 待更新的应用对象
     * 
     * @return 更新后的应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel updateAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackage);
    /**
     * 根据应用编码修改应用的的排序号
     * 
     * @param appCode 应用编码
     * @param sortKey 排序号
     * 
     * @return 重新排序后的应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> updateAppPackageSortKey(String appCode, Integer sortKey);
    /**
     * 根据应用编码、应用分组编码修改应用的的排序号
     * 
     * @param packCode 应用编码
     * @param sortKey 排序号
     * @param appGroupCode 应用分组编码
     * 
     * @return 重新排序后的应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> updateAppPackageSortKey(String packCode, Integer sortKey, String appGroupCode);
    /**
     * 通过应用id删除应用 删除应用需要先手动删除应用下所有的分组和业务模型
     * 
     */
    void removeAppPackage(String id);
    /**
     * 创建应用
     * 
     * @param appPackage 待创建的应用对象
     * 
     * @return 创建成功后返回应用
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel addAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackage);
    /**
     * 根据应用编码与模型名称查询模型树
     * 
     * @param appCode 应用编码
     * @param name 模型名称
     * 
     * @return 业务模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> searchAppFunctionsByPackCodeAndName(String appCode, String name);
    /**
     * 根据目录id或模型id获取目录或模型对象
     * 
     * @param id 目录id或模型id
     * 
     * @return 目录或模型对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel getAppFunction(String id);
    /**
     * 导入业务模型数据
     * 
     * @param map 数据map对象 用JSON描述: {"BizSchema":{业务模型}, "BizSheet":{业务表单}, "WorkflowTemplate":{流程模型}, "BizQuery":{业务列表}, "BizMethod":{业务方法}, "BizMethodMapping":{业务方法映射关系}, "coverAble":"是否覆盖", "parentId":"父id", "userId":"用户id"}
     * 
     * @return true成功/false失败
     */
    Boolean addWorkflowPackage(java.util.Map<String,Object> map);
    /**
     * 根据应用编码和关键字查询模型列表 如果应用编码不为空，则通过应用编码和模型名称来查询模型节点 如果应用编码为空，则通过模型名称来查询模型节点
     * 
     * @param appCode 应用编码
     * @param name 模型节点名称
     * 
     * @return 模型节点列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> searchFunctionsByPackCodeAndName(String appCode, String name);
    /**
     * 根据业务模型编码获取业务模型
     * 
     * @param functionCode 业务模型编码
     * 
     * @return 业务模型对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel getAppFunctionByCode(String functionCode);
    /**
     * 忽略删除标记，根据业务模型编码获取业务模型
     * 
     * @param functionCode 业务模型编码
     * 
     * @return 业务模型对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel getAppFunctionByCodeIgnoreDelete(String functionCode);
    /**
     * 根据应用编码获取所有模型节点流程委托用
     * 
     * @param appCode 应用编码
     * 
     * @return 应用下所有模型节点
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByPackCodeForTrust(String appCode);
    /**
     * 根据应用编码获取所有模型节点
     * 
     * @param appCode 应用编码
     * 
     * @return 应用下所有模型节点
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByPackCode(String appCode);
    /**
     * 根据应用编码获取所有模型节点 过滤非发布的数据模型
     * 
     * @param appCode 应用编码
     * 
     * @return 模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByAppCode(String appCode);
    /**
     * 根据应用编码和删除标识查询AppFunction
     * 
     * @param appCode 应用编码
     * @param deleted 删除标识
     * 
     * @return 模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByAppCodeAndDeleted(String appCode, boolean deleted);
    /**
     * 根删除状态获取所有模型节点
     * 
     * @param status 删除状态
     * 
     * @return 模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByDeletedStatus(boolean status);
    /**
     * 根删除状态获取所有应用
     * 
     * @param status 删除状态
     * 
     * @return 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListByDeletedStatus(boolean status);
    /**
     * 根据应用编码以及类型获取所有模型节点
     * 
     * @param appCode 应用编码
     * @param type 模型类型
     * 
     * @return 模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getListByPackCodeAndType(String appCode, com.authine.cloudpivot.engine.enums.type.NodeType type);
    /**
     * 根据应用编码获取所有模型节点，根据应用编码分组
     * 
     * @param appCodes 应用编码
     * 
     * @return 应用下所有模型节点
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel>> getAppFunctionsByPackCodes(java.util.List<String> appCodes);
    /**
     * 根据父节点id获取业务模型列表
     * 
     * @param parentId 分组id
     * 
     * @return 分组下业务模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByParentId(String parentId);
    /**
     * 根据父节点id获取业务模型列表 忽略删除标识
     * 
     * @param parentId 分组id
     * 
     * @return 分组下业务模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByParentIdIgnoreDeleted(String parentId);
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
     * Deprecated.
     * 
     * @param admin 管理员model
     * 
     * @see AdminFacade.updateAdminGroups(AdminModel)
     */
    void updateAdminGroups(com.authine.cloudpivot.engine.api.model.system.AdminModel admin);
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
     * 根据模型编码和分组id修改业务模型的排序号
     * 
     * @param code 模型编码
     * @param sortKey 排序号
     * @param parentId 分组id
     * 
     * @return true成功/false失败
     */
    Boolean updateAppFunctionSortKey(String code, int sortKey, String parentId);
    /**
     * 更新业务模型
     * 
     * @param appFunction 待更新的业务模型对象
     * 
     * @return 更新后的业务莫西性对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel updateAppFunction(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunction);
    /**
     * 更新业务模型 不忽略 deleted
     * 
     * @param appFunction 待更新的业务模型对象
     * 
     * @return 更新后的业务莫西性对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel updateAppFunctionMarkDeleted(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunction);
    /**
     * 根据模型id删除业务模型 删除业务模型，同时会删除业务模型所有的数据项、表单、列表、流程 删除业务模型时，需要手动删除业务模型生成的业务数据
     * 
     * @param id 业务模型id
     * 
     * @return true成功/false失败
     */
    Boolean removeAppFunction(String id);
    /**
     * 创建业务模型，同时会生成菜数据模型、默认表单、默认列表
     * 
     * @param appFunction 业务模型对象
     * 
     * @return 业务模型对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel addAppFunction(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunction);
    /**
     * 新增自定义页面
     * 
     * @param customPageModel 自定义页面对象
     * 
     * @return 自定义页面对象
     */
    com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel addCustomPage(com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel customPageModel);
    /**
     * 更新自定义页面
     * 
     * @param customPageModel 自定义页面对象
     * 
     * @return 自定义页面对象
     */
    com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel updateCustomPage(com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel customPageModel);
    /**
     * 删除自定义页面
     * 
     * @param code 自定义页面编码
     * 
     * @return true成功/false失败
     */
    Boolean removeCustomPage(String code);
    /**
     * 获取自定义页面信息
     * 
     * @param code 自定义页面编码
     * 
     * @return 自定义页面对象
     */
    com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel getCustomPageByCode(String code);
    /**
     * 通过打开方式获取自定义页面
     * 
     * @param openModeType 打开方式
     * 
     * @return 自定义页面列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel> getCustomPagesByOpenModel(com.authine.cloudpivot.engine.enums.type.OpenModeType openModeType);
    /**
     * 校验应用是否可以删除
     * 
     * @param appCode 应用编码
     * 
     * @return true成功/false失败
     */
    Boolean checkAppPackageRemovable(String appCode);
    /**
     * Deprecated.
     * 
     * @param property 数据项
     * @param subSchema 子表数据项
     * 
     * @return true成功/false失败
     * 
     * @see 新建模型数据项,如果存在子表数据项，需要先创建
     */
    Boolean addBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel subSchema);
    /**
     * 添加数据项
     * 
     * @param property 数据项模型
     * @param subSchema 子表数据模型
     * @param isImport 是否导入
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.addBizProperty(BizPropertyModel, BizSchemaModel, Boolean)
     */
    Boolean addBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel subSchema, Boolean isImport);
    /**
     * Deprecated.
     * 
     * @param propertySchemaModel 数据项模型和数据模型的组合模型
     * @param isImport 是否导入
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.addBizPropertySupport(BizPropertySchemaSuportModel, Boolean)
     */
    Boolean addBizPropertySupport(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertySchemaSuportModel propertySchemaModel, Boolean isImport);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型拜纳姆
     * @param sortKeyMapping 数据项排序值集合
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.sortPropertys(String, Map)
     */
    Boolean sortPropertys(String schemaCode, java.util.Map<String,Integer> sortKeyMapping);
    /**
     * 校验数据项是否存在
     * 
     * @param code 数据项编码
     * 
     * @return true or false
     * 
     * @see ModelManagementFacade.checkBizPropertyExit(String)
     */
    Boolean checkBizPropertyExit(String code);
    /**
     * 根据数据项编码获取数据项
     * 
     * @param code 数据项编码
     * 
     * @return 数据项列表
     * 
     * @see ModelManagementFacade.getBizPropertyListByCode(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getBizPropertyListByCode(String code);
    /**
     * Deprecated.
     * 
     * @param property 数据项
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.addBizProperty(BizPropertyModel)
     */
    Boolean addBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property);
    /**
     * Deprecated.
     * 
     * @param property 数据项
     * @param subSchema 子表数据项
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.updateBizProperty(BizPropertyModel, BizSchemaModel)
     */
    Boolean updateBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel subSchema);
    /**
     * Deprecated.
     * 
     * @param propertySchemaModel 子表数据项
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.updateBizProperty(BizPropertySchemaSuportModel)
     */
    Boolean updateBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertySchemaSuportModel propertySchemaModel);
    /**
     * Deprecated.
     * 
     * @param property 数据项
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.updateBizProperty(BizPropertyModel)
     */
    Boolean updateBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property);
    /**
     * 根据模型编码和数据项编码，删除数据项，同时要对数据表进行更新
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * @param published 已发布
     * 
     * @return true成功/false失败]
     */
    Boolean removeBizPropertyByCode(String schemaCode, String propertyCode, boolean published);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 数量
     * 
     * @see ModelManagementFacade.countBizPropertyReference(String)
     */
    Integer countBizPropertyReference(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * 
     * @return true存在/false不存在
     * 
     * @see ModelManagementFacade.existsBizPropertyCode(String, String)
     */
    Boolean existsBizPropertyCode(String schemaCode, String propertyCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param summaryJson 标题内容
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.updateBizSchemaSummary(String, String)
     */
    Boolean updateBizSchemaSummary(String schemaCode, String summaryJson);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * 
     * @return 数据项
     * 
     * @see ModelManagementFacade.getBizProperty(String, String)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel getBizProperty(String schemaCode, String propertyCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 数据模型
     * 
     * @see ModelManagementFacade.getBizSchemaBySchemaCode(String, Boolean)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel getBizSchemaBySchemaCode(String schemaCode, Boolean isPublish);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param enable 有效状态
     * 
     * @see ModelManagementFacade.setBusinessRuleEnable(String, Boolean)
     */
    void setBusinessRuleEnable(String schemaCode, Boolean enable);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 数据模型
     * 
     * @see ModelManagementFacade.getBizSchemaBySchemaCode(String)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel getBizSchemaBySchemaCode(String schemaCode);
    /**
     * 获取所有已发布的数据模型
     * 
     * @return 数据模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel> getAllPublishBizSchema();
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 存在返回true， 不存在返回false
     * 
     * @see ModelManagementFacade.existsBizSchemaCode(String)
     */
    Boolean existsBizSchemaCode(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param userId 用户id
     * 
     * @return 成功true/失败false
     * 
     * @see ModelManagementFacade.publishBizSchema(String, String)
     */
    Boolean publishBizSchema(String schemaCode, String userId);
    /**
     * Deprecated.
     * 
     * @return 分组、数据模型
     * 
     * @see ApplicationFacade.getAppFunctions()
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctions();
    /**
     * 通过关联模型编码获取反向关联模型数据
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 业务模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsByRelativedCode(String schemaCode);
    /**
     * 通过模型编码获取反向关联模型数据,包含主表子表的关联数据项
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 业务模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAllAppFunctionsByRelativedCode(String schemaCode);
    /**
     * 通过模型编码获取反向关联模型数据,包含主表子表的关联数据项
     * 
     * @param schemaCode 业务模型编码
     * @param needFilterDeleted 是否需要过滤删除数据
     * 
     * @return 业务模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAllAppFunctionsByRelativedCodeNeedFilterDeleted(String schemaCode, boolean needFilterDeleted);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 表单
     * 
     * @see ModelManagementFacade.getBizForms(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormHeaderModel> getBizForms(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param shortCode 表单短码
     * 
     * @return 表单
     * 
     * @see ModelManagementFacade.getBizFormByShortCode(String)
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getBizFormByShortCode(String shortCode);
    /**
     * Deprecated.
     * 
     * @param id 表单id
     * 
     * @return 表单
     * 
     * @see ModelManagementFacade.getBizFormById(String)
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getBizFormById(String id);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param formCode 表单编码
     * 
     * @return 表单
     * 
     * @see ModelManagementFacade.getBizForm(String, String)
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getBizForm(String schemaCode, String formCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码吗
     * @param formCode 表单编码
     * 
     * @return 表单
     * 
     * @see ModelManagementFacade.getPublishBizForm(String, String)
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getPublishBizForm(String schemaCode, String formCode);
    /**
     * Deprecated.
     * 
     * @param bizFormModel 表单对象
     * 
     * @return 表单
     * 
     * @see ModelManagementFacade.addBizForm(BizFormModel)
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel addBizForm(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel);
    /**
     * Deprecated.
     * 
     * @param bizFormDesignModel 表单对象
     * 
     * @return true/false
     * 
     * @see ModelManagementFacade.addBizFormByDesignModel(BizFormDesignModel)
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel addBizFormByDesignModel(com.authine.cloudpivot.engine.api.model.bizform.BizFormDesignModel bizFormDesignModel);
    /**
     * Deprecated.
     * 
     * @param bizFormModel 表单对象
     * 
     * @return true/false
     * 
     * @see ModelManagementFacade.updateBizForm(BizFormModel)
     */
    Boolean updateBizForm(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel);
    /**
     * Deprecated.
     * 
     * @param bizFormDesignModel 表单对象
     * 
     * @return true/false
     * 
     * @see ModelManagementFacade.updateBizFormByDesignModel(BizFormDesignModel)
     */
    Boolean updateBizFormByDesignModel(com.authine.cloudpivot.engine.api.model.bizform.BizFormDesignModel bizFormDesignModel);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param formCode 表单编码
     * 
     * @return true/false
     * 
     * @see ModelManagementFacade.removeBizForm(String, String)
     */
    Boolean removeBizForm(String schemaCode, String formCode);
    /**
     * Deprecated.
     * 
     * @param bizFormModel 表单对象
     * 
     * @return true/false
     * 
     * @see ModelManagementFacade.publishBizForm(BizFormModel, List, List)
     */
    Boolean publishBizForm(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> properties, java.util.List<String> deleteProperties);
    /**
     * Deprecated.
     * 
     * @param queryHeadModel 列表模型
     * 
     * @return 列表模型
     * 
     * @see ModelManagementFacade.addBizQuery(BizQueryHeaderModel)
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel addBizQuery(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel queryHeadModel);
    /**
     * Deprecated.
     * 
     * @param queryHeadModel 列表模型
     * 
     * @return 列表模型
     * 
     * @see ModelManagementFacade.updateBizQuery(BizQueryModel)
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel updateBizQuery(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel queryHeadModel);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * 
     * @return 列表模型
     * 
     * @see ModelManagementFacade.getBizQueryHeader(String, String)
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel getBizQueryHeader(String schemaCode, String code);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * 
     * @return true/false
     * 
     * @see ModelManagementFacade.removeBizQuery(String, String)
     */
    Boolean removeBizQuery(String schemaCode, String code);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 列表模型
     * 
     * @see ModelManagementFacade.getBizQueryHeaders(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel> getBizQueryHeaders(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * 
     * @return 查询列表
     * 
     * @see ModelManagementFacade.getBizQuery(String, String, ClientType, String)
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel getBizQuery(String schemaCode, String code, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * @param clientType 客户端类型
     * @param formCode 表单编码
     * 
     * @return 查询列表
     * 
     * @see ModelManagementFacade.getBizQuery(String, String, ClientType, String)
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel getBizQuery(String schemaCode, String code, com.authine.cloudpivot.engine.enums.type.ClientType clientType, String formCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param code 查询列表编码
     * @param sortKey 排序值
     * 
     * @return 成功标识
     * 
     * @see ModelManagementFacade.updateBizQuerySortKey(String, String, Integer)
     */
    Boolean updateBizQuerySortKey(String schemaCode, String code, Integer sortKey);
    /**
     * Deprecated.
     * 
     * @param queryModel 列表查询对象
     * 
     * @return true/false
     * 
     * @see ModelManagementFacade.updateBizQuery(BizQueryModel)
     */
    Boolean updateBizQuery(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel queryModel);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return WorkflowTemplateHeaderModel 返回流程
     * 
     * @see WorkflowManagementFacade.getWorkflowTemplateHeader(String)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel getWorkflowTemplateHeader(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param shortCode 短码
     * 
     * @return 流程
     * 
     * @see WorkflowManagementFacade.getWorkflowTemplateHeaderByShortCode(String)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel getWorkflowTemplateHeaderByShortCode(String shortCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编
     * @param published 流程是否发布
     * 
     * @return List 返回流程集合
     * 
     * @see WorkflowManagementFacade.getWorkflowTemplateHeadersBySchemaCode(String, Boolean)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getWorkflowTemplateHeadersBySchemaCode(String schemaCode, Boolean published);
    /**
     * Deprecated.
     * 
     * @param userId 用户id
     * @param schemaCode 数据模型编码
     * @param published 发布状态
     * 
     * @return 流程
     * 
     * @see WorkflowManagementFacade.getWorkflowTemplateHeadersBySchemaCode(String, String, Boolean)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getWorkflowTemplateHeadersBySchemaCode(String userId, String schemaCode, Boolean published);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return Boolean 返回删除成功的标志
     * 
     * @see WorkflowManagementFacade.removeWorkflowTemplate(String)
     */
    Boolean removeWorkflowTemplate(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param model 流程
     * 
     * @return WorkflowTemplateHeaderModel 返回流程
     * 
     * @see WorkflowManagementFacade.updateWorkflowTemplateHeader(WorkflowTemplateHeaderModel)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel updateWorkflowTemplateHeader(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel model);
    /**
     * Deprecated.
     * 
     * @param model 流程模板头
     * 
     * @return 流程模板头
     * 
     * @see WorkflowManagementFacade.addWorkflowTemplate(WorkflowTemplateHeaderModel)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel addWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel model);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程模板编码
     * 
     * @return 流程模板
     * 
     * @see WorkflowManagementFacade.getDraftWorkflowTemplate(String)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getDraftWorkflowTemplate(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程模板
     * 
     * @see WorkflowManagementFacade.getPublishedWorkflowTemplate(String)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getPublishedWorkflowTemplate(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * 
     * @return 流程模板
     * 
     * @see WorkflowManagementFacade.getPublishedWorkflowTemplate(String, Integer)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getPublishedWorkflowTemplate(String workflowCode, Integer workflowVersion);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程模板编码
     * 
     * @return 流程模板
     * 
     * @see WorkflowManagementFacade.getLastWorkflowTemplate(String)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getLastWorkflowTemplate(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * 
     * @return 流程的发起节点 ParticipantActivity
     * 
     * @see WorkflowManagementFacade.getOriginateActivity(String, Integer)
     */
    com.authine.cloudpivot.engine.workflow.model.activity.ParticipantActivity getOriginateActivity(String workflowCode, Integer workflowVersion);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return 历史发布的流程模板列表
     * 
     * @see WorkflowManagementFacade.getHistoryWorkflowTemplates(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel> getHistoryWorkflowTemplates(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return 历史发布的流程模板列表
     * 
     * @see WorkflowManagementFacade.getHistoryWorkflowTemplatesExcludeContent(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel> getHistoryWorkflowTemplatesExcludeContent(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param model 流程模板
     * 
     * @return /true/false
     * 
     * @see WorkflowManagementFacade.updateWorkflowTemplate(WorkflowTemplateModel)
     */
    Boolean updateWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel model);
    /**
     * Deprecated.
     * 
     * @param model 流程模板
     * 
     * @return 校验返回信息列表
     * 
     * @see WorkflowManagementFacade.validateWorkflowTemplate(WorkflowTemplateModel)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.ValidateMessage> validateWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel model);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param expression 表达式
     * 
     * @return true/false
     * 
     * @see WorkflowManagementFacade.validateWorkflowFunction(String, String)
     */
    Boolean validateWorkflowFunction(String schemaCode, String expression);
    /**
     * Deprecated.
     * 
     * @param model 流程模型
     * 
     * @return 发布失败的提示消息
     * 
     * @see WorkflowManagementFacade.publishWorkflowTemplate(WorkflowTemplateModel)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.ValidateMessage> publishWorkflowTemplate(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel model);
    /**
     * Deprecated.
     * 
     * @param model 流程模型
     * 
     * @return 发布失败的提示消息
     * 
     * @see WorkflowManagementFacade.publishWorkflowTemplateSupport(WorkflowTemplateRestSupportModel)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.ValidateMessage> publishWorkflowTemplateSupport(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateRestSupportModel model);
    /**
     * Deprecated.
     * 
     * @param model 流程权限
     * 
     * @return Boolean
     * 
     * @see WorkflowManagementFacade.addWorkflowPermission(WorkflowPermissionModel)
     */
    Boolean addWorkflowPermission(com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel model);
    /**
     * Deprecated.
     * 
     * @param id 流程发起权限id
     * 
     * @return Boolean
     * 
     * @see WorkflowManagementFacade.removeWorkflowPermission(String)
     */
    Boolean removeWorkflowPermission(String id);
    /**
     * Deprecated.
     * 
     * @param id 流程权限id
     * 
     * @see WorkflowManagementFacade.getWorkflowPermissionModel(String)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel getWorkflowPermissionModel(String id);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程发起权限
     * 
     * @see WorkflowManagementFacade.getWorkflowPermissions(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel> getWorkflowPermissions(String workflowCode);
    /**
     * Deprecated.
     * 
     * @param workflowName 流程名称
     * @param published 是否发布
     * @param language 语言 zh 中文 en 英文
     * 
     * @return 流程列表
     * 
     * @see WorkflowManagementFacade.getWorkflowHeaders(String, Boolean, String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getWorkflowHeaders(String workflowName, Boolean published, String language);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 业务方法列表
     * 
     * @see ModelManagementFacade.getBizMethods(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel> getBizMethods(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param bizMethodModel 业务方法对象
     * 
     * @return 业务方法
     * 
     * @see ModelManagementFacade.addBizMethod(BizMethodModel)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel addBizMethod(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel bizMethodModel);
    /**
     * Deprecated.
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法名称
     * 
     * @return 业务方法
     * 
     * @see ModelManagementFacade.getBizMethod(String, String)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel getBizMethod(String schemaCode, String methodCode);
    /**
     * Deprecated.
     * 
     * @param bizMethodModel 业务方法对象
     * 
     * @return 业务方法
     * 
     * @see ModelManagementFacade.updateBizMethod(BizMethodModel)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel updateBizMethod(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel bizMethodModel);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param methodCode 方法名称
     * 
     * @return true成功/false失败
     * 
     * @see ModelManagementFacade.removeBizMethod(String, String)
     */
    Boolean removeBizMethod(String schemaCode, String methodCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 业务模型编码
     * @param methodCode 方法名称
     * 
     * @return 业务模型方法映射
     * 
     * @see ModelManagementFacade.getBizMethodMappings(String, String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> getBizMethodMappings(String schemaCode, String methodCode);
    /**
     * Deprecated.
     * 
     * @param businessRuleId 业务规则ID
     * 
     * @return 业务模型方法映射
     * 
     * @see ModelManagementFacade.findByBusinessRuleId(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> findByBusinessRuleId(String businessRuleId);
    /**
     * Deprecated.
     * 
     * @param methodMappingId 映射方法id
     * 
     * @return 业务模型方法映射
     * 
     * @see ModelManagementFacade.getBizMethodMapping(String)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel getBizMethodMapping(String methodMappingId);
    /**
     * Deprecated.
     * 
     * @param bizMethodMappingModel 业务模型方法映射
     * 
     * @return 业务模型方法映射
     * 
     * @see ModelManagementFacade.addBizMethodMapping(BizMethodMappingModel)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel addBizMethodMapping(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel bizMethodMappingModel);
    /**
     * Deprecated.
     * 
     * @param bizMethodMappingModel 业务模型方法映射
     * 
     * @return 业务模型方法映射
     * 
     * @see ModelManagementFacade.updateBizMethodMapping(BizMethodMappingModel)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel updateBizMethodMapping(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel bizMethodMappingModel);
    /**
     * Deprecated.
     * 
     * @param id 映射方法id
     * 
     * @see ModelManagementFacade.removeBizMethodMapping(String)
     */
    void removeBizMethodMapping(String id);
    /**
     * Deprecated.
     * 
     * @param id 映射方法id
     * 
     * @see ModelManagementFacade.deleteByBusinessRuleId(String)
     */
    void deleteByBusinessRuleId(String id);
    /**
     * Deprecated.
     * 
     * @param schemaCode 关联表业务模型子表编码
     * @param relativeCode 被关联表业务模型子表编码
     * 
     * @see ModelManagementFacade.compareBizMethodMapping(String, String)
     */
    String compareBizMethodMapping(String schemaCode, String relativeCode);
    /**
     * Deprecated.
     * 
     * @param serviceCode 业务服务编码
     * @param serviceMethodCode 业务方法编码
     * 
     * @return 统计业务方法数量
     * 
     * @see ModelManagementFacade.countBizMethodMappingReference(String, String)
     */
    Integer countBizMethodMappingReference(String serviceCode, String serviceMethodCode);
    /**
     * Deprecated.
     * 
     * @param bizPermGroupModel 数据权限组
     * 
     * @return 数据权限组
     * 
     * @see PermissionManagementFacade.addBizPermGroup(BizPermGroupModel)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel addBizPermGroup(com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel bizPermGroupModel);
    /**
     * Deprecated.
     * 
     * @param groupId 权限组id
     * 
     * @return 删除标识
     * 
     * @see PermissionManagementFacade.removeBizPermGroupByGroupId(String)
     */
    Boolean removeBizPermGroupByGroupId(String groupId);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * 
     * @see PermissionManagementFacade.removeBizPermPropertyBySchemaCodeAndCode(String, String)
     */
    Boolean removeBizPermPropertyBySchemaCodeAndCode(String schemaCode, String propertyCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 权限组列表
     * 
     * @see PermissionManagementFacade.getBizPermGroupsBySchemaCode(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsBySchemaCode(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param appPermGroupId 应用权限组id
     * 
     * @see PermissionManagementFacade.getBizPermGroupsByAppPermGroupId(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsByAppPermGroupId(String appPermGroupId);
    /**
     * Deprecated.
     * 
     * @param groupId 权限组id
     * 
     * @return 数据项权限模型
     * 
     * @see PermissionManagementFacade.getBizPermPropertiesByGroupId(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermPropertyModel> getBizPermPropertiesByGroupId(String groupId);
    /**
     * Deprecated.
     * 
     * @param userId 用户id
     * @param schemaCode 数据模型编码
     * 
     * @return 数据项权限组
     * 
     * @see PermissionManagementFacade.getBizPermGroupsByUserIdAndSchemaCode(String, String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsByUserIdAndSchemaCode(String userId, String schemaCode);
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
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * 
     * @return List 流程关联列表
     * 
     * @see WorkflowManagementFacade.getWorkflowRelativeObjects(String, Integer)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowRelativeObjectModel> getWorkflowRelativeObjects(String workflowCode, Integer workflowVersion);
    /**
     * Deprecated.
     * 
     * @param relativeType 关联编码类型
     * @param relativeCode 关联的编码
     * 
     * @return List
     * 
     * @see WorkflowManagementFacade.getWorkflowRelativeObjects(RelativeType, String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowRelativeObjectModel> getWorkflowRelativeObjects(com.authine.cloudpivot.engine.enums.type.RelativeType relativeType, String relativeCode);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * @param workflowVersion 流程版本号
     * 
     * @return Boolean
     * 
     * @see WorkflowManagementFacade.removeWorkflowRelativeObject(String, Integer)
     */
    Boolean removeWorkflowRelativeObject(String workflowCode, Integer workflowVersion);
    /**
     * Deprecated.
     * 
     * @param workflowBizFormModel 流程-表单
     * 
     * @return Boolean
     * 
     * @see WorkflowManagementFacade.addWorkflowRelativeObject(WorkflowRelativeObjectModel)
     */
    Boolean addWorkflowRelativeObject(com.authine.cloudpivot.engine.api.model.workflow.WorkflowRelativeObjectModel workflowBizFormModel);
    /**
     * Deprecated.
     * 
     * @param bizRuleModel 数据规则
     * 
     * @return 数据规则
     * 
     * @see ModelManagementFacade.addBizRule(BizRuleModel)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel addBizRule(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRuleModel);
    /**
     * Deprecated.
     * 
     * @param id 数据规则id
     * 
     * @return 数据规则
     * 
     * @see ModelManagementFacade.getBizRule(String)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel getBizRule(String id);
    /**
     * Deprecated.
     * 
     * @param sourceSchemaCode 模型编码
     * 
     * @return 数据规则列表
     * 
     * @see ModelManagementFacade.getBizRules(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel> getBizRules(String sourceSchemaCode);
    /**
     * Deprecated.
     * 
     * @param bizRuleModel 数据规则
     * 
     * @return 数据规则
     * 
     * @see ModelManagementFacade.updateBizRule(BizRuleModel, String)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel updateBizRule(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRuleModel, String userId);
    /**
     * Deprecated.
     * 
     * @param id 数据规则id
     * @param enable 是否启用
     * 
     * @return 数据规则
     * 
     * @see ModelManagementFacade.updateBizRuleEnable(String, Boolean)
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel updateBizRuleEnable(String id, Boolean enable);
    /**
     * Deprecated.
     * 
     * @param id 数据规则id
     * 
     * @see ModelManagementFacade.deleteRule(String)
     */
    void deleteRule(String id);
    /**
     * Deprecated.
     * 
     * @param messageRemind 表单消息提醒
     * 
     * @return 表单消息提醒对象
     * 
     * @see ModelManagementFacade.addBizRemind(BizRemindModel)
     */
    com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel addBizRemind(com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel messageRemind);
    /**
     * Deprecated.
     * 
     * 
     * @return 是否成功
     * 
     * @see ModelManagementFacade.updateBizRemind(BizRemindModel)
     */
    com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel updateBizRemind(com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel messageRemind);
    /**
     * Deprecated.
     * 
     * @param schemaCode 表单编码
     * 
     * @return 数据列表
     * 
     * @see ModelManagementFacade.getBizReminds(String, String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel> getBizReminds(String schemaCode, String sheetCode);
    /**
     * Deprecated.
     * 
     * @param remindId 提醒项ID
     * 
     * @see ModelManagementFacade.getBizRemind(String)
     */
    com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel getBizRemind(String remindId);
    /**
     * Deprecated.
     * 
     * @param remindId 提醒id
     * 
     * @see ModelManagementFacade.deleteBizRemind(String)
     */
    void deleteBizRemind(String remindId);
    /**
     * Deprecated.
     * 
     * @param remindId 提醒id
     * @param isEnable 是否启用
     * 
     * @see ModelManagementFacade.updateBizRemindEnabled(String, Boolean)
     */
    void updateBizRemindEnabled(String remindId, Boolean isEnable);
    /**
     * Deprecated.
     * 
     * @param sheetCode 表单编码
     * @param sortKey 排序值
     * @param schemaCode 数据模型编码
     * 
     * @see ModelManagementFacade.updateBizFormSortKey(String, int, String)
     */
    Boolean updateBizFormSortKey(String sheetCode, int sortKey, String schemaCode);
    /**
     * Deprecated.
     * 
     * @param bizRuleModel 数据规则
     * 
     * @see ModelManagementFacade.checkRuleIsLoop(BizRuleModel)
     */
    Boolean checkRuleIsLoop(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRuleModel);
    /**
     * 新增报表
     * 
     * @param reportPageModel 报表页面对象
     * 
     * @return 报表页面对象
     */
    com.authine.cloudpivot.engine.api.model.report.ReportPageModel addReportPage(com.authine.cloudpivot.engine.api.model.report.ReportPageModel reportPageModel);
    /**
     * Deprecated.
     * 
     * @param reportPageModel 报表页面对象
     * 
     * @return 报表页面对象
     * 
     * @see ReportPageFacade.update(ReportPageModel)
     */
    com.authine.cloudpivot.engine.api.model.report.ReportPageModel updateReportPage(com.authine.cloudpivot.engine.api.model.report.ReportPageModel reportPageModel);
    /**
     * 删除报表
     * 
     * @param code 报表编码
     * 
     * @return true成功/false失败
     */
    Boolean removeReportPage(String code);
    /**
     * 获取报表信息
     * 
     * @param code 报表编码
     * 
     * @return 报表对象
     */
    com.authine.cloudpivot.engine.api.model.report.ReportPageModel getReportPageByCode(String code);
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
     * Deprecated.
     * 
     * @param published 发布状态
     * 
     * @return 流程模板列表
     * 
     * @see WorkflowManagementFacade.getListTemplates(Boolean)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getListTemplates(Boolean published);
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
     * Deprecated.
     * 
     * @param workflowCode 流程模板
     * @param workflowVersion 流程版本
     * 
     * @return 流程模板
     * 
     * @see WorkflowManagementFacade.getSimplePublishedWorkflowTemplate(String, Integer)
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel getSimplePublishedWorkflowTemplate(String workflowCode, Integer workflowVersion);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程模板
     * @param workflowVersion 流程版本
     * 
     * @return 流程模板
     * 
     * @see WorkflowManagementFacade.getOriginateWorkflowTemplate(String, Integer, Boolean)
     */
    com.authine.cloudpivot.engine.api.model.workflow.SingleActivityWorkflowTemplateModel getOriginateWorkflowTemplate(String workflowCode, Integer workflowVersion, Boolean isSimulate);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程模板编码
     * @param workflowVersion 流程版本
     * @param activityCode 节点编码
     * 
     * @return 流程模板
     * 
     * @see WorkflowManagementFacade.getSingleActivityWorkflowTemplate(String, Integer, String)
     */
    com.authine.cloudpivot.engine.api.model.workflow.SingleActivityWorkflowTemplateModel getSingleActivityWorkflowTemplate(String workflowCode, Integer workflowVersion, String activityCode);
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
     * @param schemaCode 模型编码
     * @param multiWorkSheetCode 关联表单多选编码字段
     * @param multiWorkSheetValue 关联表单多选字段值
     * 
     * @return map对象
     * 
     * @see ModelManagementFacade.getMultWorkSheetChildData(String, String, String)
     */
    java.util.Map<String,Object> getMultWorkSheetChildData(String schemaCode, String multiWorkSheetCode, String multiWorkSheetValue);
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
     * Deprecated.
     * 
     * @param groupCode 应用目录编码
     * 
     * @return 应用对象
     * 
     * @see ApplicationFacade.getAppGroupByGroupCode(String)
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel getAppGroupByCode(String groupCode);
    /**
     * Deprecated.
     * 
     * @param groupName 应用目录名称
     * 
     * @return 应用对象
     * 
     * @see ApplicationFacade.getAppGroupByGroupName(String)
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel getAppGroupByName(String groupName);
    /**
     * 创建应用目录
     * 
     * @param appGroup 待创建的应用目录对象
     * 
     * @return 创建成功后返回应用目录
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel addAppGroup(com.authine.cloudpivot.engine.api.model.application.AppGroupModel appGroup);
    /**
     * 更新应用目录
     * 
     * @param appGroup 待更新的应用目录对象
     * 
     * @return 更新后的应用目录对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel updateAppGroup(com.authine.cloudpivot.engine.api.model.application.AppGroupModel appGroup);
    /**
     * Deprecated.
     * 
     * @param id 应用分组id
     * 
     * @see ApplicationFacade.deleteAppGroup(String)
     */
    void removeAppGroup(String id);
    /**
     * Deprecated.
     * 
     * @param groupId 应用分组id
     * 
     * @see ApplicationFacade.getAppPackageListByGroupId(String)
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackagesByGroupId(String groupId);
    /**
     * Deprecated.
     * 
     * @param id 应用分组id
     * 
     * @return 应用分组对象
     * 
     * @see ApplicationFacade.getAppGroup(String)
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel getAppGroup(String id);
    /**
     * 获取所有应用目录
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppGroupModel> getAppGroups();
    /**
     * Deprecated.
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * 
     * @see ModelManagementFacade.updateBizPropertyModifyTime(String, String)
     */
    Boolean updateBizPropertyModifyTime(String schemaCode, String propertyCode);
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
     * 创建应用
     * 
     * @param appPackageModel 应用模型
     * 
     * @return 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel createAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackageModel);
    /**
     * 根据应用编码删除应用
     * 
     * @param appCode 应用编码
     */
    void deleteAppPackage(String appCode);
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
     * 根据模型编码获取应用
     * 
     * @param functionCode 业务模型编码
     * 
     * @return 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByFunctionCode(String functionCode);
    /**
     * 获取回收站的应用下的全部模型数据
     * 
     * @param appCode 应用编码
     * 
     * @return 业务模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListInRecycle(String appCode);
    /**
     * 从回收站还原
     * 
     * @param ids 资源id列表
     */
    void restoreFromRecycle(java.util.List<String> ids);
    /**
     * 还原回收站所有资源
     */
    void restoreAllFromRecycle();
    /**
     * 物理删除资源
     * 
     * @param resourceList 资源列表
     */
    void physicallyDelete(java.util.List<com.authine.cloudpivot.app.integration.api.model.AppDeleteParamModel> resourceList);
    /**
     * 物理删除所有逻辑删除为true的资源
     */
    void physicallyDeleteAll();
    /**
     * 创建自定义页面
     * 
     * @param appFunctionModel 业务模型
     * @param customPageModel 自定义页面
     * 
     * @return 业务模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel createCustomPage(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel, com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel customPageModel);
    /**
     * 更新自定义页面
     * 
     * @param appFunctionModel 业务模型
     * @param customPageModel 自定义页面
     * 
     * @return 业务模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel modifyCustomPage(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel, com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel customPageModel);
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
     * 流程包校验
     * 
     * @param workflowPackageCheckParamModel 流程包校验参数
     * 
     * @return 校验结果
     */
    com.authine.cloudpivot.engine.api.model.msg.WorkflowPackageOperationModel checkWorkflowPackage(com.authine.cloudpivot.engine.api.model.application.param.WorkflowPackageCheckParamModel workflowPackageCheckParamModel);
    /**
     * 导入模型
     * 
     * @param workflowPackageImportModel 流程包导入参数
     * 
     * @return 导入结果
     */
    com.authine.cloudpivot.engine.api.model.msg.WorkflowPackageOperationModel importBizWorkflowPackage(com.authine.cloudpivot.engine.api.model.application.param.WorkflowPackageImportModel workflowPackageImportModel);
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
     * 获取视图列表当前用户有权限的自定义按钮
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * @param triggerType 调用方类型
     * @param triggerCode 调用方编码
     * @param systemButtonCodes 已有权限的系统按钮编码
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> getCustomButtonsWithRight(String userId, String schemaCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonTriggerType triggerType, String triggerCode, java.util.List<String> systemButtonCodes);
}
