// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 单据流水号配置Service类
 * 
 * @param code 单据号编码
 * @param resetType 重置策略
 * 
 * @return SequenceSetting
 */
public interface SequenceSettingFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 获取单据流水号配置
     * 
     * @param code 单据号编码
     * @param resetType 重置策略
     * 
     * @return SequenceSetting
     */
    com.authine.cloudpivot.engine.api.model.system.SequenceSettingModel getSequenceSettingByCodeAndResetType(String code, com.authine.cloudpivot.engine.enums.type.ResetStrategyType resetType);
    /**
     * 保存
     * 
     * @param sequenceSettingModel 单据号设置
     * 
     * @return SequenceSetting
     */
    com.authine.cloudpivot.engine.api.model.system.SequenceSettingModel save(com.authine.cloudpivot.engine.api.model.system.SequenceSettingModel sequenceSettingModel);
    /**
     * 更新
     * 
     * @param sequenceSettingModel 单据号设置
     * 
     * @return SequenceSetting
     */
    com.authine.cloudpivot.engine.api.model.system.SequenceSettingModel update(com.authine.cloudpivot.engine.api.model.system.SequenceSettingModel sequenceSettingModel);
    /**
     * 删除
     * 
     * @param sequenceSettingId 单据号设置id
     */
    void delete(String sequenceSettingId);
    /**
     * 生产单据流水号
     * 
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * @param bizObjectModel 业务对象
     * 
     * @return 单据流水号
     */
    String createSequenceNo(String schemaCode, String formCode, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel);
    /**
     * 批量生成单据号
     * 
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * @param bizObjectModelList 业务对象集合
     * 
     * @return 无意义
     */
    String batchGenerateSequenceNo(String schemaCode, String formCode, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> bizObjectModelList);
    /**
     * 从批量生成的队列中获取单据号
     * 
     * @param schemaCode 模型编码
     * @param formCode 表单编码
     * @param bizObjectId 业务对象ID
     * 
     * @return 单据号
     */
    String genSequenceNoFromQueue(String schemaCode, String formCode, String bizObjectId);
}
