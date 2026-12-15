// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 查询报表数据源权限
 * 
 * @author luoee
 */
public interface ReportDatasourcePermissionFacade {
    /**
     * 查询报表数据源权限
     * 
     * @param userId 用户id
     * 
     * @return 报表数据源权限模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel> listByUserId(String userId);
    /**
     * 查询某条数据流的具体权限信息
     * 
     * @param objectId 报表数据源权限id
     * 
     * @return 报表数据源权限模型
     */
    com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel getByObjectId(String objectId);
    /**
     * 批量查询数据流的具体权限信息
     * 
     * @param objectIdList 报表数据源权限列表
     * 
     * @return 报表数据源权限模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel> findByObjectIds(java.util.List<String> objectIdList);
    /**
     * 批量查询数据流的具体权限信息
     * 
     * @param model 报表数据源权限模型
     */
    void updateReportPermission(com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel model);
    /**
     * 新增数据流节点
     * 
     * @param model 报表数据源权限模型
     */
    void addReportPermission(com.authine.cloudpivot.engine.api.model.report.ReportDatasourcePermissionModel model);
    /**
     * 删除数据流节点
     * 
     * @param objectIdList 报表数据源权限id列表
     */
    void deleteReportPermission(java.util.List<String> objectIdList);
}
