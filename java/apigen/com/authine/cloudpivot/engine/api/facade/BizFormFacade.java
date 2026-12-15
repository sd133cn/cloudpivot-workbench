// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 表单接口
 * 
 * @author yanjl
 */
public interface BizFormFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据模型code 查询表单
     * 
     * @param schemaCode 模型编码
     * 
     * @return 表单信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> getListBySchemaCode(String schemaCode);
    /**
     * 根据模型code 查询所有表单（包含打印模板）
     * 
     * @param schemaCode 模型编码
     * 
     * @return 表单信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> getAllListBySchemaCode(String schemaCode);
    /**
     * 根据应用编码查询表单
     * 
     * @param appCode 应用编码
     * 
     * @return 表单信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> getListByAppCode(String appCode);
    /**
     * 根据数据模型code和表单code，查询表单详情
     * 
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getBySchemaCodeAndFormCode(String schemaCode, String formCode);
    /**
     * 根据短码，查询表单详情
     * 
     * @param shortCode 短码
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getByShortCode(String shortCode);
    /**
     * 根据数据模型编码和表单编码，删除表单
     * 
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * 
     * @return true：删除成功；false：删除失败
     */
    Boolean delete(String schemaCode, String formCode);
    /**
     * 根据数据模型code和表单code，摘要 发布表单
     * 
     * @param bizForm 表单信息
     * 
     * @return true：发布成功；false：发布失败
     */
    Boolean publish(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizForm);
    /**
     * 修改表单排序
     * 
     * @param sheetCode 表单编码
     * @param sortKey 排序值
     * @param schemaCode 模型编码
     * 
     * @return true：修改成功；false：修改失败
     */
    Boolean updateSortKey(String sheetCode, int sortKey, String schemaCode);
    /**
     * 校验表单重复提交
     * 
     * @param bizObject 业务模型数据
     */
    void verifyControlProperty(com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject);
    /**
     * 获取临时授权表单信息
     * 
     * @param sheetId 表单id
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getTempAuthSchemaCodesBySheetId(String sheetId);
    /**
     * 导入保存表单
     * 
     * @param bizForm 表单信息
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel importSave(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizForm);
    /**
     * 根据数据模型编码批量查询表单
     * 
     * @param schemaCodes 模型编码集合
     * 
     * @return 表单信息map集合
     */
    java.util.Map<String,com.authine.cloudpivot.engine.api.model.bizform.BizFormModel> findBySchemaCodeIn(java.util.List<String> schemaCodes);
    /**
     * 保存表单
     * 
     * @param bizFormModel 表单信息
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel save(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel);
    /**
     * 删除表单
     * 
     * @param bizFormModel 变动信息
     */
    void delete(com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel);
    /**
     * 校验配置的组织、人员、角色是否为空数据
     * 
     * @param bizSchemaModel 模型信息
     * @param bizFormModel 表单信息
     * @param errorMsgList 错误消息接收集合
     */
    void checkBizForm(com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, com.authine.cloudpivot.engine.api.model.bizform.BizFormModel bizFormModel, java.util.List<com.authine.cloudpivot.engine.api.model.msg.FormMsgModel> errorMsgList);
    /**
     * 校验表单大json
     * 
     * @param attributesJson 模型编码集合
     * @param errorMsgList 错误消息接收集合
     * 
     * @return 过滤后的表单大json,为空则和入参attributesJson一样
     */
    String filterAttributesJson(String attributesJson, java.util.List<com.authine.cloudpivot.engine.api.model.msg.FormMsgModel> errorMsgList);
    /**
     * 校验数据项options
     * 
     * @param optionsString 数据项options
     * @param propertyCode 数据项编码
     * @param bizPropertyType 数据项类型
     * 
     * @return 过滤后的值为空则和入参optionsString一样
     */
    String filterOptions(String optionsString, String propertyCode, com.authine.cloudpivot.engine.enums.type.BizPropertyType bizPropertyType);
    /**
     * 根据模型编码获取默认的表单编码
     * 
     * @param schemaCode 模型编码
     * 
     * @return 表单编码
     */
    String getFormCodeBySchemaCode(String schemaCode);
    /**
     * 生成短码连接
     * 
     * @param shortCodeModel 源url信息
     * 
     * @return 生成的短码
     */
    String generateShortCode(com.authine.cloudpivot.engine.api.model.system.ShortCodeModel shortCodeModel);
    /**
     * 根据短码获取源url链接
     * 
     * @param shortCode 短码
     * 
     * @return 源url链接
     */
    String getSourceUrlByShortCode(String shortCode);
}
