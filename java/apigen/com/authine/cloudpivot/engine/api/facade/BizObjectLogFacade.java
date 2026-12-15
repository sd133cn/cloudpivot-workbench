// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务对象日志服务类
 * 
 * @param instanceId 流程实例id
 * 
 * @return 流程操作日志信息集合
 */
public interface BizObjectLogFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 通过流程实例id查询流程操作日志
     * 
     * @param instanceId 流程实例id
     * 
     * @return 流程操作日志信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel> getByInstanceId(String instanceId);
    /**
     * 获取流程操作日志
     * 
     * @param instanceId 流程实例id
     * @param operationType 操作类型
     * 
     * @return 流程操作日志信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel> getByInstanceIdAndOperationType(String instanceId, com.authine.cloudpivot.engine.enums.type.OperationType operationType);
    /**
     * 获取流程操作日志
     * 
     * @param logId 流程操作日志id
     * 
     * @return 流程操作日志信息
     */
    com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel get(String logId);
    /**
     * 保存流程操作日志
     * 
     * @param bizObjectLogModel 流程操作日志信息
     * 
     * @return 流程操作日志信息
     */
    com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel save(com.authine.cloudpivot.engine.api.model.system.BizObjectLogModel bizObjectLogModel);
}
