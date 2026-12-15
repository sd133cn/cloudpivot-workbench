// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 构建应用信息
 * 
 * @author harry
 */
public interface ReportFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 构建应用信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.report.BizModelGroupModel buildApp(String appCodeId, String appName, String datasourceType, java.util.List<com.authine.cloudpivot.engine.api.model.application.AppFunctionModel> appFunctionModels);
    /**
     * 以xml文件的形式导出报表（包括报表模型和仪表盘）
     * 
     * @param reportCode 报表编码
     * @param response http响应
     */
    void exportReportSchema(String reportCode, javax.servlet.http.HttpServletResponse response);
    /**
     * 检验单个报表的报表编码唯一性和仪表盘中图表引用数据源的存在性
     * 
     * @param reportImportExportModel 报表导出导入模型
     * @param schemaCode 新报表模型编码
     * 
     * @return 报表导入文件校验结果
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportMsgModel> checkReportSchema(com.authine.cloudpivot.engine.api.model.report.ReportImportExportModel reportImportExportModel, String schemaCode);
    /**
     * 导入单个报表
     * 
     * @param reportImportExportModel 报表导出导入模型
     * @param override 是否覆盖导入
     * @param parentId 报表所属分组的Id
     * @param userId 操作人
     * 
     * @return 导入是否成功
     */
    Boolean importReportSchema(com.authine.cloudpivot.engine.api.model.report.ReportImportExportModel reportImportExportModel, Boolean override, String parentId, String userId);
    /**
     * 导出指定应用下的所有报表元数据
     * 
     * @param appCode 应用编码
     * 
     * @return 应用下报表元数据
     */
    com.authine.cloudpivot.engine.api.model.report.ReportMetaDataModel exportReportMetaData(String appCode);
    /**
     * 检验应用包中的报表元数据
     * 
     * @param appCode 应用模编码
     * @param appName 应用名称
     * @param reportMetaDataModel 应用下报表元数据
     * @param reportCodeList 新旧报表模型编码
     * 
     * @return 报表导入文件校验结果
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportMsgModel> checkReportMetaData(String appCode, String appName, com.authine.cloudpivot.engine.api.model.report.ReportMetaDataModel reportMetaDataModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> reportCodeList);
    /**
     * 导入制定应用的报表元数据
     * 
     * @param appcode 应用编码
     * @param reportMetaData 报表元数据
     * @param reportCodeList 新旧报表模型编码
     * @param override 是否覆盖导入
     * @param userId 操作人
     * 
     * @return 导入是否成功
     */
    Boolean importReportMetaData(String appcode, com.authine.cloudpivot.engine.api.model.report.ReportMetaDataModel reportMetaData, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> reportCodeList, boolean override, String userId);
}
