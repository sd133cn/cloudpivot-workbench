// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 应用管理服务接口类 应用 |- 业务模型 |- 流程
 * 
 * @author longhai
 */
public interface ModelManagementFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 新建模型数据项,如果存在子表数据项，需要先创建
     * 
     * @param property 数据项
     * @param subSchema 子表数据项
     * 
     * @return true成功/false失败
     */
    Boolean addBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel subSchema);
    /**
     * @param property 数据项信息
     * @param subSchema 模型信息
     * @param isImport 来源是否导入
     * 
     * @return true：新增成功；false：新增失败
     */
    Boolean addBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel subSchema, Boolean isImport);
    /**
     * 新建模型数据项,如果存在子表数据项，需要先创建, 该接口是针对addBizProperty多个参数对象的复杂接口组合开放的rest api接口新增兼容的 addBizProperty(BizPropertyModel, BizSchemaModel) addBizProperty(BizPropertyModel, BizSchemaModel, Boolean)
     * 
     * @param propertySchemaModel 模型数据项信息
     * 
     * @return true：新增成功；false：新增失败
     */
    Boolean addBizPropertySupport(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertySchemaSuportModel propertySchemaModel, Boolean isImport);
    /**
     * 更新数据项排序
     * 
     * @param schemaCode 模型编码
     * @param ids 数据项id集合
     * 
     * @return true：更新成功；false：更新失败
     */
    Boolean sortPropertys(String schemaCode, java.util.Map<String,Integer> ids);
    /**
     * 校验数据项是否存在
     * 
     * @param code 数据项编码
     * 
     * @return true or false
     */
    Boolean checkBizPropertyExit(String code);
    /**
     * 根据数据项编码获取数据项
     * 
     * @param code 数据项编码
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getBizPropertyListByCode(String code);
    /**
     * 新建模型数据项
     * 
     * @param property 数据项
     * 
     * @return true成功/false失败
     */
    Boolean addBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property);
    /**
     * 修改模型数据项,如果原来是子表类型的数据项，修改时不能修改类型
     * 
     * @param property 数据项
     * @param subSchema 子表数据项
     * 
     * @return true成功/false失败
     */
    Boolean updateBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel subSchema);
    /**
     * 修改模型数据项,如果原来是子表类型的数据项，修改时不能修改类型 该接口是为了支持rest而对接口updateBizProperty(BizPropertyModel, BizSchemaModel)的兼容
     * 
     * @param propertySchemaModel 子表数据项
     * 
     * @return true成功/false失败
     */
    Boolean updateBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertySchemaSuportModel propertySchemaModel);
    /**
     * 更新数据项
     * 
     * @param property 数据项
     * 
     * @return true成功/false失败
     */
    Boolean updateBizProperty(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property);
    /**
     * 根据模型编码和数据项编码，删除数据项，同时要对数据表进行更新
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * @param removeJson 是否需要移除表单json数据
     * 
     * @return true成功/false失败
     */
    Boolean removeBizPropertyByCode(String schemaCode, String propertyCode, boolean removeJson);
    Boolean removeBizPropertyByCode(String schemaCode, String propertyCode);
    /**
     * 查询数据项关联数据数量
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 数量
     */
    Integer countBizPropertyReference(String schemaCode);
    /**
     * 检查数据项编码是否存在
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * 
     * @return true存在/false不存在
     */
    Boolean existsBizPropertyCode(String schemaCode, String propertyCode);
    /**
     * 更新数据模型的标题
     * 
     * @param schemaCode 数据模型编码
     * @param summaryJson 标题内容
     * 
     * @return true成功/false失败
     */
    Boolean updateBizSchemaSummary(String schemaCode, String summaryJson);
    /**
     * 获取数据项详情
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * 
     * @return 数据项
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel getBizProperty(String schemaCode, String propertyCode);
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel getBizPropertyById(String id);
    /**
     * 获取数据项详情
     * 
     * @param schemaCode 数据模型编码
     * @param propertyCode 数据项编码
     * @param needSheet 是否需要子表信息
     * 
     * @return 数据项
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel getBizProperty(String schemaCode, String propertyCode, boolean needSheet);
    /**
     * 根据Code查找业务模型，返回数据模型中所有已发布的数据项
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 数据模型
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel getBizSchemaBySchemaCode(String schemaCode, Boolean isPublish);
    /**
     * 根据业务模型编码设置业务模型是否启用业务规则
     * 
     * @param schemaCode 模型编码
     * @param enable 是否启用业务规则
     */
    void setBusinessRuleEnable(String schemaCode, Boolean enable);
    /**
     * 根据Code查找业务模型，返回对象中包括所有数据项（已发布和未发布）
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 数据模型
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel getBizSchemaBySchemaCode(String schemaCode);
    /**
     * 获取所有已发布的业务模型
     * 
     * @return 模型信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel> getAllPublishBizSchema();
    /**
     * 检查schemaCode是否已经存在
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 存在返回true， 不存在返回false
     */
    Boolean existsBizSchemaCode(String schemaCode);
    /**
     * 根据模型ID发布模型及其数据项,并且保存摘要
     * 
     * @param schemaCode 数据模型编码
     * @param userId 用户id
     * 
     * @return 成功true/失败false
     */
    Boolean publishBizSchema(String schemaCode, String userId);
    /**
     * 根据数据模型code，查询表单列表
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 表单
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormHeaderModel> getBizForms(String schemaCode);
    /**
     * 根据表单短码，查询表单
     * 
     * @param shortCode 表单短码
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getBizFormByShortCode(String shortCode);
    /**
     * 根据表单id，查询表单
     * 
     * @param id 表单id
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getBizFormById(String id);
    /**
     * 根据数据模型code和表单code，查询表单详情
     * 
     * @param schemaCode 业务模型编码
     * @param formCode 表单编码
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getBizForm(String schemaCode, String formCode);
    /**
     * 只返回发布的数据
     * 
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getPublishBizForm(String schemaCode, String formCode);
    /**
     * 新增表单
     * 
     * @param bizFormModel 表单对象
     * 
     * @return 表单
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel addBizForm(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel);
    /**
     * 新增表单
     * 
     * @param bizFormDesignModel 表单对象
     * 
     * @return true/false
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel addBizFormByDesignModel(com.authine.cloudpivot.engine.api.model.bizform.BizFormDesignModel bizFormDesignModel);
    /**
     * 修改表单
     * 
     * @param bizFormModel 表单对象
     * 
     * @return true/false
     */
    Boolean updateBizForm(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel);
    /**
     * 修改表单
     * 
     * @param bizFormDesignModel 表单对象
     * 
     * @return true/false
     */
    Boolean updateBizFormByDesignModel(com.authine.cloudpivot.engine.api.model.bizform.BizFormDesignModel bizFormDesignModel);
    /**
     * 根据数据模型code和表单code，删除表单
     * 
     * @param schemaCode 业务模型编码
     * @param formCode 表单编码
     * 
     * @return true/false
     */
    Boolean removeBizForm(String schemaCode, String formCode);
    /**
     * 根据数据模型code和表单code，摘要 发布表单
     * 
     * @param bizFormModel 表单对象
     * 
     * @return true/false
     */
    Boolean publishBizForm(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> properties, java.util.List<String> deleteProperties);
    /**
     * 根据数据模型code和表单code，摘要 发布表单
     * 
     * @param bizFormModel 表单信息
     * @param properties 数据项
     * @param deleteProperties 删除的数据项
     * @param deletePrintTemp 删除的打印模板
     */
    Boolean publishBizForm(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> properties, java.util.List<String> deleteProperties, java.util.List<String> deletePrintTemp);
    /**
     * 新增列表
     * 
     * @param queryHeadModel 列表模型
     * 
     * @return 列表模型
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel addBizQuery(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel queryHeadModel);
    /**
     * 更新列表
     * 
     * @param queryHeadModel 列表模型
     * 
     * @return 列表模型
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel updateBizQuery(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel queryHeadModel);
    /**
     * 获取列表基本信息
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * 
     * @return 列表模型
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel getBizQueryHeader(String schemaCode, String code);
    /**
     * 获取列表基本信息
     * 
     * @param id 数据id
     * 
     * @return 列表模型
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel getBizQueryHeader(String id);
    /**
     * 删除列表
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * 
     * @return true/false
     */
    Boolean removeBizQuery(String schemaCode, String code);
    /**
     * 获取列表
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 列表模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel> getBizQueryHeaders(String schemaCode);
    /**
     * 获取列表配置信息
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * @param clientType 客户端类型
     * 
     * @return 查询列表
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel getBizQuery(String schemaCode, String code, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * 获取列表配置信息
     * 
     * @param schemaCode 业务模型编码
     * @param code 查询列表编码
     * @param clientType 客户端类型
     * @param formCode 表单编码
     * 
     * @return 查询列表
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel getBizQuery(String schemaCode, String code, com.authine.cloudpivot.engine.enums.type.ClientType clientType, String formCode);
    /**
     * 更新展示列表的顺序
     * 
     * @param schemaCode 模型编码
     * @param code 数据项编码
     * @param sortKey 排序值
     * 
     * @return true：更新成功；false：更新失败
     */
    Boolean updateBizQuerySortKey(String schemaCode, String code, Integer sortKey);
    /**
     * 数据存在则更新，不存在则新增
     * 
     * @param queryModel 列表查询对象
     * 
     * @return true：更新成功；false：更新失败
     */
    Boolean updateBizQuery(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel queryModel);
    /**
     * 查询业务方法列表
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 业务方法列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel> getBizMethods(String schemaCode);
    /**
     * 保存业务方法
     * 
     * @param bizMethodModel 业务方法对象
     * 
     * @return 业务方法
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel addBizMethod(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel bizMethodModel);
    /**
     * 通过业务模型编码，方法名称查询单个业务方法
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法名称
     * 
     * @return 业务方法
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel getBizMethod(String schemaCode, String methodCode);
    /**
     * 修改业务方法,只允许修改显示名称跟描述
     * 
     * @param bizMethodModel 业务方法对象
     * 
     * @return 业务方法
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel updateBizMethod(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel bizMethodModel);
    /**
     * 删除业务方法，默认方法不允许删除
     * 
     * @param schemaCode 业务模型编码
     * @param methodCode 方法名称
     * 
     * @return true成功/false失败
     */
    Boolean removeBizMethod(String schemaCode, String methodCode);
    /**
     * 查询绑定的集成服务方法列表
     * 
     * @param schemaCode 业务模型编码
     * @param methodCode 方法名称
     * 
     * @return 业务模型方法映射
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> getBizMethodMappings(String schemaCode, String methodCode);
    /**
     * 查询绑定的集成服务方法列表
     * 
     * @param businessRuleId 业务规则ID
     * 
     * @return 业务模型方法映射
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> findByBusinessRuleId(String businessRuleId);
    /**
     * 查询绑定的集成服务方法
     * 
     * @param methodMappingId 映射方法id
     * 
     * @return 业务模型方法映射
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel getBizMethodMapping(String methodMappingId);
    /**
     * 业务方法添加绑定业务服务方法
     * 
     * @param bizMethodMappingModel 业务模型方法映射
     * 
     * @return 业务模型方法映射
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel addBizMethodMapping(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel bizMethodMappingModel);
    /**
     * 修改绑定的业务服务方法
     * 
     * @param bizMethodMappingModel 业务模型方法映射
     * 
     * @return 业务模型方法映射
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel updateBizMethodMapping(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel bizMethodMappingModel);
    /**
     * 删除绑定的映射方法
     * 
     * @param id 映射方法id
     */
    void removeBizMethodMapping(String id);
    /**
     * 通过业务规则的id删除绑定的映射方法
     * 
     * @param id 映射方法id
     */
    void deleteByBusinessRuleId(String id);
    /**
     * 映射字段的校验方法
     * 
     * @param schemaCode 关联表业务模型子表编码
     * @param relativeCode 被关联表业务模型子表编码
     * 
     * @return 字段信息（逗号连接）
     */
    String compareBizMethodMapping(String schemaCode, String relativeCode);
    /**
     * 通过业务服务编码和服务方法编码获取绑定的业务方法的数量
     * 
     * @param serviceCode 业务服务编码
     * @param serviceMethodCode 业务方法编码
     * 
     * @return 统计业务方法数量
     */
    Integer countBizMethodMappingReference(String serviceCode, String serviceMethodCode);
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
     * @return true：删除成功；false：删除失败
     */
    Boolean removeBizPermGroupByGroupId(String groupId);
    /**
     * 根据删除数据项权限
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * 
     * @return true：删除成功；false：删除失败
     */
    Boolean removeBizPermPropertyBySchemaCodeAndCode(String schemaCode, String propertyCode);
    /**
     * 获取权限组信息
     * 
     * @param schemaCode 模型编码
     * 
     * @return 数据模型权限组信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsBySchemaCode(String schemaCode);
    /**
     * 根据应用管理权限组获取数据模型权限组信息
     * 
     * @param appPermGroupId 权限组id
     * 
     * @return 数据模型权限组信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsByAppPermGroupId(String appPermGroupId);
    /**
     * 获取权限组下的数据项权限信息
     * 
     * @param groupId 权限组id
     * 
     * @return 数据项权限信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermPropertyModel> getBizPermPropertiesByGroupId(String groupId);
    /**
     * 通过用户信息和模型编码获取数据项权限信息
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * 
     * @return 数据项权限信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> getBizPermGroupsByUserIdAndSchemaCode(String userId, String schemaCode);
    /**
     * Deprecated.
     * 
     * @param bizRuleModel 数据规则
     * 
     * @return 数据规则
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel addBizRule(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRuleModel);
    /**
     * Deprecated.
     * 
     * @param id 数据规则id
     * 
     * @return 数据规则
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel getBizRule(String id);
    /**
     * Deprecated.
     * 
     * @param sourceSchemaCode 模型编码
     * 
     * @return 数据规则列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel> getBizRules(String sourceSchemaCode);
    /**
     * Deprecated.
     * 
     * @param bizRuleModel 数据规则
     * 
     * @return 数据规则
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel updateBizRule(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRuleModel, String userId);
    /**
     * Deprecated.
     * 
     * @param id 数据规则id
     * @param enable 是否启用
     * 
     * @return 数据规则
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel updateBizRuleEnable(String id, Boolean enable);
    /**
     * Deprecated.
     * 
     * @param id 数据规则id
     */
    void deleteRule(String id);
    /**
     * 新建表单消息提醒
     * 
     * @param messageRemind 表单消息提醒
     * 
     * @return 表单消息提醒
     */
    com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel addBizRemind(com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel messageRemind);
    /**
     * 更新表单消息提醒
     * 
     * @param messageRemind 表单消息提醒
     * 
     * @return 表单消息提醒信息
     */
    com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel updateBizRemind(com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel messageRemind);
    /**
     * 获取表单消息提醒列表
     * 
     * @param schemaCode 表单编码
     * 
     * @return 表单消息提醒信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel> getBizReminds(String schemaCode, String sheetCode);
    /**
     * 获取表单消息提醒
     * 
     * @param remindId 提醒项ID
     * 
     * @return 表单消息提醒信息
     */
    com.authine.cloudpivot.engine.api.model.bizremind.BizRemindModel getBizRemind(String remindId);
    /**
     * 删除消息提醒
     * 
     * @param remindId 消息提醒id
     */
    void deleteBizRemind(String remindId);
    /**
     * 设置消息提醒是否启用
     * 
     * @param remindId 消息提醒id
     * @param isEnable 启用标记
     */
    void updateBizRemindEnabled(String remindId, Boolean isEnable);
    /**
     * 修改表单排序
     * 
     * @param sheetCode 表单编码
     * @param sortKey 排序
     * @param schemaCode 模型编码
     * 
     * @return true：更新成功；false：更新失败
     */
    Boolean updateBizFormSortKey(String sheetCode, int sortKey, String schemaCode);
    /**
     * 校验数据规则是否形成循环
     * 
     * @param bizRuleModel 数据规则
     * 
     * @return true：循环；false：不循环
     */
    Boolean checkRuleIsLoop(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRuleModel);
    /**
     * 获取报表信息
     * 
     * @param schemaCode 模型编码
     * @param multiWorkSheetCode 关联表单多选编码字段
     * @param multiWorkSheetValue 关联表单多选字段值
     * 
     * @return 报表对象
     */
    java.util.Map<String,Object> getMultWorkSheetChildData(String schemaCode, String multiWorkSheetCode, String multiWorkSheetValue);
    /**
     * 更新数据项修改时间
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * 
     * @return true：更新成功；false：更新失败
     */
    Boolean updateBizPropertyModifyTime(String schemaCode, String propertyCode);
    /**
     * 根据schemaCode查询所有已发布的数据项
     * 
     * @param schemaCode 模型编码
     * @param isPublish 是否发布
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getBizPropertyListBySchemaCode(String schemaCode, Boolean isPublish);
    /**
     * 根据数据模型code，查询表单列表
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 表单信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> getListBizFormBySchemaCode(String schemaCode);
    /**
     * 将数据标题转换为name，用作为流程实例名称
     * 
     * @param schemaCode 数据模型编码
     * @param schemaName 数据模型名称
     * @param summary 数据标题
     * @param dataMap 业务数据
     * 
     * @return 转换结果
     */
    String getName(String schemaCode, String schemaName, String summary, java.util.Map<String,Object> dataMap);
    /**
     * 将数据标题转换为content,不限长度
     * 
     * @param schemaCode 数据模型编码
     * @param schemaName 数据模型名称
     * @param summary 数据标题
     * @param dataMap 业务数据
     * 
     * @return 转换结果
     */
    String getContent(String schemaCode, String schemaName, String summary, java.util.Map<String,Object> dataMap);
    /**
     * 获取所有可以建立索引的数据项
     * 
     * @return 数据项类型集合
     */
    java.util.Set<com.authine.cloudpivot.engine.enums.type.BizPropertyType> getAllIndexAblePropertyTypes();
    /**
     * 获取索引配置信息
     * 
     * @return 索引配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.IndexConfigModel getIndexConfigInfo();
    /**
     * 根据数据项编码和类型获取数据项列表
     * 
     * @param code 数据项编码
     * @param propertyType 数据项类型
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getBizPropertyListByCodeAndType(String code, com.authine.cloudpivot.engine.enums.type.BizPropertyType propertyType);
    /**
     * 获取使用某一数据项的表单信息
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * @param childSchemaCode 子表编码
     * 
     * @return 表单信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> getFormByPropertyExist(String schemaCode, String propertyCode, String childSchemaCode);
    /**
     * 删除数据项前，获取校验信息
     * 
     * @param bizPropertyModel 待删除的数据项
     * @param mainBizPropertyModel 主模型的数据项（删除子表数据项时使用）
     * 
     * @return 提示信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyDelToastModel getPropertyDelToastInfo(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel bizPropertyModel, com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel mainBizPropertyModel);
    /**
     * 多模型修改关联关系（修改编码导入时使用）
     * 
     * @param schemaCode 原模型编码
     * @param oldSchemaCode 新模型编码
     * @param bizQueryPresentModel 模型视图关联关系
     * 
     * @return 视图查询条件
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryPresentModel refreshQueryPresentModel(String schemaCode, String oldSchemaCode, com.authine.cloudpivot.engine.api.model.bizquery.BizQueryPresentModel bizQueryPresentModel);
    /**
     * 删除附件信息
     * 
     * @param refIds 附件唯一标识refId集合
     */
    void deleteAttachmentData(java.util.List<String> refIds);
    /**
     * 获取外链对应的真实表单地址
     * 
     * @param id 表单id或短码
     * @param type 标识请求短码类型。f：发起流程，w:查看流程
     */
    java.util.HashMap<String,Object> getSheetResult(String id, String type, String ssoUri, String redisCodeValue);
    /**
     * 人员控件映射
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * @param sheetCode 表单编码
     * @param code 数据项编码
     */
    java.util.Map<String,Object> verifyPersonSelectMapping(String userId, String schemaCode, String sheetCode, String code, String currentuserId);
    /**
     * @return 返回sql关键字
     */
    java.util.List<String> getReservedWords();
    /**
     * 检查是否属于sql关键字
     * 
     * @param word sql关键字
     * 
     * @return 是否属于SQL关键字
     */
    boolean checkIfReservedWord(String word);
    /**
     * 新增打印模板
     * 
     * @param bizFormModel 打印模板设计信息
     */
    void createPrint(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel, String formCode);
    /**
     * @param schemaCode 模型编码
     * @param clientType 客户端类型 APP/PC
     * 
     * @return 当视图编码不存在时，按照sortkey升序排序，获取第一个作为视图的编码
     */
    String getQueryCodeWhenAbsent(String schemaCode, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
}
