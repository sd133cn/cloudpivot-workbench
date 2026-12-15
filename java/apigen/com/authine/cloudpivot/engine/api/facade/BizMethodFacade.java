// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务方法门面
 * 
 * @param schemaCode 模型编码
 * 
 * @return 业务方法集合
 */
public interface BizMethodFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据业务模型编码查询业务方法列表
     * 
     * @param schemaCode 模型编码
     * 
     * @return 业务方法集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel> getBySchemaCode(String schemaCode);
    /**
     * 保存业务方法
     * 
     * @param bizMethodModel 业务方法模型
     * 
     * @return 业务方法模型
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel bizMethodModel);
    /**
     * 通过模型编码，方法名称查询业务方法
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法编码
     * 
     * @return 业务方法模型
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodModel getBySchemaCodeAndCode(String schemaCode, String methodCode);
    /**
     * 通过模型方面，方法名称删除方法，删除方法需要删除绑定的映射
     * 
     * @param schemaCode 模型编码
     * @param methodCode 方法编码
     * 
     * @return 是否删除成功
     */
    Boolean deleteBySchemaCodeAndCode(String schemaCode, String methodCode);
    /**
     * 通过模型编码批量删除业务方法
     * 
     * @param schemaCode 模型编码
     * 
     * @return 是否删除成功
     */
    Boolean deleteBySchemaCode(String schemaCode);
}
