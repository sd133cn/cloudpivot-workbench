// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务对象相关数据转换器.
 * 
 * @param value 外部输入值
 * @param bizProperty 数据项
 * 
 * @return 内部存储值
 */
public interface BizObjectConverterFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 从外部输入转换值. 宽进严出原则.
     * 
     * @param value 外部输入值
     * @param bizProperty 数据项
     * 
     * @return 内部存储值
     */
    Object fromFormValue( Object value, com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel bizProperty);
    /**
     * 从外部输入转换值为boolean类型. 宽进严出原则.
     * 
     * @param value 外部输入值
     * 
     * @return 数据库存储值
     */
    Boolean fromFormLogicValue( Object value);
    /**
     * 转换数据库中选人控件的值.
     * 
     * @param code 字段编码
     * @param value 数据库中选人控件的值
     * 
     * @return 外部展示值
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.SelectionValue> fromDbSelectionValue(String code, Object value, com.authine.cloudpivot.engine.enums.type.BizPropertyType bizPropertyType);
    /**
     * 批量转换来自数据库的值. 宽进严出原则.
     * 
     * @param dataList 数据库查询出的数据列表
     * @param bpMap 数据项集合
     * 
     * @return 外部展示值列表
     */
    java.util.List<java.util.Map<String,Object>> fromDbValues(java.util.List<java.util.Map<String,Object>> dataList, com.authine.cloudpivot.engine.api.model.runtime.BizPropertyModelMap bpMap);
    /**
     * 转换来自数据库的值.
     * 
     * @param data 数据库查询出的数据
     * @param bpMap 数据项集合
     * 
     * @return 外部展示值
     */
    java.util.Map<String,Object> fromDbValues(java.util.Map<String,Object> data, com.authine.cloudpivot.engine.api.model.runtime.BizPropertyModelMap bpMap);
}
