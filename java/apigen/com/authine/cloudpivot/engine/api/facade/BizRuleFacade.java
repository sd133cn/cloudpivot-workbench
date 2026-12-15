// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 数据规则服务类
 * 
 * @param bizRule 数据规则
 * 
 * @return 数据规则
 */
public interface BizRuleFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * Deprecated.
     * 
     * @param bizRule 数据规则
     * 
     * @return 数据规则
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRule);
    /**
     * Deprecated.
     * 
     * @param bizRule 数据规则
     * 
     * @return 数据规则
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel update(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRule);
    /**
     * Deprecated.
     * 
     * @param bizRule 数据规则
     */
    void delete(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRule);
    /**
     * Deprecated.
     * 
     * @param sourceSchemaCode 源模型编码
     * 
     * @return 数据规则列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel> getRuleList(String sourceSchemaCode);
    /**
     * Deprecated.
     * 
     * @param id 数据规则ID
     * @param enable 是否启用
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel setRuleEnable(String id, Boolean enable);
    /**
     * Deprecated.
     * 
     * @param message 规则消息
     * @param ruleTriggerConditionType 数据规则--触发条件类型
     */
    void execRule(com.authine.cloudpivot.engine.service.runtime.mq.common.message.RuleMessage message, com.authine.cloudpivot.engine.enums.type.RuleTriggerConditionType ruleTriggerConditionType);
    /**
     * Deprecated.
     * 
     * @param message 规则消息
     * @param bizObject 业务对象
     * @param bizData 业务数据
     * @param bizRule 数据规则
     * @param bizRuleLogModel 数据规则日志
     */
    void execRuleTxNew(com.authine.cloudpivot.engine.service.runtime.mq.common.message.RuleMessage message, com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, java.util.Map<String,Object> bizData, com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRule, com.authine.cloudpivot.engine.api.model.system.BizRuleLogModel bizRuleLogModel);
    /**
     * Deprecated.
     * 
     * @param bizRule 数据规则
     * 
     * @return 是否死循环
     */
    Boolean checkRuleIsLoop(com.authine.cloudpivot.engine.api.model.bizmodel.BizRuleModel bizRule);
    /**
     * Deprecated.
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param param 参数
     * @param pageable 分页
     * @param effect ..
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.BizRuleLogModel> queryTriggerLog(String startTime, String endTime, java.util.Map<String,String> param, Boolean isSuccess, org.springframework.data.domain.PageRequest pageable, Boolean effect);
    /**
     * Deprecated.
     * 
     * @param id 触发ID
     * 
     * @return 数据规则日志信息
     */
    com.authine.cloudpivot.engine.api.model.system.BizRuleLogModel getTrigger(String id);
    /**
     * Deprecated.
     * 
     * @param triggerId 触发ID
     * 
     * @return 数据规则影响数据信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.BizRuleEffectModel> getEffectByTriggerId(String triggerId);
    /**
     * Deprecated.
     * 
     * @param triggerSchemaCode 触发模型编码
     * 
     * @return 有效规则数量
     */
    Long setTriggerSchemaCodeRuleNumToCache(String triggerSchemaCode);
    /**
     * Deprecated.
     * 
     * @param triggerSchemaCode 触发模型编码
     * 
     * @return 有效规则数量
     */
    Long getTriggerSchemaCodeRuleNumFromCache(String triggerSchemaCode);
}
