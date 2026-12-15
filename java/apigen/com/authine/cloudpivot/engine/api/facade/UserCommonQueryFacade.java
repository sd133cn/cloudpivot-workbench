// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 用户常用查询相关的接口
 * 
 * @author yfh
 */
public interface UserCommonQueryFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 添加保存常用查询
     * 
     * @param model 用户常用查询
     */
    com.authine.cloudpivot.engine.api.model.system.UserCommonQueryModel saveCommonQuery(com.authine.cloudpivot.engine.api.model.system.UserCommonQueryModel model);
    /**
     * 删除常用查询
     * 
     * @param ids 常用查询id，多个使用“,”分割
     * @param userId 用户userId
     */
    void deleteCommonQuery(String ids, String userId);
    /**
     * 列表查询
     * 
     * @param schemaCode 模型编码
     * @param queryCode 需要查询对象的code
     * @param type 类型 VIEW_QUERY:视图查询 VIEW_EXPORT_QUER
     * @param userId 用户userId
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.UserCommonQueryModel> findList(String schemaCode, String queryCode, com.authine.cloudpivot.engine.enums.type.UserCommonQueryType type, String userId);
    /**
     * 根据ID查询
     * 
     * @param id id
     */
    com.authine.cloudpivot.engine.api.model.system.UserCommonQueryModel findById(String id);
    /**
     * 移动排序
     * 
     * @param id 需要排序的对象的id
     * @param moveDirection 移动方向 up:向上移动 down:向下移动
     */
    void moveSort(String id, String moveDirection);
    /**
     * 列表查询
     * 
     * @param schemaCode 模型编码
     * @param queryCode 需要查询对象的code
     * @param type 类型 VIEW_QUERY:视图查询 VIEW_EXPORT_QUER
     * @param userId 用户userId
     */
    com.authine.cloudpivot.engine.api.model.system.UserCommonQueryModel getCommonQuery(String schemaCode, String queryCode, com.authine.cloudpivot.engine.enums.type.UserCommonQueryType type, String userId);
}
