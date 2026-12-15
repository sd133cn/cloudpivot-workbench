// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 删除用户收藏
 * 
 */
public interface UserFavoriteFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 删除用户收藏
     * 
     */
    void removeByAppCodeAndBizObjectType(String appCode, com.authine.cloudpivot.engine.enums.type.BizObjectType bizObjectType);
    /**
     * 删除
     * 
     */
    void deleteById(String id);
    /**
     * 删除
     * 
     */
    void deleteByModel(com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel model);
    /**
     * 移除用户收藏的流程
     * 
     */
    Boolean removeFavoritesWorkflow(String userId, String workflowCode);
    /**
     * 查询用户收藏模型列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel> listByUserIdAndType(String userId, com.authine.cloudpivot.engine.enums.type.BizObjectType bizObjectType);
    /**
     * 查询固定数量用户收藏模型
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel> listLimitSizeByUserIdAndType(String userId, com.authine.cloudpivot.engine.enums.type.BizObjectType bizObjectType, int limit);
    /**
     * 保存用户收藏模型
     * 
     */
    com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel save(com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel userFavoritesModel);
}
