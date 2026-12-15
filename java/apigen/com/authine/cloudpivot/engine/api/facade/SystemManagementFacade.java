// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * cloudpivot引擎管理服务接口，提供系统管理相关的接口，比如：系统配置、权限管理、客户端配置管理的接口
 * 
 * @author longhai
 */
public interface SystemManagementFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * Deprecated.
     * 
     * @param corpId 组织id
     * 
     * @return true/false
     */
    boolean registerCallBackUrl(String corpId);
    /**
     * Deprecated.
     * 
     * @param relateSetting 第三方组织结构配置模型
     * 
     * @return true/false
     */
    boolean registerCallBackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relateSetting);
    /**
     * Deprecated.
     * 
     * @return String
     */
    String getCallBackUrl(String corpId);
    /**
     * Deprecated.
     * 
     * @param relateSetting 第三方组织结构配置模型
     * 
     * @return String
     */
    String getCallBackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relateSetting);
    /**
     * Deprecated.
     * 
     * @param corpId 组织id
     * 
     * @return true/false
     */
    boolean updateCallBackUrl(String corpId);
    /**
     * Deprecated.
     * 
     * @param relateSetting 第三方组织结构配置模型
     * 
     * @return true/false
     */
    boolean updateCallBackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relateSetting);
    /**
     * Deprecated.
     * 
     * @param settingCode 第三方组织结构配置模型
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel getSystemSettingBySettingCode(String settingCode);
    /**
     * Deprecated.
     * 
     * @param settingType 系统参数类型
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getSystemSettingsBySettingType(com.authine.cloudpivot.engine.enums.type.SettingType settingType);
    /**
     * Deprecated.
     * 
     * @param settingTypes 系统参数类型
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getSystemSettingsBySettingTypes(java.util.List<com.authine.cloudpivot.engine.enums.type.SettingType> settingTypes);
    /**
     * Deprecated.
     * 
     * @param model 系统参数
     * 
     * @return true/false
     */
    Boolean updateSystemSetting(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * Deprecated.
     * 
     * @param model 系统参数
     * 
     * @return 系统参数
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel addSystemSetting(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * Deprecated.
     * 
     * @param code 业务服务编码
     * @param methodName 业务方法编码
     * @param startTime 开始日志
     * @param endTime 结束日期
     * @param pageable 分页
     * 
     * @return 分页业务集成日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.BizServiceLogModel> queryBizServiceLog(String code, String methodName, String startTime, String endTime, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param schemaCode 模型编码
     * 
     * @return map集合
     */
    java.util.Map<String,String> getAppAndSchemaName(String schemaCode);
    /**
     * Deprecated.
     * 
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param type 登录类型
     * @param name 用户名
     * @param ipAddress IP地址
     * @param pageable 分页
     * 
     * @return 分页登录日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.LoginLogModel> queryLoginLog(String startTime, String endTime, com.authine.cloudpivot.engine.enums.type.LoginSourceType type, String name, String ipAddress, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param loginLog 登录日志
     * 
     * @return 登录日志
     */
    com.authine.cloudpivot.engine.api.model.system.LoginLogModel addLoginLog(com.authine.cloudpivot.engine.api.model.system.LoginLogModel loginLog);
    /**
     * Deprecated.
     * 
     * @param workflowCode 流程编码
     * @param workflowInstanceName 流程实例名称
     * @param originator 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageable 分页信息
     * 
     * @return 分页异常日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel> queryWorkflowExceptionLog(String workflowCode, String workflowInstanceName, String originator, String startTime, String endTime, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param workflowInstanceId 流程id
     * 
     * @return 异常日志视图列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogModel> queryWorkflowExceptionLogByWfInstanceId(String workflowInstanceId);
    /**
     * Deprecated.
     * 
     * @param workflowExceptionLogId 异常日志id
     * 
     * @return 异常详细信息
     */
    com.authine.cloudpivot.engine.api.model.runtime.WorkflowExceptionLogDetailModel getWorkflowExceptionLog(String workflowExceptionLogId);
    /**
     * Deprecated.
     * 
     * @param userId 用户id
     * @param pageType 页面类型
     * 
     * @return 新手引导
     */
    com.authine.cloudpivot.engine.api.model.system.UserGuideModel getUserGuide(String userId, com.authine.cloudpivot.engine.enums.type.PageType pageType);
    /**
     * Deprecated.
     * 
     * @param userGuideModel 新手引导模型
     * 
     * @return 新手引导
     */
    com.authine.cloudpivot.engine.api.model.system.UserGuideModel updateUserGuide(com.authine.cloudpivot.engine.api.model.system.UserGuideModel userGuideModel);
    /**
     * Deprecated.
     * 
     * @return pong
     */
    String ping();
    /**
     * Deprecated.
     * 
     * @return pong
     */
    String getDataSourceInfo();
    /**
     * Deprecated.
     * 
     * @param schemaCode 模型编码
     * @param ruleName 数据规则名称
     * @param startTime 开始日志
     * @param endTime 结束日期
     * @param pageable 分页
     * 
     * @return 分页数据规则日志列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.BizRuleLogModel> queryBizRuleLog(String schemaCode, String ruleName, String startTime, String endTime, Boolean isSuccess, org.springframework.data.domain.PageRequest pageable);
    /**
     * Deprecated.
     * 
     * @param id 日志表主键
     * 
     * @return 数据规则日志
     */
    com.authine.cloudpivot.engine.api.model.system.BizRuleLogModel getBizRuleLogDetail(String id);
    /**
     * Deprecated.
     * 
     * @param relatedCorpSettingModel 第三方组织结构配置
     * 
     * @return 第三方组织结构配置
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel addRelatedCorpSetting(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relatedCorpSettingModel);
    /**
     * Deprecated.
     * 
     * @param relatedCorpSettingModel 第三方组织结构配置
     * 
     * @return true/false
     */
    Boolean updateRelatedCorpSetting(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relatedCorpSettingModel);
    /**
     * Deprecated.
     * 
     * @param type 企业类型
     * 
     * @return 第三方组织结构配置列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> getAllRelatedCorpSettingModelByType(com.authine.cloudpivot.engine.enums.type.CorpRelatedType type);
    /**
     * Deprecated.
     * 
     * @return 第三方组织结构配置列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> getAllRelatedCorpSettingModel();
    /**
     * Deprecated.
     * 
     * @param id 第三方组织结构配置id
     * 
     * @return 第三方组织结构配置列表
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingModel(String id);
    /**
     * Deprecated.
     * 
     * @param id 第三方组织结构配置id
     * 
     * @return true/false
     */
    boolean deleteRelatedCorpSettingModel(String id);
    /**
     * Deprecated.
     * 
     * @param source 第三方组织结构配置
     * 
     * @return true/false
     */
    boolean deleteRelatedCorpSettingModel(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel source);
    /**
     * Deprecated.
     * 
     * @param corpId 组织id
     * 
     * @return 第三方组织结构配置
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingModelByCorpId(String corpId);
    /**
     * Deprecated.
     * 
     * @param corpIds 组织id
     * 
     * @return 第三方组织结构配置列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> getRelatedCorpSettingModelByCorpIdIn(java.util.List<String> corpIds);
    /**
     * Deprecated.
     * 
     * @param type 企业类型
     * 
     * @return 第三方组织结构配置列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> getAllRelatedCorpSettingModelByOrgType(com.authine.cloudpivot.engine.enums.type.OrgType type);
    /**
     * Deprecated.
     * 
     * @param model 同步操作日志
     * @param pageable 分页参数
     * 
     * @return 同步操作日志分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel> querySynchronLog(com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel model, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param id 同步操作日志主键
     * 
     * @return 同步操作日志
     */
    com.authine.cloudpivot.engine.api.model.organization.SynchroLogModel getSynchronLogDetail(String id);
    /**
     * Deprecated.
     * 
     * @param logId 主键id
     * @param userId 用户id
     * 
     * @return true/false
     */
    Boolean fixSynchronLog(String logId, String userId);
    /**
     * Deprecated.
     * 
     * @param schemaCode 模型编码
     * @param businessRuleCode 业务规则编码
     * @param businessRuleName 业务规则名称
     * @param flowInstanceId 流程id
     * @param success 是否成功
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param originator 发起人
     * @param pageable 分页参数
     * 
     * @return 业务规则日志
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogHeaderModel> getBusinessRuleLogList(String schemaCode, String businessRuleCode, String businessRuleName, String flowInstanceId, Boolean success, String startTime, String endTime, String originator, org.springframework.data.domain.Pageable pageable);
    /**
     * Deprecated.
     * 
     * @param flowInstanceId 流程id
     * 
     * @return 业务规则日志
     */
    com.authine.cloudpivot.engine.api.model.bizrule.log.BusinessRuleLogModel getBusinessRuleLog(String flowInstanceId);
    /**
     * Deprecated.
     * 
     * @param flowInstanceId 流程id
     * @param userId 用户id
     * 
     * @return 对象
     */
    Object retryBusinessRule(String flowInstanceId, String userId);
    /**
     * Deprecated.
     * 
     * @return 文件服务类型
     */
    com.authine.cloudpivot.engine.enums.type.FileUploadType getFileStorageType();
    /**
     * Deprecated.
     * 
     * @param corpId 组织id
     * 
     * @return 第三方组织结构配置
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingByCorpId(String corpId);
    /**
     * Deprecated.
     * 
     * @return 第三方组织结构配置列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel> getAllRelatedCorpSettingList();
    /**
     * Deprecated.
     * 
     * @return 第三方组织结构配置
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getMainRelatedCorpSetting();
    /**
     * Deprecated.
     * 
     * @param rlatedId 关联组织id
     * 
     * @return 第三方组织结构配置
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingById(String rlatedId);
    /**
     * Deprecated.
     * 
     * @param agentId 机构id
     * 
     * @return 第三方组织结构配置
     */
    com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel getRelatedCorpSettingByAgentId(Long agentId);
    /**
     * Deprecated.
     * 
     * @param settingCode 系统设置编码
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel findBySettingCode(String settingCode);
    /**
     * Deprecated.
     * 
     * @param settingType 系统参数类型
     * 
     * @return 系统参数列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getListBySettingTypes(java.util.List<com.authine.cloudpivot.engine.enums.type.SettingType> settingType);
    /**
     * Deprecated.
     * 
     * @param settingType 系统参数类型
     * 
     * @return 系统参数列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getListBySettingType(com.authine.cloudpivot.engine.enums.type.SettingType settingType);
    /**
     * Deprecated.
     * 
     * @param model 系统参数模型
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel save(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * Deprecated.
     * 
     * @param model 系统参数模型
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel update(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * Deprecated.
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> getAllNotifySetting();
    /**
     * Deprecated.
     * 
     * @param type 渠道
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> getNotifySettingByChannelType(com.authine.cloudpivot.engine.enums.type.IMMessageChannelType type);
    /**
     * Deprecated.
     * 
     * @param settings 保存的设置信息
     * @param override 是否覆盖模式， 如果为true ,则删除原来的所有信息，新增新的信息
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> saveSystemNotifySetting(java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> settings, boolean override);
    /**
     * Deprecated.
     * 
     * @return {key: "", index: ""}
     */
    java.util.Map<String,String> getRsaKey();
    /**
     * Deprecated.
     * 
     * @param themeSetting 主题设置模型
     * 
     * @return true/false
     */
    Boolean editTheme(java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> themeSetting);
    /**
     * Deprecated.
     * 
     * @param admin 是否管理员
     * 
     * @return 集合
     */
    java.util.Map<String,String> getDingTalkIntegration(Boolean admin);
    /**
     * Deprecated.
     * 
     * @param appKey appKey
     * @param appSecret appSecret
     * @param agentId agentId
     * @param pcServerUrl pc端登录地址
     * @param synRedirectUri 同步回调地址
     * @param mobileServerUrl 移动端登录地址
     * 
     * @return true/false
     */
    Boolean saveDingTalkIntegration(String appKey, String appSecret, String agentId, String pcServerUrl, String synRedirectUri, String mobileServerUrl);
    /**
     * Deprecated.
     * 
     * @param synRedirectUri 同步回调地址
     */
    void saveSynRedirectUri(String synRedirectUri);
    /**
     * Deprecated.
     * 
     * @param admin 是否管理员
     * 
     * @return 集合
     */
    java.util.Map<String,String> getPortalConfig(Boolean admin);
    /**
     * Deprecated.
     * 
     * @param corpId 组织id
     * @param corpSecret secret
     * @param scanAppId 扫描登录id
     * @param scanAppSecret 扫码登录secret
     * @param redirectUri 回调地址
     * @param ssoServerUrl ssoServerUrl
     * @param adminServerUrl adminServerUrl
     * 
     * @return true/false
     */
    Boolean savePortalConfig(String corpId, String corpSecret, String scanAppId, String scanAppSecret, String redirectUri, String ssoServerUrl, String adminServerUrl);
    /**
     * Deprecated.
     * 
     * @param isOpen 是否爱妻
     * @param idocvServiceUrl 在线预览接口地址
     */
    void saveIdocvConfig(String isOpen, String idocvServiceUrl);
    /**
     * Deprecated.
     * 
     * @param host 地址
     * @param port 端口
     * @param username 账号
     * @param password 密码
     * @param charset 编码
     * @param from 来源
     * @param enableSsl 协议
     */
    void saveEmailConf(String host, String port, String username, String password, String charset, String from, Boolean enableSsl);
    /**
     * Deprecated.
     * 
     * @param notifyConfigModel 消息推送设置类
     */
    void saveNotifySetting(com.authine.cloudpivot.engine.api.model.system.NotifyConfigModel notifyConfigModel);
    /**
     * Deprecated.
     * 
     * @return NotifyConfigModel
     */
    com.authine.cloudpivot.engine.api.model.system.NotifyConfigModel getNotifySetting();
    /**
     * Deprecated.
     * 
     * @param todoSwitch 代办开关
     * @param urgeSwitch 催办开关
     */
    void updateSmsSetting(String todoSwitch, String urgeSwitch);
    /**
     * Deprecated.
     * 
     * @param enable 是否有效
     */
    void setSynHomeSchollEnable(Boolean enable);
    /**
     * Deprecated.
     * 
     * @return map集合
     */
    java.util.Map<String,String> getSynRedirectUri();
    /**
     * Deprecated.
     * 
     * @return 文件服务配置模型
     */
    com.authine.cloudpivot.engine.api.model.system.FileUploadModel getOssConfig();
}
