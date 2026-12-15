// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.programming.api.facade;

/**
 * 在线开发服务 这是在线开发接入后，面向云枢的接口，因此原则上所有在线开发的类在这一层封装。 1.为在线开发库提供对cp的依赖 2.定义cp所依赖的在线开发库操作：运行、调试、执行调试指令、代码感知
 * 
 * @author chenhuitao
 */
public interface OnlineDevelopFacade {
    /**
     * 运行时刻-运行请求
     * 
     * @param request 运行请求
     * 
     * @return 在线代码的返回值
     */
    Object run( com.authine.cloudpivot.engine.programming.api.model.OnlineDevelopRequest request);
    /**
     * 运行时刻-启动调试
     * 
     * @param request 调试请求
     * 
     * @return object
     */
    Object debug( com.authine.cloudpivot.engine.programming.api.model.OnlineDevelopRequest request);
    /**
     * 运行时刻-调试动作
     * 
     * @param debugAction 调试指令
     * 
     * @return 调试结果
     */
    com.authine.javaparser.runtime.debug.DebugResponse action( com.authine.cloudpivot.engine.programming.api.model.DebugAction debugAction);
    /**
     * 代码感知服务
     * 
     * @return SourceCodeEditorService
     */
    com.authine.javaparser.designtime.SourceCodeEditorService getSourceCodeEditorService();
}
