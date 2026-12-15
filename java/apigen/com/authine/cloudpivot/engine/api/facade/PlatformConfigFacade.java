// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 查询系统参数
 * 
 * @param settingCode 第三方组织结构配置模型
 * 
 * @return 系统参数模型
 */
public interface PlatformConfigFacade {
    /**
     * 查询系统参数
     * 
     * @param settingCode 第三方组织结构配置模型
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel getSystemSettingBySettingCode(String settingCode);
    /**
     * 根据类型查询系统参数
     * 
     * @param settingType 系统参数类型
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getSystemSettingsBySettingType(com.authine.cloudpivot.engine.enums.type.SettingType settingType);
    /**
     * 批量获取系统配置信息
     * 
     * @param settingTypes 系统参数类型
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getSystemSettingsBySettingTypes(java.util.List<com.authine.cloudpivot.engine.enums.type.SettingType> settingTypes);
    /**
     * 更新系统参数
     * 
     * @param model 系统参数
     * 
     * @return true/false
     */
    Boolean updateSystemSetting(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * 新增系统参数
     * 
     * @param model 系统参数
     * 
     * @return 系统参数
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel addSystemSetting(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * 根据code查询系统配置
     * 
     * @param settingCode 系统设置编码
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel findBySettingCode(String settingCode);
    /**
     * 根据类型查询系统配置
     * 
     * @param settingType 系统参数类型
     * 
     * @return 系统参数列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getListBySettingTypes(java.util.List<com.authine.cloudpivot.engine.enums.type.SettingType> settingType);
    /**
     * 根据类型查询系统配置
     * 
     * @param settingType 系统参数类型
     * 
     * @return 系统参数列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> getListBySettingType(com.authine.cloudpivot.engine.enums.type.SettingType settingType);
    /**
     * 保存系统设置
     * 
     * @param model 系统参数模型
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel save(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * 更新系统配置
     * 
     * @param model 系统参数模型
     * 
     * @return 系统参数模型
     */
    com.authine.cloudpivot.engine.api.model.system.SystemSettingModel update(com.authine.cloudpivot.engine.api.model.system.SystemSettingModel model);
    /**
     * 保存消息推送设置信息
     * 
     * @param notifyConfigModel 消息推送设置类
     */
    void saveNotifySetting(com.authine.cloudpivot.engine.api.model.system.NotifyConfigModel notifyConfigModel);
    /**
     * 保存的设置信息
     * 
     * @param settings 保存的设置信息
     * @param override 是否覆盖模式， 如果为true ,则删除原来的所有信息，新增新的信息
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> saveSystemNotifySetting(java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> settings, boolean override);
    /**
     * 查询消息推送设置信息
     * 
     * @return NotifyConfigModel
     */
    com.authine.cloudpivot.engine.api.model.system.NotifyConfigModel getNotifySetting();
    /**
     * 查询所有消息推送设置信息
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> getAllNotifySetting();
    /**
     * 根据组织允许发送消息类型查询配置
     * 
     * @param type 渠道
     * 
     * @return 系统参数模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemNotifySettingModel> getNotifySettingByChannelType(com.authine.cloudpivot.engine.enums.type.IMMessageChannelType type);
    /**
     * 新增、编辑主题设置
     * 
     * @param themeSetting 主题设置模型
     * 
     * @return true/false
     */
    Boolean editTheme(java.util.List<com.authine.cloudpivot.engine.api.model.system.SystemSettingModel> themeSetting);
    /**
     * 加载钉钉集成
     * 
     * @param admin 是否管理员
     * 
     * @return 集合
     */
    java.util.Map<String,String> getDingTalkIntegration(Boolean admin);
    /**
     * 保存钉钉集成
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
     * 保存增量同步的回调地址
     * 
     * @param synRedirectUri 同步回调地址
     */
    void saveSynRedirectUri(String synRedirectUri);
    /**
     * 加载门户访问配置
     * 
     * @param admin 是否管理员
     * 
     * @return 集合
     */
    java.util.Map<String,String> getPortalConfig(Boolean admin);
    /**
     * 保存门户访问配置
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
     * 保存在线预览配置参数
     * 
     * @param isOpen 是否爱妻
     * @param idocvServiceUrl 在线预览接口地址
     */
    void saveIdocvConfig(String isOpen, String idocvServiceUrl);
    /**
     * 保存邮件配置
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
     * 更新短信开关设置信息
     * 
     * @param todoSwitch 代办开关
     * @param urgeSwitch 催办开关
     */
    void updateSmsSetting(String todoSwitch, String urgeSwitch);
    /**
     * 配置家校通讯录是否有效
     * 
     * @param enable 是否有效
     */
    void setSynHomeSchollEnable(Boolean enable);
    /**
     * 加载增量同步的回调地址
     * 
     * @return map集合
     */
    java.util.Map<String,String> getSynRedirectUri();
    /**
     * 获取文件服务配置
     * 
     * @return 文件服务配置模型
     */
    com.authine.cloudpivot.engine.api.model.system.FileUploadModel getOssConfig();
    /**
     * 新增客户端
     * 
     * @param clientModel 客户端模型
     */
    void addClient(com.authine.cloudpivot.engine.api.model.security.ClientModel clientModel);
    /**
     * 更新客户端
     * 
     * @param clientModel 客户端模型
     */
    void updateClient(com.authine.cloudpivot.engine.api.model.security.ClientModel clientModel);
    /**
     * 删除客户端
     * 
     * @param clientId 客户端id
     */
    void removeClient(String clientId);
    /**
     * 获取客户端列表
     * 
     * @param pageable 分页参数
     * @param clientId 客户端id
     * 
     * @return 客户端分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.security.ClientModel> getPage(org.springframework.data.domain.Pageable pageable, String clientId);
    /**
     * 根据客户端ID查询客户端信息
     * 
     * @param clientId 客户端ID
     * 
     * @return 客户端
     */
    com.authine.cloudpivot.engine.api.model.security.ClientModel getClientById(String clientId);
    /**
     * 根据客户端ID和认证证书查询客户端信息
     * 
     * @param clientId 客户端ID
     * @param clientSecret 客户端密钥
     * 
     * @return 客户端
     */
    com.authine.cloudpivot.engine.api.model.security.ClientModel getClientByIdAndSecret(String clientId, String clientSecret);
    /**
     * 添加、编辑系统设置
     * 
     * @param params key/value形式参数
     * @param settingType 设置类型
     */
    Boolean editSystemSetting(java.util.Map<String,Object> params, com.authine.cloudpivot.engine.enums.type.SettingType settingType);
    /**
     * 获取上传文件配置
     * 
     * @return 上传文件设置
     */
    com.authine.cloudpivot.engine.api.model.system.FileUploadSettingModel getUploadSetting();
    /**
     * 设置上传文件配置
     * 
     * @param settingModel 配置信息
     */
    void setUploadSetting(com.authine.cloudpivot.engine.api.model.system.FileUploadSettingModel settingModel);
}
