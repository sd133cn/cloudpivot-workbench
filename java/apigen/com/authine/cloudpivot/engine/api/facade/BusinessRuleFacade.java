// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务规则facade
 * 
 * @param schemaCode 数据模型编码
 * 
 * @return 业务规则信息集合
 */
public interface BusinessRuleFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 查询业务规则列表
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return 业务规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> getListBySchemaCode(String schemaCode);
    /**
     * 根据规则编码查找业务规则
     * 
     * @param schemaCode 数据模型编码
     * @param ruleCode 规则编码
     * 
     * @return 业务规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel getBySchemaCodeAndCode(String schemaCode, String ruleCode);
    /**
     * 根据id查找业务规则
     * 
     * @param id 业务规则id
     * 
     * @return 业务规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel getByBusinessRuleId(String id);
    /**
     * 新增业务规则
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel addBusinessRule(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 更新业务规则
     * 
     * @param businessRuleModel 业务规则对象
     * 
     * @return 业务规则对象
     */
    com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel updateBusinessRule(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 删除业务规则
     * 
     * @param businessRuleId 规则id
     * 
     * @return true：删除成功；false：删除失败
     */
    Boolean removeBusinessRule(String businessRuleId);
    /**
     * 校验业务规则
     * 
     * @param methodList 方法列表
     * @param orgList 组织信息
     * @param schemaList 模型编码
     * @param businessRuleModels 业务规则信息集合
     * 
     * @return 校验结果
     */
    java.util.Map<String,java.util.List<String>> checkBusinessRule(java.util.Set<String> methodList, java.util.Set<String> orgList, java.util.Set<String> schemaList, java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> businessRuleModels);
    /**
     * 模型导入校验数据规则，返回提示信息列表
     * 
     * @param businessRuleModels 业务规则信息
     * 
     * @return 校验结果
     */
    java.util.List<String> schemaImportCheckBusinessRule(java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> businessRuleModels);
    /**
     * 导入业务规则元数据值处理
     * 
     * @param businessRuleModel 业务规则信息
     * @param code 模型编码
     * @param subCodes 子表编码
     * 
     * @return 业务规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel parseBusinessRuleModel(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel, String code, java.util.Map<String,String> subCodes);
    /**
     * 执行自定义业务规则
     * 
     * @param schemaCode 模型编码
     * @param businessRuleCode 业务规则编码
     * @param bizObject 业务对象信息
     * 
     * @return 业务对象信息
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel startCustomBusinessRuleFlow(String schemaCode, String businessRuleCode, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject);
    /**
     * 获取业务规则节点运行地图
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务规则节点运行地图
     */
    java.util.Map<String,com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleRunMapModel> getNodeRunMaps(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 查询业务规则列表
     * 
     * @param quoteProperty 关联的数据项编码
     * 
     * @return 业务规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> getBusinessRulesByQuoteProperty(String quoteProperty);
    /**
     * 保存
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel save(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 导入保存，不创建定时任务
     * 
     * @param businessRuleModel 业务规则信息
     */
    void importSave(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 导入修改，不创建定时任务
     * 
     * @param businessRuleModel 业务规则信息
     */
    void importUpdate(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 校验定时任务业务规则
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return true：配置正确；false：配置错误
     */
    boolean checkSchedulerJobBusinessRule(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 检查并补充默认业务规则
     * 
     * @param schemaCode 数据模型编码
     */
    void checkAndFillDefaultBusinessRule(String schemaCode);
    /**
     * 查询业务规则列表
     * 
     * @param schemaCode 模型编码
     * 
     * @return 业务规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> searchListBySchemaCode(String schemaCode);
    /**
     * 更新
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel update(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 删除
     * 
     * @param businessRuleId 业务规则id
     */
    void delete(String businessRuleId);
    /**
     * 创建默认业务规则
     * 
     * @param schemaCode 数据模型编码
     * 
     * @return true：创建成功；false：创建失败
     */
    Boolean createDefaultBusinessRule(String schemaCode);
    /**
     * 查询所有用户自定义规则
     * 
     * @return 业务规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> getAllCustomBusinessRule();
    /**
     * 获取所有可用业务规则
     * 
     * @param defaultRule 是否默认业务规则
     * @param bizRuleType 业务规则类型
     * @param schemaCodes 模型编码集合
     * 
     * @return 业务规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> getListBySchemaCodes(boolean defaultRule, com.authine.cloudpivot.engine.enums.type.bizrule.BizRuleType bizRuleType, java.util.List<String> schemaCodes);
    /**
     * 查询业务规则数据源类型是否为第三方数据源
     * 
     * @param schemaCode 模型编码
     * @param businessRuleType 规则编码
     * 
     * @return true：是第三方数据源；false：是本地数据源
     */
    boolean businessRuleIsBizAction(String schemaCode, com.authine.cloudpivot.engine.enums.type.bizrule.DefaultBusinessRuleType businessRuleType);
    /**
     * 获取业务规则关联关系
     * 
     * @param schemaCode 模型编码
     * @param bizPropertyCode 数据项编码
     * @param deleteCheck 删除检验
     * 
     * @return 关联关系信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.quote.BusinessRuleQuoteModel> getBizRuleQuoteModelList(String schemaCode, String bizPropertyCode, boolean deleteCheck);
    /**
     * 业务规则地图校验
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务额规则地图
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.check.BizRuleNodeErrorCheckVO> checkBizRuleError(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 业务规则引用关系
     * 
     * @param businessRuleId 业务规则ID
     * 
     * @return 业务规则引用关系信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.quote.BusinessRuleQuoteModel businessRuleQuoteList(String businessRuleId);
    /**
     * 业务规则是否已经被自定义按钮绑定
     * 
     * @param schemaCode 模型编码
     * @param code 显示权限，绑定对象编码
     * @param bindBusinessRule 显示权限，绑定对象类型
     */
    void isServiceRuleBindButtons(String schemaCode, String code, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonShowPermType bindBusinessRule);
    /**
     * 业务规则日志查询
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizrule.log.RuleLogModel> queryRuleLog(com.authine.cloudpivot.engine.api.model.bizrule.log.RuleLogQuerySpec querySpec);
    com.authine.cloudpivot.engine.api.model.bizrule.log.RuleLogModel getRuleLog(String id);
    /**
     * 根据规则日志id查询规则下节点日志列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.log.RuleNodeLogModel> listRuleNodeLogByLogId(String ruleLogId);
}
