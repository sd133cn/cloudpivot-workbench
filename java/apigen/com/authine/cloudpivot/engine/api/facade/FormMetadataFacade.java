// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 表单元数据服务类
 * 
 * @param appcode 应用编码
 * 
 * @return 表单元数据信息
 */
public interface FormMetadataFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 导出
     * 
     * @param appcode 应用编码
     * 
     * @return 表单元数据信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormMetadataModel exportFormMetadata(String appcode);
    /**
     * 失败原因以异常消息抛出
     * 
     * @param appcode 应用编码
     * @param bizSchemaMetadata 模型元数据信息
     * @param bizFormMetadata 表单元数据信息
     * @param schemaJson 模型json信息
     * @param dmCodeList 新旧编码信息
     * @param subCodeList 子表新旧编码信息
     * @param override 是否覆盖
     * 
     * @return 表单信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.FormMsgModel> checkFormMetadata(String appcode, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaMetadataModel bizSchemaMetadata, com.authine.cloudpivot.engine.api.model.bizform.BizFormMetadataModel bizFormMetadata, String schemaJson, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> subCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> dependents, boolean override);
    /**
     * 导入
     * 
     * @param appcode 应用编码
     * @param bizSchemaMetadata 模型元数据信息
     * @param bizFormMetadata 表单元数据信息
     * @param dmCodeList 新旧编码信息
     * @param subCodeList 子表新旧编码信息
     * @param sheetCodeChangedMap 表单编码变化信息
     * @param override 是否覆盖
     * 
     * @return 导入成功
     */
    boolean importFormMetadata(String appcode, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaMetadataModel bizSchemaMetadata, com.authine.cloudpivot.engine.api.model.bizform.BizFormMetadataModel bizFormMetadata, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> subCodeList, java.util.Map<String,java.util.Map<String,String>> sheetCodeChangedMap, boolean override);
    /**
     * 依赖->暂时无法定义依赖结构，BizFormMetadataModel
     * 
     * @param appcode 应用编码
     * 
     * @return 表单元数据信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormMetadataModel dependentOnFormMetadata(String appcode);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> getFormMetaDataDependents(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel);
    void replaceFormMetadata(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, com.authine.cloudpivot.engine.api.model.msg.AppDependentModel dependencies);
}
