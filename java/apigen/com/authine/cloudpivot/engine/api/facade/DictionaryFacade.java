// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 根据字典id和name
 * 
 * @return 字典列表
 */
public interface DictionaryFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据字典id和name
     * 
     * @return 字典列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel> getDictionaryIdAndNames();
    /**
     * 根据字典code和name查询字典数据
     * 
     * @param code 字典编码
     * @param name 字典名称
     * 
     * @return 字典列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel> getDictionaryByCodeOrName(String code, String name);
    /**
     * 根据字典类型查询字典数据
     * 
     * @param type 字典类型
     * 
     * @return 字典列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel> getDictionaryByType(com.authine.cloudpivot.engine.enums.type.DictionaryType type);
    /**
     * 根据id 查询字典信息
     * 
     * @param id 字典主键id
     * 
     * @return 字典模型
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel getDictionaryById(String id);
    /**
     * 根据编码查询字典信息
     * 
     * @param code 字典编码
     * 
     * @return 字典模型
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel getDictionaryByCode(String code);
    /**
     * 根据id获取字典信息
     * 
     * @param classId 分类id
     * @param searchWord 查询关键字
     * @param pageable 分页参数
     * 
     * @return 字段分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel> searchDictionary(String classId, String searchWord, org.springframework.data.domain.Pageable pageable);
    /**
     * 保存字典信息
     * 
     * @param model 字典模型
     * 
     * @return 字典模型
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel saveDictionary(com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel model);
    /**
     * 保存字典信息
     * 
     * @param dicModel 字典模型
     * @param records 字典数据列表
     * @param userId 用户id
     * 
     * @return AtomicBoolean
     */
    java.util.concurrent.atomic.AtomicBoolean saveDictionaryV2(com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel dicModel, java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel> records, String userId);
    /**
     * 更新字典信息
     * 
     * @param model 字典模型
     * 
     * @return 字典模型
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel updateDictionary(com.authine.cloudpivot.engine.api.model.dictionary.DictionaryModel model);
    /**
     * 删除字典信息
     * 
     * @param id 字典id
     * @param status 删除标识
     * 
     * @return int
     */
    int updateDictionaryStatus(String id, boolean status);
    /**
     * 删除字典记录
     * 
     * @param id 字典id
     * 
     * @return int
     */
    int deleteDictionaryRecord(String id);
    /**
     * 批量删除字典信息
     * 
     * @param ids 字典主键list
     * @param status 删除标识
     * 
     * @return int
     */
    int updateDictionaryStatusBatch(java.util.List<String> ids, boolean status);
    /**
     * 根据字典数据ID查询其子级数据
     * 
     * @param parentId 字典父id
     * 
     * @return 字典列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel> getDictionaryRecordByParentId(String parentId);
    /**
     * 根据id获取字典数据详细信息
     * 
     * @param id 字典数据主键id
     * 
     * @return 字典数据
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel getRecordById(String id);
    /**
     * 保存字典数据信息
     * 
     * @param models 字典数据列表
     * 
     * @return 字典数据列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel> saveDictionaryRecordList(java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel> models);
    /**
     * 保存字典数据信息
     * 
     * @param model 字典数据
     * 
     * @return 字典数据
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel saveDictionaryRecord(com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel model);
    /**
     * 根据字典id，名称，编码查询字典数据
     * 
     * @param id 字典id
     * @param searchWord 关键字
     * @param pageable 分页参数
     * 
     * @return 字典数据分页列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel> searchDictionaryRecord(String id, String searchWord, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据字典id获取启用的数据
     * 
     * @param dicId 字典数据id
     * 
     * @return 字典数据列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel> getEnableRecordsByDictionaryId(String dicId);
    /**
     * 根据字典id获取字典数据
     * 
     * @param dictionaryId 字典id
     * 
     * @return 字典数据列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryRecordModel> findDictionaryRecordByDictionaryId(String dictionaryId);
    /**
     * 删除字典下数据信息
     * 
     * @param id 字典数据id
     * @param status 状态
     * 
     * @return int
     */
    int updateDictionaryRecordStatus(String id, boolean status);
    /**
     * 批量删除字典下数据信息
     * 
     * @param ids 字典数据ids
     * @param status 状态
     * 
     * @return int
     */
    int updateDictionaryRecordStatusBatch(java.util.List<String> ids, boolean status);
    /**
     * 获取字典分类信息
     * 
     * @return 字典分类模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryClassModel> getDictionaryClass();
    /**
     * 获取字典分类信息
     * 
     * @return 字典分类模型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryClassModel> getDictionaryClassDetail();
    /**
     * 检测是否有重名的字典分类
     * 
     * @param id 字典分类id
     * @param name 分类名称
     * 
     * @return true/false
     */
    boolean checkDictionaryClass(String id, String name);
    /**
     * 保存字典分类信息
     * 
     * @param model 字典分类模型
     * 
     * @return 字典分类模型
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryClassModel saveDictionaryClass(com.authine.cloudpivot.engine.api.model.dictionary.DictionaryClassModel model);
    /**
     * 删除字典分类信息
     * 
     * @param id 字典分类id
     * 
     * @return int
     */
    int removeDictionaryClass(String id);
    /**
     * 批量删除字典分类信息
     * 
     * @param ids 字典分类ids
     * 
     * @return int
     */
    int removeDictionaryClassBatch(java.util.List<String> ids);
    /**
     * 修改字典下数据使用状态
     * 
     * @param ids 字典分类ids
     * 
     * @return int
     */
    int updateDictionaryRecordUsed(String[] ids);
    /**
     * 获取已使用的分类信息
     * 
     * @return 集合
     */
    java.util.Set<String> getUsedClassIds();
    /**
     * 导出数据字典
     * 
     * @param dictionaryIds 字典列表
     * @param classificationIds 分类列表
     * 
     * @return 数据字典导入导出模型
     */
    com.authine.cloudpivot.engine.api.model.dictionary.DictionaryMetaDataModel exportDictionary(java.util.List<String> dictionaryIds, java.util.List<String> classificationIds);
    /**
     * 校验数据字典元数据
     * 
     * @param dictionaryImportModel 数据字典导入导出模型
     * 
     * @return 数据字典导入的校验消息模型
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.dictionary.DictionaryMsgModel> checkDictionaryMetaData(com.authine.cloudpivot.engine.api.model.dictionary.DictionaryImportModel dictionaryImportModel);
    /**
     * 导入数据字典
     * 
     * @param dictionaryImportModel 数据字典导入导出模型
     * 
     * @return 导入是否成功
     */
    boolean importDictionary(com.authine.cloudpivot.engine.api.model.dictionary.DictionaryImportModel dictionaryImportModel);
}
