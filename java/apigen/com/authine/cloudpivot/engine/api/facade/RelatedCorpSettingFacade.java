// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 添加组织
 * 
 */
public interface RelatedCorpSettingFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 添加组织
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel add(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel model);
    /**
     * 更新组织信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel update(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel model);
    /**
     * 根据组织类型获取组织列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listAllByType(com.authine.cloudpivot.engine.enums.type.CorpRelatedType type);
    /**
     * 查询所有组织列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listAll();
    /**
     * 根据id获取组织信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getById(String id);
    /**
     * 删除组织
     * 
     */
    boolean deleteById(String id);
    /**
     * 删除组织
     * 
     */
    boolean delete(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel model);
    /**
     * 根据corpId获取组织信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getByCorpId(String corpId);
    /**
     * 根据corpId列表获取组织列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listByCorpIdList(java.util.List<String> corpIdList);
    /**
     * 根据组织类别获取组织列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> listByOrgType(com.authine.cloudpivot.engine.enums.type.OrgType type);
    /**
     * 获取主组织信息
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getMain();
    /**
     * 查询组织信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getByAgentId(Long agentId);
    /**
     * 注册增量地址
     * 
     */
    void registerCallBackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relatedCorpSettingModel);
    /**
     * 校验组织参数配置
     * 
     */
    java.util.List<String> validateRelatedCorpSetting(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relatedCorpSettingModel);
    /**
     * 创建群聊
     */
    String createChatGroup(String creatorId, java.util.List<String> memberIdList, String groupName);
    Object customizeIncProcess(String corpId, java.util.Map<String,String[]> requestParams, String body);
}
