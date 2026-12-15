// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.app.api.facade;

/**
 * 应用管理服务接口
 * 
 * @author luoee
 */
public interface ApplicationFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据应用编码删除应用下的模块/分组/自定义
     * 
     * @param appCode 应用编码
     */
    void deleteAppFunctionByAppCode(String appCode);
    /**
     * 保存目录
     * 
     * @param appFunctionModel 目录模型
     * 
     * @return 目录
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel saveAppFunction(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel);
    /**
     * 保存或更新目录
     * 
     * @param appFunctionModel 目录对象
     * 
     * @return AppFunctionModel 目录
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel saveOrUpdateAppFunction(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel);
    /**
     * 获取所有分组和数据模型
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctions();
    /**
     * 根据目录id或模型id获取目录获取模型对象
     * 
     * @param id 目录id
     * 
     * @return AppFunctionModel
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel getAppFunction(String id);
    /**
     * 创建目录节点无默认项创建
     * 
     * @param appFunctionModel 目录模型
     * 
     * @return AppFunctionModel
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel saveByNoDefaultCreate(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel);
    /**
     * 根据应用编码和名称搜索业务模型
     * 
     * @param appCode 应用编码
     * @param name 名称
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> searchAppFunctionsByAppCodeAndName(String appCode, String name);
    /**
     * 根据名称查询目录节点
     * 
     * @param name 名称
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> searchAppFunctionsByName(String name);
    /**
     * 根据编码查询AppFunction
     * 
     * @param appFunctionCode 编码
     * 
     * @return AppFunctionModel
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel getAppFunctionByCode(String appFunctionCode);
    /**
     * 忽略删除标记根据业务模型编码获取业务模型
     * 
     * @param functionCode 业务模型编码
     * 
     * @return AppFunctionModel
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel getAppFunctionByCodeIgnoreDelete(String functionCode);
    /**
     * 根据应用编码获取AppFunction
     * 
     * @param appCode 应用编码
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByAppCode(String appCode);
    /**
     * 根据应用编码和删除标识获取AppFunction
     * 
     * @param appCode 应用编码
     * @param deleted 删除标识
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByAppCodeAndDeleted(String appCode, boolean deleted);
    /**
     * 根据删除状态获取AppFunction
     * 
     * @param status 删除状态
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByDeletedStatus(boolean status);
    /**
     * 根据应用编码和类型获取AppFunction
     * 
     * @param appCode 应用编码
     * @param type 类型
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByAppCodeAndType(String appCode, com.authine.cloudpivot.engine.enums.type.NodeType type);
    /**
     * 根据父节点id获取AppFunction
     * 
     * @param parentId 父节点id
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByParentId(String parentId);
    /**
     * 忽略删除属性根据父节点id获取目录节点子节点
     * 
     * @param parentId 父节点id
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByParentIdIgnoreDeleted(String parentId);
    /**
     * 根据父节点id获取目录下所有子节点
     * 
     * @param parentId 父节点id
     * 
     * @return 目录列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAllChildFunctionListByParentId(String parentId);
    /**
     * 根据父节点id、删除状态获取目录节点子节点
     * 
     * @param parentId 父节点id
     * @param status 删除状态
     * 
     * @return List 目录列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionListByParentIdAndStatus(String parentId, boolean status);
    /**
     * Deprecated. 处理循环依赖问题
     * 
     * @param appFunctionCode 目录code
     * @param sortKey 排序值
     * @param parentId 父节点id
     * 
     * @return Boolean 成功标识
     */
    Boolean updateAppFunctionSortKeyAndParentId(String appFunctionCode, int sortKey, String parentId);
    /**
     * 更新AppFunction
     * 
     * @param appFunctionModel 目录模型
     * 
     * @return AppFunctionModel
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel updateAppFunction(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel);
    /**
     * 删除AppFunction
     * 
     * @param appFunctionId 目录id
     */
    void deleteAppFunction(String appFunctionId);
    /**
     * 根据类型获取AppFunction
     * 
     * @param type 节点类型
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> findAllAppFunctionByType(com.authine.cloudpivot.engine.enums.type.NodeType type);
    /**
     * 根据应用模型id查询应用模型
     * 
     * @param appPackageId 应用模型id
     * 
     * @return AppPackageModel 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackage(String appPackageId);
    /**
     * 排序查询未删除状态的应用列表
     * 
     * @param sort 排序
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListBySort(org.springframework.data.domain.Sort sort);
    /**
     * 根据排序查询应用模型列表
     * 
     * @param sort 排序
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAllAppPackageListBySort(org.springframework.data.domain.Sort sort);
    /**
     * 根据排序和删除标识查询应用模型列表
     * 
     * @param sort 排序
     * @param deleted 删除标识
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListBySortAndDeleted(org.springframework.data.domain.Sort sort, boolean deleted);
    /**
     * 通过微应用id查询应用
     * 
     * @param agentId 应用id
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListByAgentId(String agentId);
    /**
     * 根据应用编码获取应用模型
     * 
     * @param appPackageCode 编码
     * 
     * @return AppPackageModel 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByCode(String appPackageCode);
    /**
     * 根据应用编码获取应用模型 忽略删除标识
     * 
     * @param appPackageCode 编码
     * 
     * @return AppPackageModel 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByCodeIgnoreDelete(String appPackageCode);
    /**
     * 根据应用编码查询应用列表
     * 
     * @param packageCodes 编码列表
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListByPackageCodes(java.util.List<String> packageCodes);
    /**
     * 更新应用模型
     * 
     * @param appPackageModel 应用模型
     * 
     * @return AppPackageModel 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel updateAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackageModel);
    /**
     * 更新应用模型排序
     * 
     * @param appPackageModels 应用模型列表
     * @param currentAppPackage 当前应用模型
     * @param sortKey 排序值
     */
    void updateAppPackageSortKey(java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> appPackageModels, com.authine.cloudpivot.engine.api.model.application.AppPackageModel currentAppPackage, Integer sortKey);
    /**
     * 检查应用是否可以删除
     * 
     * @param appPackageCode 应用编码
     * 
     * @return Boolean 是否可删除标识
     */
    Boolean checkAppPackageRemovable(String appPackageCode);
    /**
     * 删除应用模型
     * 
     * @param appPackageModel 应用模型
     */
    void deleteAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackageModel);
    /**
     * 获取应用模型最大的排序值
     * 
     * @return Integer
     */
    Integer getMaxAppPackageSortKey();
    /**
     * 保存应用模型
     * 
     * @param appPackageModel 应用模型
     * 
     * @return AppPackageModel 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel saveAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackageModel);
    /**
     * Deprecated. 迁移至app-integration
     * 
     * @param appPackageModel 应用模型
     * 
     * @return AppPackageModel 应用模型
     * 
     * @see saveAppPackage(AppPackageModel)
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel addAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackageModel);
    /**
     * 根据命名空间查询应用模型
     * 
     * @param nameSpace 命名空间
     * 
     * @return AppPackageModel 应用模型
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByNameSpace(String nameSpace);
    /**
     * 根据删除标识查询应用列表
     * 
     * @param status 删除标识
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListByDeleteStatus(boolean status);
    /**
     * 根据启用状态查询应用列表
     * 
     * @param enabled 启用状态
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListByEnabled(boolean enabled);
    /**
     * 根据应用分组id查询应用列表
     * 
     * @param groupId 分组id
     * 
     * @return List 应用模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackageListByGroupId(String groupId);
    /**
     * 根据应用分组id查询应用分组信息
     * 
     * @param appGroupId 分组id
     * 
     * @return AppGroupModel 应用分组
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel getAppGroup(String appGroupId);
    /**
     * 排序获取应用分组
     * 
     * @param sort 排序
     * 
     * @return List 应用分组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppGroupModel> getAppGroupListBySort(org.springframework.data.domain.Sort sort);
    /**
     * 根据应用分组编码获取应用分组
     * 
     * @param appGroupCode 分组编码
     * 
     * @return AppGroupModel 应用分组
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel getAppGroupByGroupCode(String appGroupCode);
    /**
     * 根据分组名称获取应用分组
     * 
     * @param appGroupName 分组名称
     * 
     * @return AppGroupModel 应用分组
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel getAppGroupByGroupName(String appGroupName);
    /**
     * 获取应用分组最大排序值
     * 
     * @return Integer
     */
    Integer getMaxAppGroupSortKey();
    /**
     * 保存应用分组
     * 
     * @param appGroupModel 应用分组模型
     * 
     * @return AppGroupModel 应用分组
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel saveAppGroup(com.authine.cloudpivot.engine.api.model.application.AppGroupModel appGroupModel);
    /**
     * 更新应用分组
     * 
     * @param appGroupModel 应用分组模型
     * 
     * @return AppGroupModel 应用分组
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel updateAppGroup(com.authine.cloudpivot.engine.api.model.application.AppGroupModel appGroupModel);
    /**
     * 删除应用分组
     * 
     * @param appGroupId 分组id
     */
    void deleteAppGroup(String appGroupId);
    /**
     * 删除应用分组，并将分组下的应用迁移到新分组下
     * 
     * @param appGroupCode 应用分组编码
     * @param newAppGroupCode 新应用分组编码
     */
    void deleteAppGroup(String appGroupCode, String newAppGroupCode);
    /**
     * 根据编码查询自定义页面列表
     * 
     * @param code 编码
     * 
     * @return List 自定义页面列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel> getCustomPageListByCode(String code);
    /**
     * 保存自定义页面
     * 
     * @param customPageModel 自定义页面模型
     * 
     * @return CustomPageModel 自定义页面模型
     */
    com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel saveCustomPage(com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel customPageModel);
    /**
     * 更新自定义页面
     * 
     * @param customPageModel 自定义页面模型
     * 
     * @return CustomPageModel 自定义页面模型
     */
    com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel updateCustomPage(com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel customPageModel);
    /**
     * 根据打开方式查询自定义页面列表
     * 
     * @param openModeType 打开方式
     * 
     * @return List 自定义页面列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel> getCustomPageListByOpenMode(com.authine.cloudpivot.engine.enums.type.OpenModeType openModeType);
    /**
     * 删除自定义页面
     * 
     * @param customPageModel 自定义页面模型
     */
    void deleteCustomPage(com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel customPageModel);
    /**
     * 获取应用总数
     * 
     * @return long
     */
    long getAppPackageNumber();
    /**
     * 查询所有存在模型的应用
     * 
     * @param type 模型表type类型
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppFunctionListExistFunction(com.authine.cloudpivot.engine.enums.type.NodeType type);
    /**
     * 根据应用分组编码查询应用编码列表
     * 
     * @param appGroupCode 应用分组编码
     * 
     * @return 应用编码列表
     */
    java.util.List<String> getAppCodesByAppGroupCode(String appGroupCode);
    /**
     * 根据名称查询模型（模糊查询）
     * 
     * @param name 模型名称
     * @param limit 数量限定
     * 
     * @return 业务模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionsLikeName(String name, int limit);
    /**
     * 创建目录
     * 
     * @param appFunctionModel 目录模型
     * 
     * @return 目录
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel createFolder(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel);
    /**
     * 更新目录
     * 
     * @param appFunctionModel 目录模型
     * 
     * @return 目录
     */
    com.authine.cloudpivot.engine.api.model.application.AppFunctionModel updateFolder(com.authine.cloudpivot.engine.api.model.application.AppFunctionModel appFunctionModel);
    /**
     * 删除目录
     * 
     * @param folderId 目录id
     * 
     * @return 删除标识
     */
    boolean deleteFolder(String folderId);
    /**
     * 创建应用分组
     * 
     * @param appGroupModel 应用分组模型
     * 
     * @return 应用分组
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel createAppGroup(com.authine.cloudpivot.engine.api.model.application.AppGroupModel appGroupModel);
    /**
     * 获取所有处于未删除状态的应用
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getUndeletedAppPackages();
    /**
     * 获取所有应用分组
     * 
     * @return 应用分组列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppGroupModel> getAppGroups();
    /**
     * 获取所有应用列表 不区分是否处于回收站
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackages();
    /**
     * 批量更新应用组
     * 
     */
    java.util.Map<String,String> batchUpdate(java.util.List<com.authine.cloudpivot.engine.api.model.application.AppGroupModel> appGroups);
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppGroupModel> listAppGroupListByIdList(java.util.List<String> idList);
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> listAppFunctionByPackCodeListAndType(java.util.List<String> appCodeList, com.authine.cloudpivot.engine.enums.type.NodeType type, boolean deleted);
}
