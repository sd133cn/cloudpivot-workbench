// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * cloudpivot安全管理相关的接口服务，用户账号查询、客户端信息查询
 * 
 * @author longhai
 */
public interface SystemSecurityFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * Deprecated.
     * 
     * @param username 查询的用户名
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUsername(String username);
    /**
     * Deprecated.
     * 
     * @param param 用户名 或 手机号码
     * 
     * @return 用户信息
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUsernameOrMobile(String param);
    /**
     * Deprecated.
     * 
     * @param param 用户名/手机号
     * 
     * @return 用户信息模型
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getFirstUserByUsernameOrMobile(String param);
    /**
     * Deprecated.
     * 
     * @param param 用户名/手机号
     * @param corpId 组织id
     * 
     * @return 用户信息模型
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserByUsernameOrMobileAndCorpId(String param, String corpId);
    /**
     * Deprecated.
     * 
     * @param username 用户名
     * 
     * @return 加密后的密码
     */
    String getUserPassword(String username);
    /**
     * Deprecated.
     * 
     * @param sourceId 钉钉的unionID
     * 
     * @return 用户
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getUserBySourceId(String sourceId);
    /**
     * Deprecated.
     * 
     * @return 同步锁
     */
    java.util.concurrent.locks.Lock getDingtalkSyncLock();
    /**
     * Deprecated.
     * 
     * @param clientId 客户端ID
     * 
     * @return 客户端
     */
    com.authine.cloudpivot.engine.api.model.security.ClientModel getClientById(String clientId);
    /**
     * Deprecated.
     * 
     * @param clientId 客户端ID
     * @param clientSecret 客户端密钥
     * 
     * @return 客户端
     */
    com.authine.cloudpivot.engine.api.model.security.ClientModel getClientByIdAndSecret(String clientId, String clientSecret);
    /**
     * Deprecated.
     * 
     * @param clientModel 客户端模型
     */
    void addClient(com.authine.cloudpivot.engine.api.model.security.ClientModel clientModel);
    /**
     * Deprecated.
     * 
     * @param clientModel 客户端模型
     */
    void updateClient(com.authine.cloudpivot.engine.api.model.security.ClientModel clientModel);
    /**
     * Deprecated.
     * 
     * @param clientId 客户端id
     */
    void removeClient(String clientId);
    /**
     * Deprecated.
     * 
     * @param pageable 分页参数
     * @param clientId 客户端id
     * 
     * @return 客户端分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.security.ClientModel> getPage(org.springframework.data.domain.Pageable pageable, String clientId);
}
