// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 视图展示列接口
 * 
 * @author yanjl
 */
public interface BizQueryColumnFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据列表id获取展示列信息
     * 
     * @param queryId 查询条件id
     * @param clientType 客户端信息（PC/APP/其他）
     * 
     * @return 展示列信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> getListByQueryId(String queryId, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * 根据列表id获取展示列信息
     * 
     * @param queryId 查询条件id
     * 
     * @return 展示列信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> getListByQueryId(String queryId);
    /**
     * 获取展示的某一个数据项
     * 
     * @param queryId 查询条件id
     * @param propertyCode 数据项编码
     * @param clientType 客户端类型
     * @param schemaCode 模型编码
     * 
     * @return 展示列信息
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel getByQueryIdAndPropertyCode(String queryId, String propertyCode, com.authine.cloudpivot.engine.enums.type.ClientType clientType, String schemaCode);
    /**
     * 保存所有更改展示列
     * 
     * @param bizQueryColumns 展示列信息集合
     * @param queryId 查询条件id
     * @param clientType 客户端信息（PC/APP/其他）
     * 
     * @return true：修改成功；false：修改失败
     */
    Boolean saveAll(java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> bizQueryColumns, String queryId, com.authine.cloudpivot.engine.enums.type.ClientType clientType);
    /**
     * 保存Copy PC端到APP端
     * 
     * @param bizQueryColumn 展示列信息
     * 
     * @return 展示列信息集合
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel saveCopy(com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel bizQueryColumn);
    /**
     * 刪除展示列信息
     * 
     * @param queryId 查询条件id
     */
    void deleteByQueryId(String queryId);
    /**
     * 通過模型編碼獲取所有信息
     * 
     * @param schemaCode 模型编码
     * 
     * @return 展示列信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> getListBySchemaCode(String schemaCode);
    /**
     * 根据queryId批量查询视图展示字段
     * 
     * @param queryIds 查询条件id集合
     * 
     * @return 展示列信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> findByQueryIds(java.util.List<String> queryIds);
}
