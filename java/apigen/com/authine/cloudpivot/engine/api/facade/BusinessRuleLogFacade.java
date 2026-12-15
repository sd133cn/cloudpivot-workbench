// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务规则日志服务
 * 
 * @param schemaCode 模型编码
 * @param businessRuleCode 业务规则编码
 * @param businessRuleName 业务规则名称
 * @param flowInstanceId 实例ID
 * @param success 是否执行成功
 * @param startTime 开始时间
 * @param endTime 结束时间
 * @param originator 发起人
 * @param pageable 分页
 * 
 * @return 业务规则日志信息
 */
public interface BusinessRuleLogFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 查询业务规则日志列表
     * 
     * @param schemaCode 模型编码
     * @param businessRuleCode 业务规则编码
     * @param businessRuleName 业务规则名称
     * @param flowInstanceId 实例ID
     * @param success 是否执行成功
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param originator 发起人
     * @param pageable 分页
     * 
     * @return 业务规则日志信息
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel> getBusinessRuleLogList(String schemaCode, String businessRuleCode, String businessRuleName, String flowInstanceId, Boolean success, String startTime, String endTime, String originator, String businessObjectId, org.springframework.data.domain.Pageable pageable);
    /**
     * 查询日志表头
     * 
     * @param historyFowInstanceId 业务对象id
     * 
     * @return 业务规则日志信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel> listBusinessRuleLogHeader(String historyFowInstanceId);
    /**
     * 获取单条业务规则日志头
     * 
     * @param flowInstanceId 实例ID
     * 
     * @return 业务规则日志信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel getBusinessRuleLogHeader(String flowInstanceId);
    /**
     * 获取单条业务规则日志内容
     * 
     * @param flowInstanceId 实例ID
     * 
     * @return 业务规则日志内容信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogContentModel getBusinessRuleLogContent(String flowInstanceId);
    /**
     * 保存业务规则日志头
     * 
     * @param businessRuleLogHeader 业务规则日志信息
     */
    void saveBusinessRuleLogHeader(com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel businessRuleLogHeader);
    /**
     * 保存业务规则日志内容
     * 
     * @param businessRuleLogContent 业务规则日志内容信息
     */
    void saveBusinessRuleLogContent(com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogContentModel businessRuleLogContent);
    /**
     * 保存业务规则节点日志
     * 
     * @param businessRuleNodeLog 业务规则节点日志信息
     */
    void saveBusinessRuleNodeLog(com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleNodeLogModel businessRuleNodeLog);
    /**
     * 业务规则数据变更留痕
     * 
     * @param businessRuleDataTrace 业务规则数据变更
     */
    void saveBusinessRuleDataTrace(com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleDataTraceModel businessRuleDataTrace);
    /**
     * 查找业务规则节点日志
     * 
     * @param flowInstanceId 实例ID
     * 
     * @return 业务规则节点日志信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleNodeLogModel> findBusinessRuleNodeLog(String flowInstanceId);
    /**
     * 查找节点数据跟踪
     * 
     * @param nodeInstanceId 实例ID
     * 
     * @return 业务规则数据变更
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleDataTraceModel> findBusinessRuleDataTrace(String nodeInstanceId);
    /**
     * 异步存储业务规则日志
     * 
     * @param businessRuleLog 业务规则日志
     */
    void asyncSaveBusinessRuleLogM(com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogModel businessRuleLog);
    /**
     * 更新日志头信息
     * 
     * @param businessRuleLogHeader 业务规则日志
     */
    void updateBusinessRuleLogHeader(com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel businessRuleLogHeader);
    /**
     * 业务规则是否执行成功
     * 
     * @param historyFowInstanceId 业务对象id
     * 
     * @return 是否执行成功
     */
    Boolean executeBusinessRuleSucess(String historyFowInstanceId);
    /**
     * 批量更新
     * 
     * @param businessRuleLogHeaders 业务规则日志
     * 
     * @return 业务规则日志
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel> batchUpdate(java.util.List<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel> businessRuleLogHeaders);
}
