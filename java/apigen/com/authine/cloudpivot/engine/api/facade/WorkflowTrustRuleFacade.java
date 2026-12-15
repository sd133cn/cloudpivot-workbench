// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程委托服务接口
 * 
 * @author zhangjie
 */
public interface WorkflowTrustRuleFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 创建流程委托
     * 
     * @param workflowTrustRuleModel 流程委托信息
     * 
     * @return WorkflowTrustRuleModel 流程委托信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel createWorkflowTrust(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 更新流程委托
     * 
     * @param workflowTrustRuleModel 流程委托信息
     * 
     * @return WorkflowTrustRuleModel 流程委托信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel updateWorkflowTrust(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 删除流程委托
     * 
     * @param workflowTrustRuleId 流程委托ID
     */
    void deleteWorkflowTrust(String workflowTrustRuleId);
    /**
     * 根据ID查询流程委托
     * 
     * @param workflowTrustRuleId 流程委托ID
     * 
     * @return WorkflowTrustRuleModel 流程委托信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel getWorkflowTrust(String workflowTrustRuleId);
    /**
     * 查询流程委托
     * 
     * @param workflowTrustRuleModel 查询参数
     * @param pageable 分页信息
     * 
     * @return Page 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel> queryWorkflowTrust(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel, org.springframework.data.domain.Pageable pageable);
    /**
     * 查询流程委托重叠
     * 
     * @param workflowTrustRuleModel 查询参数
     * 
     * @return WorkflowTrustRuleModel 流程委托信息
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel getWorkflowTrustRangeOverlop(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 查询所有流程委托重叠
     * 
     * @param workflowTrustRuleModel 查询参数
     * 
     * @return List 流程委托列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel> getFullWorkflowTrustRangeOverlop(com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel workflowTrustRuleModel);
    /**
     * 根据委托ID查询委托信息
     * 
     * @param workflowTrustRuleId 流程委托ID
     * 
     * @return List 流程委托信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustModel> findByWorkflowTrustRuleId(String workflowTrustRuleId);
    /**
     * 根据受托人查询当前的委托发起流程的委托列表
     * 
     * @param trustee 受托人ID
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowTrustRuleModel> queryCurrentStartWorkflowTrustRuleByTrustee(String trustee);
}
