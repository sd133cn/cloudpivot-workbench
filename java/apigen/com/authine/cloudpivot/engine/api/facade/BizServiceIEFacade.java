// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务集成服务导出
 * 
 * @param serviceCodes 集成服务编码列表
 * 
 * @return 集成服务导出模型
 */
public interface BizServiceIEFacade {
    /**
     * 业务集成服务导出
     * 
     * @param serviceCodes 集成服务编码列表
     * 
     * @return 集成服务导出模型
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceIEModel bizServicesExport(java.util.List<String> serviceCodes);
    /**
     * 业务集成服务导入检查
     * 
     * @param bizServiceIEModel 集成服务导出模型
     * @param overWrite 是否覆盖导入
     * 
     * @return 导入导出消息详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceIEMsgModel bizServiceCheck(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceIEModel bizServiceIEModel, boolean overWrite);
    /**
     * 业务集成服务导入
     * 
     * @param bizServiceIEModel 业务集成服务导入模型
     * @param overWrite 是否覆盖导入
     * 
     * @return 导入导出消息详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceIEMsgModel bizServicesImport(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceIEModel bizServiceIEModel, boolean overWrite);
    /**
     * 业务集成从zip中读取信息
     * 
     * @param map ,file
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceIEModel readZipFile(java.util.Map<String,Object> map, java.io.File file);
}
