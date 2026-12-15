// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 用户个性设置服务类
 * 
 * @author zhangjie
 */
public interface UserSettingFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 创建用户意见
     * 
     * @param userComment 用户意见
     * 
     * @return UserCommentModel
     */
    com.authine.cloudpivot.engine.api.model.runtime.UserCommentModel addUserComment(com.authine.cloudpivot.engine.api.model.runtime.UserCommentModel userComment);
    /**
     * 根据用户意见id删除用户意见
     * 
     * @param id 用户意见id
     * @param userId 用户id
     * 
     * @return Boolean
     */
    Boolean removeUserComment(String id, String userId);
    /**
     * 根据用户意见id获取用户意见
     * 
     * @param id 用户意见id
     * 
     * @return UserCommentModel
     */
    com.authine.cloudpivot.engine.api.model.runtime.UserCommentModel getUserComment(String id);
    /**
     * 根据用户id获取用户意见列表
     * 
     * @param userId 用户id
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserCommentModel> getUserComments(String userId);
    /**
     * 更新用户意见
     * 
     * @param userComment 用户意见
     * 
     * @return UserCommentModel
     */
    com.authine.cloudpivot.engine.api.model.runtime.UserCommentModel updateUserComment(com.authine.cloudpivot.engine.api.model.runtime.UserCommentModel userComment);
    /**
     * 新增用户收藏夹
     * 
     * @param model 用户收藏夹
     * 
     * @return Boolean
     */
    Boolean addUserFavorites(com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel model);
    /**
     * 添加最近使用的模型，只能有四个
     * 
     * @param model 用户收藏夹
     * 
     * @return Boolean
     */
    Boolean addUserFavoriteBizModel(com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel model);
    /**
     * 取消常用流程
     * 
     * @param userId 用户id
     * @param workflowCode 流程编码
     * 
     * @return Boolean
     */
    Boolean removeFavoriteWorkflow(String userId, String workflowCode);
    /**
     * 根据业务对象类型获取用户的收藏夹数据
     * 
     * @param userId 用户id
     * @param bizObjectType 业务对象类型
     * 
     * @return List
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel> getUserFavorites(String userId, com.authine.cloudpivot.engine.enums.type.BizObjectType bizObjectType);
    /**
     * 添加保存常用意见
     * 
     * @param model 保存常用意见
     * 
     * @return Boolean
     */
    com.authine.cloudpivot.engine.api.model.runtime.CommonCommentModel saveCommonComment(com.authine.cloudpivot.engine.api.model.runtime.CommonCommentModel model);
    /**
     * 更新常用意见排序值
     * 
     * @param models 更新常用意见排序值
     */
    void updateCommentSort(java.util.List<com.authine.cloudpivot.engine.api.model.runtime.CommonCommentModel> models);
    /**
     * 获取常用意见列表数量
     * 
     * @param userId 当前登陆用户ID
     * 
     * @return 意见列表数量
     */
    int getCommentCounts(String userId);
    /**
     * 获取常用意见列表
     * 
     * @param userId 当前登陆用户ID
     * 
     * @return 意见列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.CommonCommentModel> getCommonCommentList(String userId);
    /**
     * 获取常用意见列表
     * 
     * @param id 当前登陆用户ID
     * 
     * @return 意见列表
     */
    com.authine.cloudpivot.engine.api.model.runtime.CommonCommentModel getCommonComment(String id);
    /**
     * 删除常用意见
     * 
     * @param ids 意见id
     * 
     * @return true/false
     */
    int removeCommonCommentsByIds(java.util.List<String> ids);
    /**
     * 删除收藏应用
     * 
     */
    Boolean removeFavoriteApp(String userId, String appCode);
    void addUserFavoritesApps(String userId, java.util.List<String> appCodeList);
    /**
     * 保存最近使用应用
     * 
     */
    Boolean saveRecentlyUsedApp(String userId, String appCode);
    /**
     * 我的快捷方式【我最近使用的流程与模型】
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.UserFavoritesModel> listFavoritesShortcut(String userId);
    void removeUserFavorites(String userId, com.authine.cloudpivot.engine.enums.type.BizObjectType bizObjectType);
}
