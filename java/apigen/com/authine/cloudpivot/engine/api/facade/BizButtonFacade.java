// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 自定义按钮
 * 
 * @param bizButtonModel 自定义按钮信息
 * 
 * @return 自定义按钮信息
 */
public interface BizButtonFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 添加自定义按钮
     * 
     * @param bizButtonModel 自定义按钮信息
     * 
     * @return 自定义按钮信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel addBizButton(com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel bizButtonModel);
    /**
     * 添加自定义按钮
     * 
     * @param bizButtonModels 自定义按钮信息
     * 
     * @return 自定义按钮信息
     */
    int addBizButtonList(java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> bizButtonModels);
    /**
     * 添加自定义按钮
     * 
     * @param buttonJson 自定义按钮信息（json）
     * @param schemaCode 模型编码
     * @param triggerType 调用方编码
     * @param triggerCode 调用方类型
     * 
     * @return 自定义按钮信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel addBizButton(String buttonJson, String schemaCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonTriggerType triggerType, String triggerCode);
    /**
     * 注意buttonJsonArray必须是模型下表单或视图的所有自定义按钮，不适用于增量提交按钮 添加自定义按钮
     * 
     * @param buttonJsonArray 自定义按钮信息（json数组）
     * @param schemaCode 模型编码
     * @param triggerType 调用方编码
     * @param triggerCode 调用方类型
     * 
     * @return 添加数据
     */
    int addBizButtonList(String buttonJsonArray, String schemaCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonTriggerType triggerType, String triggerCode);
    /**
     * 修改自定义按钮
     * 
     * @param bizButtonModel 数据规则信息
     * 
     * @return 自定义按钮信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel updateBizButton(com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel bizButtonModel);
    /**
     * 删除自定义按钮
     * 
     * @param schemaCode 模型编码
     * @param triggerType 调用方类型
     * @param triggerCode 调用方编码
     */
    void deleteBizButton(String schemaCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonTriggerType triggerType, String triggerCode);
    /**
     * 根据模型编码获取自定义按钮
     * 
     * @param schemaCode 模型编码
     * 
     * @return 自定义按钮信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> getBySchemaCode(String schemaCode);
    /**
     * 根据模型编码、使用位置获取自定义按钮
     * 
     * @param schemaCode 模型编码
     * @param triggerType 调用方类型
     * @param triggerCode 调用方编码
     * 
     * @return 自定义按钮信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> getByTrigger(String schemaCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonTriggerType triggerType, String triggerCode);
    /**
     * 根据code获取自定义按钮
     * 
     * @param schemaCode 模型编码
     * @param triggerType 调用方类型
     * @param triggerCode 调用方编码
     * @param code 按钮编码
     * 
     * @return 自定义按钮信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel getByCode(String schemaCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonTriggerType triggerType, String triggerCode, String code);
    /**
     * 根据id获取自定义按钮
     * 
     * @param id 按钮id
     * 
     * @return 自定义按钮信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel getById(String id);
    /**
     * 根据SchemaCode和Code更新按钮
     * 
     * @param bizButtonModel 自定义按钮信息
     */
    void updateByCode(com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel bizButtonModel);
    /**
     * 查询当前业务规则绑定的自定义按钮
     * 
     * @param schemaCode 模型编码
     * @param permCode 规则编码或系统按钮编码
     * @param buttonShowPermType 自定义按钮-权限绑定类型
     * 
     * @return 自定义按钮列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizButtonModel> findBindButtons(String schemaCode, String permCode, com.authine.cloudpivot.engine.enums.type.bizbutton.ButtonShowPermType buttonShowPermType);
}
