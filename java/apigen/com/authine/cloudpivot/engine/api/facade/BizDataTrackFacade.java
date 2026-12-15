// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 表单留痕
 * 
 * @author harry
 */
public interface BizDataTrackFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 获取表单留痕列表
     * 
     * @param userId 当前用户id
     * @param pageable 分页信息
     * @param schemaCode 模型编码
     * @param ids 业务数据id集合
     * 
     * @return 表单留痕信息
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.biztrack.TrackModel> searchBizDataTrack(String userId, org.springframework.data.domain.Pageable pageable, String schemaCode, java.util.List<String> ids);
    /**
     * 保存表单留痕记录
     * 
     * @param model 表单留痕信息
     * 
     * @return 表单留痕信息
     */
    com.authine.cloudpivot.engine.api.model.biztrack.TrackModel saveDataTrack(com.authine.cloudpivot.engine.api.model.biztrack.TrackModel model);
    /**
     * 通过业务数据id获取表单留痕列表
     * 
     * @param userId 当前用户id
     * @param bizObjectId 业务数据id
     * @param pageable 分页信息
     * 
     * @return 表单留痕信息
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.biztrack.TrackModel> getDataTrackDetailByBizObjectId(String userId, String bizObjectId, org.springframework.data.domain.Pageable pageable);
    /**
     * 保存留痕记录
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * @param sheetCode 视图编码（用于判断留痕是否开启）
     * @param newObject 修改后数据
     * @param oldObject 修改前数据
     */
    void saveDataTrackInfo(String userId, String schemaCode, String sheetCode, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel newObject, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel oldObject);
    /**
     * 批量保存留痕记录
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * @param sheetCode 视图编码（用于判断留痕是否开启）
     * @param newObjects 修改后数据
     * @param oldObjects 修改前数据
     */
    void saveDataTrackInfo(String userId, String schemaCode, String sheetCode, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> newObjects, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> oldObjects);
    /**
     * 查询子表留痕信息
     * 
     * @param userId 用户id
     * @param schemaCode 主表模型编码
     * @param detailId 留痕详情ID
     * @param operationType 子表操作类型
     * @param pageable pageable
     * 
     * @return 表单子表留痕信息
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.biztrack.TrackChildModel> searchBizDataTrackChild(String userId, String schemaCode, String detailId, com.authine.cloudpivot.engine.enums.status.DataRowStatus operationType, org.springframework.data.domain.Pageable pageable);
}
