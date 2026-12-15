// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程元数据接口
 * 
 * @author longhai
 */
public interface WorkflowMetadataFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 流程元数据导出
     * 
     * @param appcode 应用编码
     * 
     * @return 流程元数据
     */
    com.authine.cloudpivot.engine.api.model.workflow.ProcessTemplateMetadataModel exportWorkflowMetadata(String appcode);
    /**
     * 校验流程元数据 失败原因以异常消息抛出
     * 
     * @param appcode 应用编码
     * @param processTemplateMetadata 流程元数据
     * @param schemajson 流程schemajson
     * @param override 是否覆盖
     * 
     * @return 失败信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.WorkflowMsgModel> checkWorkflowMetadata(String appcode, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaMetadataModel dmMetadata, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeList, com.authine.cloudpivot.engine.api.model.workflow.ProcessTemplateMetadataModel processTemplateMetadata, String schemajson, java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> dependents, boolean override);
    /**
     * 流程模板元数据导入
     * 
     * @param appcode 应用编码
     * @param processTemplateMetadata 流程元数据
     * @param dmCodeModels 新旧模型编码
     * @param subCodeList 新旧子表模型编码
     * @param sheetCodeChangedMap 表单编码修改map
     * @param workflowCodeChangedMap 流程编码修改map
     * @param override 是否覆盖
     * 
     * @return 失败信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.WorkflowMsgModel> importWorkflowMetadata(String appcode, com.authine.cloudpivot.engine.api.model.workflow.ProcessTemplateMetadataModel processTemplateMetadata, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeModels, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> subCodeList, java.util.Map<String,java.util.Map<String,String>> sheetCodeChangedMap, java.util.Map<String,String> workflowCodeChangedMap, boolean override);
    void fastReplaceWorkflowMetadata(com.authine.cloudpivot.engine.api.model.workflow.ProcessTemplateMetadataEntity processTemplateMetadataEntity, com.authine.cloudpivot.engine.api.model.msg.AppDependentModel dependencies);
    /**
     * 校验参与者表达式
     * 
     * @param participles 表达式
     * 
     * @return boolean
     */
    boolean validateParticipantExpression(String participles);
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.MetadataDependent> getWorkflowMetadataDependent(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel> workflowPermissionModelList, java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowAdminModel> workflowAdminModelList);
    void replaceWorkflowMetadataDependent(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateModel workflowTemplateModel, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel> workflowPermissionModelList, java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowAdminModel> workflowAdminModelList, com.authine.cloudpivot.engine.api.model.msg.AppDependentModel dependencies);
}
