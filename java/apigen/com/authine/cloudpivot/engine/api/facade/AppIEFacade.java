// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 应用导入导出服务接口
 * 
 * @author luoee
 */
public interface AppIEFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据应用编码导出应用
     * 
     * @param appCode 应用编码
     */
    com.authine.cloudpivot.engine.api.model.application.AppIEModel appExport(String appCode);
    /**
     * 应用校验
     * 
     * @param appCode 应用编码
     * @param appIE 应用元数据
     * @param override 是否覆盖
     * @param overrideAppPermission 是否覆盖应用权限
     */
    com.authine.cloudpivot.engine.api.model.msg.AppIEMsgModel appCheck(String appCode, com.authine.cloudpivot.engine.api.model.application.AppIEModel appIE, boolean override, boolean overrideAppPermission);
    /**
     * 应用导入
     * 
     * @param appCode 应用编码
     * @param appIE 应用元数据
     * @param override 是否覆盖
     * @param overrideAppPermission 是否覆盖应用权限
     */
    boolean appImport(String appCode, com.authine.cloudpivot.engine.api.model.application.AppIEModel appIE, boolean override, boolean overrideAppPermission);
    /**
     * 应用依赖
     * 
     * @param appCode 应用编码
     */
    Object appDependentOn(String appCode);
    /**
     * 获取应用导出文件路径
     * 
     * @param appCode 应用编码
     * 
     * @return 文件路径
     */
    String generateAppExportFilePath(String appCode);
    /**
     * 应用导入元数据校验
     * 
     * @param appCheckParamModel 应用导入校验模型
     * 
     * @return 应用导入提示信息
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    com.authine.cloudpivot.engine.api.model.msg.AppIEMsgModel appMetaDataCheck(com.authine.cloudpivot.app.integration.api.model.AppCheckParamModel appCheckParamModel) throws Exception;
    /**
     * 应用元数据导入
     * 
     * @param appCheckParamModel 应用导入校验模型
     * 
     * @return 成功标识
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception - 异常
     */
    boolean appMetaDataImport(com.authine.cloudpivot.app.integration.api.model.AppCheckParamModel appCheckParamModel, com.authine.cloudpivot.engine.api.model.application.AppIEModel appIEModel) throws Exception;
    /**
     * 在指定的basePath路径下根据appcode生成导出文件
     * 
     */
    boolean generateAppExportFilePathByBasePath(String appCode, String basePath);
    /**
     * 下载表单附件
     * 
     * @param bizSheets 表单
     * @param filePath 文件路径
     * @param formFileNameRefIdMap 文件名和refId对应关系
     */
    void downloadFormFile(java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> bizSheets, String filePath, java.util.Map<String,String> formFileNameRefIdMap);
    /**
     * 解析应用zip文件
     * 
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    com.authine.cloudpivot.engine.api.model.application.AppIEModel parseAppZipFile(java.io.File file) throws Exception;
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> getAppDataDependent(String appCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.AppMsgModel> checkAppDataDependent(String appCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> getSchemaDataDependent(String schemaCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.DmMsgModel> checkSchemaDataDependent(String schemaCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> getFormDataDependent(String schemaCode, String formCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.FormMsgModel> checkFormDataDependent(String schemaCode, String formCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> getWorkflowDataDependent(String schemaCode, String workflowCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.WorkflowMsgModel> checkWorkflowDataDependent(String schemaCode, String workflowCode);
}
