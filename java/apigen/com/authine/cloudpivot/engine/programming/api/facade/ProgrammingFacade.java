// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.programming.api.facade;

/**
 * 在线开发
 * 
 * @author chenhuitao
 */
public interface ProgrammingFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据编码获取源代码列表（已发布+草稿）
     * 
     * @param code 源代码编码
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel> listSourcesByCode(String code);
    /**
     * 获取已发布的最新源码
     * 
     * @param code 源码编码
     * 
     * @return SourceCodeModel
     */
    com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel getLatestPublishedSourceByCode( String code);
    /**
     * 根据编码与版本号获取源代码
     * 
     * @param code 源码编码
     * @param version 版本号
     * 
     * @return SourceCodeModel
     */
    com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel getSourceByCodeAndVersion( String code, Integer version);
    /**
     * Deprecated.
     * 
     * @param sourceCodeModel 源码编码
     * 
     * @return 源代码
     */
    com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel getDraftSourceByCode( com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel sourceCodeModel);
    /**
     * 获取草稿源码
     * 
     * @param code 源码编码
     * @param type 源码类型
     * @param templateCode 没有草稿时，根据templateCode查找代码模板
     * 
     * @return 源码对象
     */
    com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel getDraftSource( String code, com.authine.cloudpivot.engine.programming.api.enums.CodeType type, String templateCode);
    /**
     * 新建源代码
     * 
     * @param sourceCodeModel SourceCodeModel
     * 
     * @return SourceCodeModel
     */
    com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel createSource( com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel sourceCodeModel);
    /**
     * 保存源代码
     * 
     * @param sourceCodeModel SourceCodeModel
     * 
     * @return SourceCodeModel
     */
    com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel saveDraftSource( com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel sourceCodeModel);
    /**
     * 根据源代码编码获取其最新版本号
     * 
     * @param code 源代码编码
     * 
     * @return 最新版本号
     */
    int getMaxVersionByCode( String code);
    /**
     * 发布源码
     * 
     * @param model 源码元数据
     * 
     * @return SourceCodeModel
     */
    com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel publish( com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel model);
    /**
     * 删除源码
     * 
     * @param model 源码
     */
    void deleteSource( com.authine.cloudpivot.engine.programming.api.model.SourceCodeModel model);
}
