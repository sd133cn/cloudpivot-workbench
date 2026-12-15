// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务规则运行服务类
 * 
 * @param schemaCode 模型编码
 * @param bizObject 业务对象
 * 
 * @return 业务规则返回结果
 */
public interface FlowRuntimeFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 流程生效执行业务规则
     * 
     * @param schemaCode 模型编码
     * @param bizObject 业务对象
     * 
     * @return 业务规则返回结果
     */
    Object startBusinessRuleFlowForFlowAvailable(String schemaCode, com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject);
    /**
     * 流程作废执行业务规则
     * 
     * @param schemaCode 模型编码
     * @param bizObject 业务对象
     * 
     * @return 业务规则返回结果
     */
    Object startBusinessRuleFlowForCancel(String schemaCode, com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject);
    /**
     * 重试业务规则
     * 
     * @param flowInstanceId 实例ID
     * 
     * @return 业务规则日志
     */
    com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel retryBusinessRule(String flowInstanceId, String originator);
}
