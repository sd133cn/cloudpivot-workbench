// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 视图排序字段接口
 * 
 * @author yanjl
 */
public interface BizQuerySortFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 獲取排序列信息
     * 
     * @param queryId 视图设计配置id集合
     * @param clientType 客户端信息（PC/APP/其他）
     * 
     * @return 视图排序字段集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel> getListByQueryId(String queryId, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * 獲取排序列信息
     * 
     * @param queryId 视图设计配置id集合
     * 
     * @return 视图排序字段集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel> getListByQueryId(String queryId);
    /**
     * 獲取某一個的排序
     * 
     * @param queryId 视图设计配置id集合
     * @param propertyCode 数据项编码
     * @param clientType 客户端信息（PC/APP/其他）
     * 
     * @return 视图排序字段
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel getByQueryIdAndPropertyCode(String queryId, String propertyCode, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * 存在則更新否則新增
     * 
     * @param bizQuerySorters 视图排序字段集合
     * @param queryId 视图设计配置id集合
     * @param clientType 客户端信息（PC/APP/其他）
     * 
     * @return true：保存成功；false：保存失败
     */
    Boolean saveAll(java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel> bizQuerySorters, String queryId, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * 保存Copy PC端到APP端
     * 
     * @param sort 视图排序字段
     * 
     * @return 视图排序字段集合
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel saveCopy(com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel sort);
    /**
     * 刪除列表下的排序字段
     * 
     * @param queryId 视图设计配置id集合
     */
    void deleteByQueryId(String queryId);
    /**
     * 通過模型編碼獲取所有信息
     * 
     * @param schemaCode 模型编码
     * 
     * @return 视图排序字段集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel> getListBySchemaCode(String schemaCode);
    /**
     * 根据视图id查询排序字段
     * 
     * @param queryIds 视图设计配置id集合
     * 
     * @return 视图排序字段集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQuerySortModel> findByQueryIds(java.util.List<String> queryIds);
}
