// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务规则引用关系facade
 * 
 * @author yanjl
 */
public interface BizRuleQuoteFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 构建业务规则引用关系
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务规则引用关系信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.quote.BusinessRuleQuoteModel buildBizRuleQuoteModel(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 构建业务规则引用关系
     * 
     * @param businessRuleModel 业务规则信息
     * @param filterParam 过滤参数
     * 
     * @return 业务规则引用关系信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.quote.BusinessRuleQuoteModel buildBizRuleQuoteModel(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel, java.util.Map<String,String> filterParam);
    /**
     * 构建业务规则引用关系
     * 
     * @param businessRuleModel 业务规则信息
     * @param filterParam 过滤参数
     * @param deleteCheck 是否执行删除校验
     * 
     * @return 业务规则引用关系信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.quote.BusinessRuleQuoteModel buildBizRuleQuoteModel(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel, java.util.Map<String,String> filterParam, boolean deleteCheck);
    /**
     * 根据节点构建数据项引用关系
     * 
     * @param node 规则节点
     * @param currentBizSchema 模型信息
     * @param filterParam 过滤参数
     * @param deleteCheck 是否执行删除校验
     * 
     * @return 数据项引用关系信息
     */
    com.authine.cloudpivot.engine.api.model.bizrule.quote.BusinessRuleQuoteNodeModel buildBusinessRuleQuoteNodeModel(com.authine.cloudpivot.engine.api.model.bizrule.node.basenode.Node node, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel currentBizSchema, java.util.Map<String,String> filterParam, boolean deleteCheck);
    /**
     * 校验业务规则引用的数据项是否失效
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return true：引用失效；false：引用有效
     */
    boolean checkBusinessRuleModel(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 获取业务规则-引用数据项 schemaCode.bizpropertyCode ,(逗号)分割
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务规则节点引用数据项
     */
    String getQuotePropertyString(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
    /**
     * 获取业务规则节点-引用数据项 schemaCode.bizpropertyCode ,(逗号)分割
     * 
     * @param businessRuleModel 业务规则信息
     * 
     * @return 业务规则节点引用数据项信息
     */
    java.util.Map<String,java.util.List<String>> getQuoteProperty(com.authine.cloudpivot.engine.api.model.bizrule.BusinessRuleModel businessRuleModel);
}
