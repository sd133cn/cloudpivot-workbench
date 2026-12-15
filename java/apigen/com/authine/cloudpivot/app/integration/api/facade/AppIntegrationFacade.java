// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.app.integration.api.facade;

/**
 * 应用集成服务接口
 * 
 * @author luoee
 */
public interface AppIntegrationFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据应用id获取应用
     * 
     * @param id 应用id
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackage(String id);
    /**
     * 根据应用编码获取处于未删除状态的应用
     * 
     * @param appCode 应用编码
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getUndeletedAppPackageByAppCode(String appCode);
    /**
     * 根据应用编码获取应用
     * 
     * @param appCode 应用编码
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByAppCode(String appCode);
    /**
     * 根据应用编码列表获取应用列表
     * 
     * @param appCodes 应用编码
     * 
     * @return 应用对象
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackagesByCodes(java.util.List<String> appCodes);
    /**
     * 根据删除标识获取应用列表
     * 
     * 
     * @return 应用列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppPackageModel> getAppPackagesByHasDelete(boolean hasDelete);
    /**
     * 通过微应用标示查询数据
     * 
     * @param agentId 钉钉微应用标识
     * 
     * @return 应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel getAppPackageByAgentId(String agentId);
    /**
     * 更新应用
     * 
     * @param appPackageModel 待更新的应用对象
     * 
     * @return 更新后的应用对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppPackageModel updateAppPackage(com.authine.cloudpivot.engine.api.model.application.AppPackageModel appPackageModel);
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
     * @param needFilterDeleted 是否需要过滤删除数据
     * 
     * @return 业务模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAllAppFunctionsByRelativedCodeNeedFilterDeleted(String schemaCode, boolean needFilterDeleted);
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
     * 根据应用编码获取所有模型节点，根据应用编码分组
     * 
     * @param appCodes 应用编码
     * 
     * @return 应用下所有模型节点
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel>> getAppFunctionsByPackCodes(java.util.List<String> appCodes);
    /**
     * 根据应用编码查询业务模型树
     * 
     * @param appCode 应用编码
     * 
     * @return 业务模型树
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionTreeByAppCode(String appCode);
    /**
     * 根据应用编码获取所有模型节点流程委托用
     * 
     * @param appCode 应用编码
     * 
     * @return 应用下所有模型节点
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> getAppFunctionTreeByAppCodeForTrust(String appCode);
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
     * 获取自定义页面信息
     * 
     * @param code 自定义页面编码
     * 
     * @return 自定义页面对象
     */
    com.authine.cloudpivot.engine.api.model.custompage.CustomPageModel getCustomPageByCode(String code);
    /**
     * 删除自定义页面
     * 
     * @param code 自定义页面编码
     * 
     * @return true成功/false失败
     */
    Boolean removeCustomPage(String code);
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
     * 获取所有已发布的数据模型
     * 
     * @return 数据模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel> getAllPublishBizSchema();
    /**
     * 新增报表
     * 
     * @param reportPageModel 报表页面对象
     * 
     * @return 报表页面对象
     */
    com.authine.cloudpivot.engine.api.model.report.ReportPageModel addReportPage(com.authine.cloudpivot.engine.api.model.report.ReportPageModel reportPageModel);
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
     * 创建应用目录
     * 
     * @param appGroupModel 待创建的应用目录对象
     * 
     * @return 创建成功后返回应用目录
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel addAppGroup(com.authine.cloudpivot.engine.api.model.application.AppGroupModel appGroupModel);
    /**
     * 更新应用目录
     * 
     * @param appGroupModel 待更新的应用目录对象
     * 
     * @return 更新后的应用目录对象
     */
    com.authine.cloudpivot.engine.api.model.application.AppGroupModel updateAppGroup(com.authine.cloudpivot.engine.api.model.application.AppGroupModel appGroupModel);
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
     * 业务模型发布校验
     * 
     * @param schemaCodes 模型编码
     * 
     * @return 校验结果
     */
    com.authine.cloudpivot.engine.api.model.msg.PublishMsgModel checkBizModelPublish(java.util.List<String> schemaCodes);
    /**
     * 应用发布校验
     * 
     * @param appCode 应用编码
     * 
     * @return 校验结果
     */
    com.authine.cloudpivot.engine.api.model.msg.PublishMsgModel checkAppPublish(String appCode);
    /**
     * 发布业务模型
     * 
     * @param userId 用户id
     * @param schemaCodes 模型编码
     */
    void publishBizModel(String userId, java.util.List<String> schemaCodes);
    /**
     * 发布应用
     * 
     * @param userId 用户id
     * @param appCode 应用编码
     */
    void publishApp(String userId, String appCode);
}
