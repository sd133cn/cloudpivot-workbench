// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * cloudpivot安全管理相关的接口服务，用户账号查询、客户端信息查询
 * 
 * @author longhai
 */
public interface LogFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    void add(com.authine.cloudpivot.engine.enums.type.LogType logType, java.util.List<java.util.Map<String,Object>> logContents);
}
