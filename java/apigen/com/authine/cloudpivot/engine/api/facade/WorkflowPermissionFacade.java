// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 流程发起权限服务接口
 * 
 * @author shild
 */
public interface WorkflowPermissionFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据流程编码查询流程发起权限列表
     * 
     * @param workflowCode 流程编码
     * 
     * @return List 流程发起权限列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel> getListByWorkflowCode(String workflowCode);
    /**
     * 查询所有流程发起权限表
     * 
     * @return List 流程发起权限列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel> getListPermission();
    /**
     * 保存流程发起权限
     * 
     * @param workflowPermissionModel 流程发起权限
     * 
     * @return 流程发起权限
     */
    com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel save(com.authine.cloudpivot.engine.api.model.workflow.WorkflowPermissionModel workflowPermissionModel);
}
