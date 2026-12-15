// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程实例接口
 * 
 * @author liuqs
 */
public interface ExportTaskFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 保存导出任务信息
     * 
     * @param exportTaskModel 导出任务model
     * 
     * @return ExportTaskModel
     */
    com.authine.cloudpivot.engine.api.model.export.ExportTaskModel save(com.authine.cloudpivot.engine.api.model.export.ExportTaskModel exportTaskModel);
    /**
     * 通过id删除下载记录
     * 
     * @param id 主键ID
     */
    void delete(String id);
    /**
     * 通过id查询导出任务
     * 
     * @param id 主键id
     * 
     * @return 导出任务model
     */
    com.authine.cloudpivot.engine.api.model.export.ExportTaskModel findById(String id);
    /**
     * 分页查询导出任务
     * 
     * @param userId 用户id
     * @param beginTime 开始时间
     * @param endTime 结束时间
     * @param exportTaskStatus 任务状态
     * @param name 名称
     * @param pageable 分页参数
     * 
     * @return Page
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.export.ExportTaskModel> queryExportTasks(String userId, java.util.Date beginTime, java.util.Date endTime, com.authine.cloudpivot.engine.enums.status.ExportTaskStatus exportTaskStatus, String name, org.springframework.data.domain.Pageable pageable);
    /**
     * 导出列表数据
     * 
     * @param bizObjectQueryModel bo查询模型
     * @param properties 数据项
     * @param columnModels 查询数据项
     * @param userId 用户id
     * @param taskId 任务id
     * @param languageType 导出项语言类别
     */
    void exportData(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel bizObjectQueryModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> properties, java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> columnModels, String userId, String taskId, String languageType);
    /**
     * 子表导出
     * 
     * @param exportChildDataModel 子表导出模型44
     */
    void exportChildData(com.authine.cloudpivot.engine.api.model.export.ExportChildDataModel exportChildDataModel);
    /**
     * 批量导入列表数据
     * 
     * @param userId 用户id
     * @param fileName 文件名
     * @param schemaCode 模型编码
     * @param queryCode 查询编码
     * @param queryField 查询字段
     * @param taskId 任务id
     */
    void importDatas(String userId, String fileName, String schemaCode, String queryCode, String queryField, String taskId, String languageType);
    /**
     * 导入数据
     * 
     */
    void importData(com.authine.cloudpivot.engine.api.model.ImportDataParamModel importDataParamModel);
    /**
     * 子表导入
     * 
     * @param childData 子表数据
     * 
     * @return FileOperationResult
     */
    com.authine.cloudpivot.engine.api.model.importData.FileOperationResult importChildDatas(com.authine.cloudpivot.engine.api.model.importData.ChildDataOperationModel childData);
    /**
     * 执行二次导入列表人员映射
     * 
     * @param fileOperationResult 导入结果
     */
    void executeListStaffMapping(com.authine.cloudpivot.engine.api.model.importData.FileOperationResult fileOperationResult);
}
