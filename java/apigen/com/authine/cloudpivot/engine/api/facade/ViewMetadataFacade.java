// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 导出
 * 
 */
public interface ViewMetadataFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 导出
     * 
     */
    com.authine.cloudpivot.engine.api.model.bizquery.BizQueryMetadataModel exportViewMetadata(String appcode);
    /**
     * 失败原因以异常消息抛出
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.msg.ViewMsgModel> checkViewMetadata(String appcode, com.authine.cloudpivot.engine.api.model.bizquery.BizQueryMetadataModel obj, String schemajson, boolean override);
    /**
     * 导入
     * 
     */
    boolean importViewMetadata(String appcode, com.authine.cloudpivot.engine.api.model.bizquery.BizQueryMetadataModel obj, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> dmCodeList, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.DmCodeModel> subCodeList, java.util.Map<String,java.util.Map<String,String>> sheetCodeChangedMap, java.util.Map<String,String> workflowCodeChangedMap, java.util.Map<String,String> codeMapping, boolean override);
    /**
     * 依赖
     * 
     */
    Object dependentOnViewMetadata(String appcode);
}
