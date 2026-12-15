// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 引擎事件订阅服务接口类
 * 
 * @author wukui
 */
public interface EventFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * Deprecated.
     */
    String test(String clientId, java.util.Map<String,Object> params);
    /**
     * 订阅实体类事件
     * 
     * @param clientId 客户端id
     * @param eventTarget 事件对象
     * @param eventType 事件类型1.新增 2.更新 3.删除
     * @param callback 回调地址
     * @param options 扩展参数
     */
    void subscribeEvent(String clientId, String eventTarget, int eventType, String callback, java.util.Map<String,Object> options);
    /**
     * 订阅所有的表单事件
     * 
     * @param clientId 客户端id
     * @param eventType 事件类型1.新增 2.更新 3.删除
     * @param callback 回调地址
     * @param options 扩展参数
     */
    void subscribeBizObjectEvent(String clientId, int eventType, String callback, java.util.Map<String,Object> options);
    /**
     * 订阅某个app下所有的表单事件
     * 
     * @param clientId 客户端id
     * @param appCode App编码
     * @param eventType 事件类型1.新增 2.更新 3.删除
     * @param callback 回调地址
     * @param options 扩展参数
     */
    void subscribeAppEvent(String clientId, String appCode, int eventType, String callback, java.util.Map<String,Object> options);
    /**
     * 查询所有的订阅事件
     * 
     * @param clientId 客户端id
     * 
     * @return 事件模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.event.EventModel> findAllEvent(String clientId);
    /**
     * 删除订阅事件
     * 
     * @param clientId 客户端id
     * @param id 事件id
     */
    void deleteEvent(String clientId, String id);
    /**
     * 更新事件
     * 
     * @param eventModel 事件模型
     */
    void updateEvent(com.authine.cloudpivot.engine.api.model.event.EventModel eventModel);
    /**
     * 插入事件
     * 
     * @param eventModel 事件模型
     */
    void insertEvent(com.authine.cloudpivot.engine.api.model.event.EventModel eventModel);
    /**
     * updateLogLevel
     * 
     * @param logger logger
     * @param level level
     */
    void updateLogLevel(String logger, String level);
    /**
     * Deprecated.
     */
    void testLogPrint();
    /**
     * 可订阅的实体类
     */
    java.util.Set<String> allModels();
}
