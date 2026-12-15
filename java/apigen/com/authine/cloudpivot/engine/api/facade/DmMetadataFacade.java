// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 导出
 * 
 */
public interface DmMetadataFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 导出
     * 
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaMetadataModel exportDmMetadata(String appcode);
    /**
     * 校验，失败原因以异常消息抛出
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.DmMsgModel> checkDmMetadata(String appcode, com.authine.cloudpivot.engine.api.model.permission.AppPackagePermissionModel appPermissions, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaMetadataModel bizSchemaMetadata, String schemajson, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> subCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> dependents, boolean override, boolean overrideAppPermission);
    /**
     * 导入
     * 
     */
    boolean importDmMetadata(String appcode, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaMetadataModel bizSchemaMetadata, String schemajson, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> subCodeList, java.util.Map<String,String> groupIdMapping, java.util.Map<String,String> workflowCodeChangedMap, java.util.Map<String,java.util.Map<String,String>> sheetCodeChangedMap, boolean override, boolean overrideAppPermission);
    /**
     * 获取依赖->暂时无法定义依赖结构，先用BizSchemaMetadataModel
     * 
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaMetadataModel dependentOnDmMetadata(String appcode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> getDmMetadataDependent(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> businessRuleList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> bizDataRuleList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> bizButtonModelList);
    void replaceDmMetadataDependents(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel> businessRuleList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizDataRuleModel> bizDataRuleList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> bizButtonModelList, java.util.List<com.authine.cloudpivot.engine.api.model.permission.AppFunctionPermissionModel> appFunctionPermissionModels, com.authine.cloudpivot.engine.api.model.msg.AppDependentModel dependencies);
}
