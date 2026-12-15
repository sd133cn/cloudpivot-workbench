// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 数据规则facade
 * 
 * @param bizDataRuleModel 数据规则信息
 * 
 * @return true：保存成功；false：保存失败
 */
public interface BizDataRuleFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 保存数据规则
     * 
     * @param bizDataRuleModel 数据规则信息
     * 
     * @return true：保存成功；false：保存失败
     */
    Boolean addBizDataRule(com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel bizDataRuleModel);
    /**
     * 批量校验计算规则死循环
     * 
     * @param bizDataRuleModels 计算规则
     */
    void checkCalculateRulesDeadCycle(java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> bizDataRuleModels);
    /**
     * 更新数据规则
     * 
     * @param bizDataRuleModel 数据规则信息
     * 
     * @return true：更新成功；false：更新失败
     */
    Boolean updateBizDataRule(com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel bizDataRuleModel);
    /**
     * 删除数据规则
     * 
     * @param id 数据规则id
     * 
     * @return true：删除成功；false：删除失败
     */
    Boolean deleteBizDataRule(String id);
    /**
     * 根据数据模型编码列表删除数据规则
     * 
     * @param schemaCodes 模型编码
     * 
     * @return true：删除成功；false：删除失败
     */
    Boolean deleteBizDataRuleBySchemaCodes(java.util.List<String> schemaCodes);
    /**
     * 查询业务规则列表
     * 
     * @param schemaCode 模型编码
     * @param dataRuleType 规则类型
     * 
     * @return 数据规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> getListBySchemaCodeAndDataRuleType(String schemaCode, com.authine.cloudpivot.engine.enums.type.bizmodel.DataRuleType dataRuleType);
    /**
     * 查询数据规则列表
     * 
     * @param schemaCode 模型编码
     * 
     * @return 数据规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> getListBySchemaCode(String schemaCode);
    /**
     * Deprecated. 使用getListBySchemaCode
     * 
     * @param sheetCode 数据项编码
     * 
     * @return 数据规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> getListBySheetCode(String sheetCode);
    /**
     * 根据模型编码，字段编码，规则类型，校验类型查询是否存在数据规则
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * @param dataRuleType 规则类型
     * @param checkType 校验类型
     * 
     * @return true：存在；false：不存在
     */
    Boolean existsBizDataRule(String schemaCode, String propertyCode, com.authine.cloudpivot.engine.enums.type.bizmodel.DataRuleType dataRuleType, Integer checkType);
    /**
     * 执行计算规则
     * 
     * @param expression 计算规则表达式
     * @param schemaCode 模型编码
     * @param dataParamsMap 参数列表
     * 
     * @return 计算结果
     */
    Object calculateRule(String expression, String schemaCode, java.util.Map<String,Object> dataParamsMap);
    /**
     * Deprecated. 使用getListBySchemaCode
     * 
     * @param schemaCode 模型编码
     * 
     * @return 数据规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> getEmptyRowCheckRuleBySchemaCode(String schemaCode);
    /**
     * 根据数据模型编码删除数据规则数据
     * 
     * @param schemaCode 模型编码
     */
    void deleteBySchemaCode(String schemaCode);
    /**
     * 保存数据规则
     * 
     * @param bizDataRuleModel 数据规则信息
     * 
     * @return 数据规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel bizDataRuleModel);
    /**
     * 批量保存数据规则
     * 
     * @param bizDataRules 数据规则信息
     */
    void batchSaveBizDataRules(java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> bizDataRules);
    /**
     * 获取计算规则表达式
     * 
     * @param options 规则配置信息
     * 
     * @return 计算规则表达式
     */
    String getCalRuleExpression(String options);
    /**
     * 获取计算规则 所有数据项参数
     * 
     * @param expression 规则配置数据
     * @param removeBrackets 移除大括号
     * 
     * @return 数据项参数
     */
    java.util.Set<String> getCalDataRuleParams(String expression, boolean removeBrackets);
    /**
     * 计算规则排序
     * 
     * @param calculateRuleList 待处理计算规则
     * @param schemaCode 模型编码
     * 
     * @return 数据规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> calculateRuleSort(java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> calculateRuleList, String schemaCode);
    /**
     * 校验规则格式 （目前只校验计算规则） 主表计算规则 - 1.使用子表字段时，只能作为聚合函数的参数 子表计算规则 - 1.不能使用其他子表字段 - 2.聚合函数不能使用子表字段
     * 
     * @param bizDataRuleModel 计算规则
     */
    void checkDataRuleFormat(com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel bizDataRuleModel);
    /**
     * 校验数据规则格式
     * 
     * @param bizDataRuleModel 数据规则
     * 
     * @return 错误码
     */
    com.authine.cloudpivot.engine.enums.ErrCode doCheckDataRuleFormat(com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel bizDataRuleModel);
    /**
     * 获取数据规则列表
     * 
     * @param schemaCode 模型编码
     * @param dataRuleType 规则类型
     * 
     * @return 数据规则信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> bizDataRuleList(String schemaCode, Integer dataRuleType);
    /**
     * 执行计算规则
     * 
     * @param expression 计算规则表达式
     * @param schemaCode 模型编码
     * @param dataParamsMap 参数列表
     * @param bizObjectModel 业务数据
     * 
     * @return 计算结果
     */
    Object calculateRule(String expression, String schemaCode, java.util.Map<String,Object> dataParamsMap, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel);
    /**
     * 加载计算规则函数列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.RuleFunctionBaseInfo> listCalculateRuleFunction(com.authine.cloudpivot.engine.enums.type.bizmodel.RuleFunctionType type);
    /**
     * 保存数据规则
     * 
     * @param bizDataRuleModel 数据规则信息
     * @param check 是否校验
     * 
     * @return 数据规则信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel bizDataRuleModel, boolean check);
}
