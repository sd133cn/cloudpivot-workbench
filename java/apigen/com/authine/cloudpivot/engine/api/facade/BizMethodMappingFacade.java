// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务方法映射接口
 * 
 * @param schemaCode 模型编码
 * @param methodCode 方法编码
 * 
 * @return 统计数量
 */
public interface BizMethodMappingFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 通过方法id查询映射方法数量
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法编码
     * 
     * @return 统计数量
     */
    long countBySchemaCodeAndMethodCode(String schemaCode, String methodCode);
    /**
     * 通过模型方面，方法名称删除方法，批量删除绑定的映射
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法编码
     * 
     * @return 是否删除成功
     */
    Boolean deleteBySchemaCodeAndCode(String schemaCode, String methodCode);
    /**
     * 通过模型编码, 方法编码查询绑定的映射方法列表
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法编码
     * 
     * @return 业务方法映射集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> getBizMethodMappings(String schemaCode, String methodCode);
    /**
     * 通过模型编码查询绑定的映射方法列表
     * 
     * @param schemaCode 模型编码
     * 
     * @return 业务方法映射集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> getBySchemaCode(String schemaCode);
    /**
     * 通过映射方法id查询映射的方法
     * 
     * @param methodMappingId 业务方法映射ID
     * 
     * @return 业务方法映射模型
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel getBizMethodMapping(String methodMappingId);
    /**
     * 通过模型编码，业务方法编码删除映射方法
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法编码
     * 
     * @return 是否删除成功
     */
    Boolean deleteBySchemaCodeAndMethodCode(String schemaCode, String methodCode);
    /**
     * 通过集成服务编码和集成方法编码查询映射方法
     * 
     * @param serviceCode 集成服务编码
     * @param serviceMethodCode 成方法编码
     * 
     * @return 业务方法映射集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> getByServiceCodeAndServiceMethodCode(String serviceCode, String serviceMethodCode);
    /**
     * 通过业务规则ID查询映射方法
     * 
     * @param businessRuleId 业务规则ID
     * 
     * @return 业务方法映射集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel> findByBusinessRuleId(String businessRuleId);
    /**
     * 通过业务规则ID删除映射方法
     * 
     * @param businessRuleId 业务规则ID
     * 
     * @return 删除数量
     */
    Integer deleteByBusinessRuleId(String businessRuleId);
    /**
     * 添加业务方法映射
     * 
     * @param bizMethodMappingModel 业务方法映射模型
     * 
     * @return 业务方法映射模型
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel addBizMethodMapping(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel bizMethodMappingModel);
}
