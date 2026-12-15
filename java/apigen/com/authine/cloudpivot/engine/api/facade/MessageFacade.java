// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 消息发送服务接口类
 * 
 * @author chenhao
 */
public interface MessageFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    void send(String instanceId, int limit, long timeout);
}
