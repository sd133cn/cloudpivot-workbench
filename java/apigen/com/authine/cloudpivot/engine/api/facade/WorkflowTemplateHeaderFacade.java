// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程基础信息服务接口
 * 
 * @author zhangjie
 */
public interface WorkflowTemplateHeaderFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据流程编码获取流程基础信息
     * 
     * @param workflowCode 流程编码
     * 
     * @return 流程基础信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel getByWorklfowCode(String workflowCode);
    /**
     * 根据短码获取流程基础信息
     * 
     * @param shortCode 短码
     * 
     * @return 流程基础信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel findByShortCode(String shortCode);
    /**
     * 根据模型编码获取流程基础信息
     * 
     * @param schemaCode 模型编码
     * @param published 是否发布
     * 
     * @return List 流程基础信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getListBySchemaCode(String schemaCode, Boolean published);
    /**
     * 删除流程基础信息
     * 
     * @param workflowCode 流程编码
     * 
     * @return Boolean
     */
    Boolean deleteByWorkflowCode(String workflowCode);
    /**
     * 更新流程基础信息
     * 
     * @param workflowTemplateHeaderModel 流程基础信息
     * 
     * @return 流程头信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel update(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel workflowTemplateHeaderModel);
    /**
     * 新增流程基础信息
     * 
     * @param workflowTemplateHeaderModel 流程基础信息
     * 
     * @return 流程基础信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel save(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel workflowTemplateHeaderModel);
    /**
     * 根据流程名称模糊查询流程信息
     * 
     * @param workflowName 流程名称
     * @param published 是否发布
     * @param language 语言 zh 中文 en 英文
     * 
     * @return List 流程基础信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getListByWorkflowName(String workflowName, Boolean published, String language);
    /**
     * 根据发布状态获取所有流程基础信息
     * 
     * 
     * @return List 流程基础信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel> getList(Boolean published);
    /**
     * 删除流程基础信息
     * 
     * @param workflowTemplateHeaderModel 流程基础信息
     */
    void delete(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTemplateHeaderModel workflowTemplateHeaderModel);
}
