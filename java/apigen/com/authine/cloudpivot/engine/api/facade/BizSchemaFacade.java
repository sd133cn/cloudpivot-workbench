// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 数据模型接口
 * 
 * @param code 模型编码
 * 
 * @return 模型信息
 */
public interface BizSchemaFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据编码查询数据模型
     * 
     * @param code 模型编码
     * 
     * @return 模型信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel getBySchemaCode(String code);
    /**
     * 根据编码查询数据模型（带数据项信息）
     * 
     * @param code 模型编码
     * @param published 是否发布
     * 
     * @return 模型信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel getBySchemaCodeWithProperty(String code, Boolean published);
    /**
     * 获取所有已发布的模型信息
     * 
     * @return 模型信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel> getAllPublishBizSchema();
    /**
     * 根据模型编码查询已发布的模型信息
     * 
     * @param code 模型编码
     * 
     * @return 模型信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel getPublishBizSchemaByCode(String code);
    /**
     * Deprecated.
     * 
     * @param code 模型编码
     */
    void forceOperateNameSpace(String code);
    /**
     * 新增数据模型
     * 
     * @param bizSchema 模型信息
     * 
     * @return 模型信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchema);
    /**
     * @param bizSchema 模型信息
     * @param createDefaultProperty 是否创建默认数据项（模型导入使用）
     * 
     * @return 模型信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchema, boolean createDefaultProperty, boolean createDefaultBizMethod);
    /**
     * 更新数据模型
     * 
     * @param bizSchema 模型信息
     * 
     * @return 模型信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel update(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchema);
    /**
     * 删除数据模型
     * 
     * @param schemaCode 模型编码
     * 
     * @return true：删除成功；false：删除失败
     */
    Boolean deleteByCode(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param schemaCode 模型信息
     * 
     * @return true：发布成功；false：发布失败
     */
    Boolean checkSummaryAndPublish(String schemaCode, String userId);
    /**
     * 发布模型及其数据项
     * 
     * @param schema 模型编码
     * @param userId 用户id
     * @param isChildTable 是否子表
     * 
     * @return true：发布成功；false：发布失败
     */
    Boolean publish(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel schema, String userId, boolean isChildTable);
    /**
     * 根据模型code , summaryJson更新摘要
     * 
     * @param schemaCode 模型编码
     * @param summaryJson 摘要json
     * 
     * @return true：更新成功；false：更新失败
     */
    Boolean updateSummary(String schemaCode, String summaryJson);
    /**
     * 将数据标题转换为name，此name用作为流程实例名称
     * 
     * @param schemaCode 数据模型编码
     * @param schemaName 数据模型名称
     * @param summary 数据标题
     * @param dataMap 业务数据
     * 
     * @return 转换后的名称
     */
    String getName(String schemaCode, String schemaName, String summary, java.util.Map<String,Object> dataMap);
    /**
     * 获取标题
     * 
     * @param schemaCode 模型编码
     * @param schemaName 模型名称
     * @param summary 概要信息
     * @param dataMap 业务数据
     * 
     * @return 摘要信息
     */
    String getContent(String schemaCode, String schemaName, String summary, java.util.Map<String,Object> dataMap);
    /**
     * 获取数据摘要
     * 
     * @param schemaCode 模型编码
     * @param summary 概要信息
     * @param dataMap 业务数据
     * 
     * @return 摘要信息
     */
    String getSummaryValue(String schemaCode, String summary, java.util.Map<String,Object> dataMap);
    /**
     * 根据应用编码查询数据模型
     * 
     * @param appCode 应用编码
     * 
     * @return 模型信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel> findBizSchemaByAppCode(String appCode);
    /**
     * 删除数据模型
     * 
     * @param bizSchemaModel 模型信息
     */
    void delete(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel);
    /**
     * 获取模型总数
     * 
     * @return 模型数量
     */
    long count();
    /**
     * 根据模型编码批量获取模型
     * 
     * @param codes 模型编码集合
     * 
     * @return 模型信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel> findByCodes(java.util.List<String> codes);
    /**
     * 修改模型删除标记
     * 
     * @param schemaCode 模型编码
     * @param deleted 是否删除
     */
    void updateDeleteFlag(String schemaCode, boolean deleted);
}
