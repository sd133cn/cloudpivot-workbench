// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 钉钉调用相关：token，票据，钉钉用户等
 * 
 * @author harry
 */
public interface DingTalkFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据corpId获取钉钉 AccessToken
     * @throws com.taobao.api.ApiException
     */
    String getDingTalkAccessToken(String corpId) throws com.taobao.api.ApiException;
    /**
     * 通过 accessToken 获取钉钉签名需要的票据
     * 
     * @throws com.taobao.api.ApiException
     */
    String getJsapiTicket(String corpId, String accessToken) throws com.taobao.api.ApiException;
    /**
     * 根据钉钉扫码认证临时授权码查询钉钉用户
     * 
     * @throws com.taobao.api.ApiException
     */
    String getUserinfoByCode(String corpId, String tmpAuthCode) throws com.taobao.api.ApiException;
    /**
     * 获取钉钉用户
     * 
     * @param requestAuthCode 前端获取的钉钉 code
     * @param accessToken 钉钉申请的 token
     * @throws com.taobao.api.ApiException
     */
    String getUserId(String corpId, String requestAuthCode, String accessToken) throws com.taobao.api.ApiException;
    /**
     * 获取钉钉用户详细信息
     * 
     * @param userId 钉钉的用户id
     * @throws com.taobao.api.ApiException
     */
    String getUnionid(String accessToken, String userId, String corpId) throws com.taobao.api.ApiException;
    /**
     * 检验agentId
     * 
     * @param accessToken tokenId
     * @param agentId agentId
     * @throws com.taobao.api.ApiException
     */
    com.dingtalk.api.response.OapiMessageCorpconversationAsyncsendV2Response validateAgentId(String userId, String accessToken, String corpId, String agentId, String pcServerUrl, String mobileServerUrl) throws com.taobao.api.ApiException;
    /**
     * 检验corpId/corpSecret和appKey/appSecret
     * 
     * @param corpId 企业id
     * @param corpSecret 企业密钥
     * @param appKey 应用key
     * @param appSecret 应用密钥
     * 
     * @return OapiGettokenResponse
     * @throws com.taobao.api.ApiException
     */
    com.dingtalk.api.response.OapiGettokenResponse validateIdAndSecret(String corpId, String corpSecret, String appKey, String appSecret) throws com.taobao.api.ApiException;
    /**
     * 检验SeniorContactAuth
     * 
     * @throws com.taobao.api.ApiException
     */
    com.dingtalk.api.response.OapiAuthScopesResponse validateSeniorContactAuth(String accessToken, String corpId) throws com.taobao.api.ApiException;
    /**
     * 更新待办状态
     * 
     * @param workItemId 待办或已办id
     * @param state 业务定义的状态，具体有业务员实现
     * 
     * @return boolean
     */
    boolean updateStatus(String workItemId, String state);
    /**
     * 查询钉钉消息发送结果
     * 
     */
    com.dingtalk.api.response.OapiMessageCorpconversationGetsendresultResponse.AsyncSendResult getMessageResult(String taskId, com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel relatedCorpSetting);
    /**
     * 注册增量地址
     * 
     */
    boolean registerCallBackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel setting);
    /**
     * 获取增量地址
     * 
     */
    String getCallBackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel setting);
    /**
     * 更新增量地址
     * 
     */
    boolean updateCallBackUrl(com.authine.cloudpivot.engine.api.model.system.RelatedCorpSettingModel setting);
    /**
     * 校验WeChat回调地址
     * 
     */
    String checkWeChatCallbackUrl(String echostr, String msg_signature, String timestamp, String nonce, String corpId);
}
