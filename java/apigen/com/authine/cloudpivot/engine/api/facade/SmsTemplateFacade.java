// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 新增短信模板
 * 
 */
public interface SmsTemplateFacade {
    /**
     * 新增短信模板
     * 
     */
    com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel save(com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel smsTemplateModel);
    /**
     * 新增短信模板
     * 
     */
    com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel edit(com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel smsTemplateModel);
    /**
     * 获取所有短信模板
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel> findAllTemplate(org.springframework.data.domain.Pageable pageable);
    /**
     * 查询所有启用状态的模板
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel> findAll();
    /**
     * 通过id删除模板
     * 
     */
    void delete(String id);
    /**
     * 通过id获取模板信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel findById(String id);
    /**
     * 通过code查询模板
     * 
     */
    com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel findByCode(String code);
    /**
     * 通过类型查询模板
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel> findByType(com.authine.cloudpivot.engine.enums.type.SmsTemplateType type);
    /**
     * 查询模板数量
     */
    Long count();
    /**
     * 获取模板列表
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.im.SmsTemplateModel> getSmsTemplateList(Integer page, Integer size);
}
