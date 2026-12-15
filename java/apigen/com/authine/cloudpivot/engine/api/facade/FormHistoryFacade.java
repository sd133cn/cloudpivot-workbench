// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 表单历史信息服务类
 * 
 * @author huangll
 */
public interface FormHistoryFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 获取表单历史信息列表
     * 
     * @param schemaCode 模型编码
     * @param sheetCode 表单编码
     * @param pageable 分页信息
     * 
     * @return 表单信息
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> getPage(String schemaCode, String sheetCode, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据主键ID获取表单历史
     * 
     * @param id 表单id
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getById(String id);
    /**
     * 根据主键ID获取表单历史
     * 
     * @param schemaCode 模型编码
     * @param sheetCode 表单编码
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getNewest(String schemaCode, String sheetCode);
    /**
     * 删除数据
     * 
     * @param schemaCode 模型编码
     */
    void deleteBySchemaCode(String schemaCode);
}
