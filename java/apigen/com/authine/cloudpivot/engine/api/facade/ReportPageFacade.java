// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 根据报表编码获取报表页面信息
 * 
 * @author harry
 */
public interface ReportPageFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据报表编码获取报表页面信息
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportPageModel> getListByCode(String code);
    /**
     * 根据报表编码批量查询获取报表页面信息
     * 
     * @param codes 报表编码
     * 
     * @return ReportPageModels
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.report.ReportPageModel> listByCodes(java.util.List<String> codes);
    /**
     * 保存报表
     * 
     */
    com.authine.cloudpivot.engine.api.model.report.ReportPageModel save(com.authine.cloudpivot.engine.api.model.report.ReportPageModel model);
    /**
     * 更新报表
     * 
     */
    com.authine.cloudpivot.engine.api.model.report.ReportPageModel update(com.authine.cloudpivot.engine.api.model.report.ReportPageModel model);
    /**
     * 删除报表
     * 
     */
    void delete(com.authine.cloudpivot.engine.api.model.report.ReportPageModel model);
    com.authine.cloudpivot.engine.api.model.report.ReportPageModel getReportPageByCode(String reportPageCode);
}
