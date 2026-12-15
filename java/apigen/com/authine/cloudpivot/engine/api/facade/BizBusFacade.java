// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务集成，包含目录、业务服务、业务方法
 * 
 * @author LuoJingHua
 */
public interface BizBusFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 业务总线同步调用.
     * 
     * @param sourceObject 调用对象
     * @param bizServiceCode 集成服务编码
     * @param bizServiceMethodCode 集成方法编码
     * @param args 参数
     * @param milliSecond 调用控制参数配置，ms
     * 
     * @return 调用返回值(返回协议适配器层调用的返回结果)
     */
    Object invoke( com.authine.cloudpivot.engine.service.bizservice.SourceObject sourceObject, String bizServiceCode, String bizServiceMethodCode, java.util.Map<String,Object> args, long milliSecond);
    /**
     * 根据缺省条件查询业务服务日志
     * 
     * @param code 集成服务编码
     * @param methodName 集成方法名
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageable 分页信息
     * @param status 0全部 1成功 2失败
     * 
     * @return 业务服务日志
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.system.BizServiceLogModel> getBySpecification(String code, String methodName, String startTime, String endTime, org.springframework.data.domain.Pageable pageable, Integer status);
}
