// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 表单映射 包含：数据联动->人员映射->关联单选映射->计算规则赋值
 * 
 * @param bizFormMappingParamModel 表单映射参数
 */
public interface BizFormMappingFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 执行映射，包含：数据联动->人员映射->关联单选映射->计算规则赋值
     * 
     * @param bizFormMappingParamModel 表单映射参数
     */
    void mappingChild(com.authine.cloudpivot.engine.api.model.bizform.mapping.BizFormMappingParamModel bizFormMappingParamModel);
    /**
     * 执行列表倒入数据映射，包含：数据联动->人员映射->关联单选映射->计算规则赋值
     * 
     * @param bizFormMappingParamModel 表单映射参数
     */
    void mappingList(com.authine.cloudpivot.engine.api.model.bizform.mapping.BizFormMappingParamModel bizFormMappingParamModel);
    /**
     * 执行列表导入数据选人控件映射
     * 
     * @param bizFormMappingParamModel 表单映射参数
     */
    void mappingListStaffMapping(com.authine.cloudpivot.engine.api.model.bizform.mapping.BizFormMappingParamModel bizFormMappingParamModel);
    /**
     * 获取自动填充字段（计算映射赋值字段）
     * 
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * 
     * @return 字段列表
     */
    java.util.List<String> getAutoFillProperties(String schemaCode, String formCode);
    /**
     * 获取自动填充字段（计算映射赋值字段）
     * 
     * @param childSchemaCode 子表编码
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * 
     * @return 字段列表
     */
    java.util.List<String> getChildAutoFillProperties(String childSchemaCode, String schemaCode, String formCode);
}
