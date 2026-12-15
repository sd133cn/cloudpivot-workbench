// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 视图设计配置信息接口
 * 
 * @author yanjl
 */
public interface BizQueryFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 通过模型编码获取列表头信息，从缓存
     * 
     * @param schemaCode 模型编码
     * 
     * @return 视图设计配置信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel> getListBySchemaCode(String schemaCode);
    /**
     * 通过模型编码获取列表头信息，从DB
     * 
     * @param schemaCode 模型编码
     * 
     * @return 视图设计配置信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel> getListBySchemaCodeFromDB(String schemaCode);
    /**
     * 通过模型编码获取列表头信息，从DB
     * 
     * @param schemaCode 模型编码
     * 
     * @return 视图设计配置信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryHeaderModel> getBizQueryHeaders(String schemaCode);
    /**
     * 通过列表编码和模型编码查询数据
     * 
     * @param schemaCode 模型编码
     * @param code 视图编码
     * 
     * @return 视图设计配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel getBySchemaCodeAndCode(String schemaCode, String code);
    /**
     * 检查列表中是否引用了数据项，为true時数据项不能刪除
     * 
     * @param propertyCode 数据项编码
     * @param schemaCode 模型编码
     * 
     * @return true：修改成功；false：修改失败
     */
    Boolean checkPropertyQuote(String propertyCode, String schemaCode);
    /**
     * 更新列表排序字段
     * 
     * @param schemaCode 模型编码
     * @param code 视图编码
     * @param sortKey 排序值
     * 
     * @return true：修改成功；false：修改失败
     */
    Boolean updateSortKey(String schemaCode, String code, Integer sortKey);
    /**
     * 发布默认的列表
     * 
     * @param schemaCode 模型编码
     * 
     * @return true：修改成功；false：修改失败
     */
    Boolean publishDefaultQuery(String schemaCode);
    /**
     * 根据数据模型schemaCode,在表单和模型发布时检查是否至少有一个列表发布，并且PC和APP都点亮
     * 
     * @param schemaCode 模型编码
     * 
     * @return true：发布成功；false：发布失败
     */
    Boolean checkAndPublishQuery(String schemaCode);
    /**
     * 点亮默认列表的PC和APP端
     * 
     * @param schemaCode 模型编码
     * 
     * @return true：修改成功；false：修改失败
     */
    Boolean showOnDefaultListPCAndApp(String schemaCode);
    /**
     * 获取视图设计配置信息
     * 
     * @param schemaCode 模型编码
     * @param code 视图编码
     * @param clientType 客户端信息（PC/APP/其他）
     * 
     * @return 视图设计配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel getBizQueryModel(String schemaCode, String code, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * 导入视图设计配置信息
     * 
     * @param bizQuery 视图设计配置信息
     * 
     * @return 视图设计配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel importSave(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel bizQuery);
    /**
     * 根据数据模型编码批量查询queryId列表
     * 
     * @param schemaCodes 模型编码集合
     * 
     * @return 视图设计配置id集合
     */
    java.util.List<String> getQueryIdsBySchemaCodes(java.util.List<String> schemaCodes);
    /**
     * 保存视图设计配置信息
     * 
     * @param bizQueryModel 视图设计配置信息
     * 
     * @return 视图设计配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel save(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel bizQueryModel);
    /**
     * 删除视图设计配置信息
     * 
     * @param bizQueryModel 视图设计配置信息
     */
    void delete(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel bizQueryModel);
    /**
     * 更新视图设计配置信息
     * 
     * @param bizQueryModel 视图设计配置信息
     * 
     * @return 视图设计配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel update(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel bizQueryModel);
    /**
     * 获取视图设计配置信息
     * 
     * @param queryId 视图设计配置id
     * 
     * @return 视图设计配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel get(String queryId);
    /**
     * 获取视图设计配置信息
     * 
     * @param schemaCode 模型编码
     * @param code 视图编码
     * @param clientType 客户端信息（PC/APP/其他）
     * @param formCode 表单编码
     * 
     * @return 视图设计配置信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel getBizQuery(String schemaCode, String code, com.authine.cloudpivot.engine.enums.type.ClientType clientType, String formCode);
    /**
     * 獲取甘特图信息
     * 
     * @param queryId 视图id
     * 
     * @return 甘特图信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryGanttModel getBizQueryFirstGanttByQueryId(String queryId);
    /**
     * 获取甘特图视图 普通视图也要校验
     * 
     * @param schemaCode 模型编码
     * 
     * @return 甘特图信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryGanttModel getBizQueryFirstGanttBySchemaCode(String schemaCode);
    /**
     * 检查父节点是否在子节点内
     * 
     * @param bizObjectModel 业务对象
     * 
     * @return 判断父节点是否属于子孙节点
     */
    boolean checkParentNodeIsInChildNode(com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel);
    /**
     * 检查包含甘特子节点
     * 
     * @param levelPropertyCode 层级属性编码
     * @param schemaCode 模型编码
     * @param ids 业务对象ID集合
     */
    Boolean validContainsGanttChildNode(String levelPropertyCode, String schemaCode, java.util.List<String> ids);
}
