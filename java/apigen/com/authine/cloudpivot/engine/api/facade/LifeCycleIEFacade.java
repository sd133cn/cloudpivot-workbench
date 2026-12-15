// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 应用生命周期导入导出服务接口
 * 
 * @author luoee
 */
public interface LifeCycleIEFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 获取应用导出文件路径
     * 
     * @return 文件路径
     */
    String generateAppLifeCycleExportFilePath(com.authine.cloudpivot.app.integration.api.model.LifeCycleExportParamModel exportParamModel);
    /**
     * 整套应用数据导入
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception - 异常
     */
    com.authine.cloudpivot.engine.api.model.msg.LifeCycleIEReturnModel lifeCycleImport() throws Exception;
}
