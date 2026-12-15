// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 数据项服务API
 * 
 * @param schemaCode 模型编码
 * @param isPublish 是否发布
 * 
 * @return 数据项信息集合
 */
public interface BizPropertyFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据模型code查找出数据项列表
     * 
     * @param schemaCode 模型编码
     * @param isPublish 是否发布
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getListBySchemaCode(String schemaCode, Boolean isPublish);
    /**
     * 新建模型数据项
     * 
     * @param property 主表数据项
     * @param propertyList 子表数据项集合
     * 
     * @return true：新建成功；false：新建失败
     */
    Boolean save(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> propertyList);
    /**
     * 新建模型数据项
     * 
     * @param property 主表数据项信息
     * @param propertyList 子表数据项信息集合
     * @param isImport 来源是否为导入
     * 
     * @return true：新建成功；false：新建失败
     */
    Boolean save(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> propertyList, Boolean isImport);
    /**
     * 新建数据项，不校验编码与系统数据项重复
     * 
     * @param bizPropertyModel 数据项信息
     * @param validateDefaultProperty 是否进行默认数据项拦截验证
     * 
     * @return 数据项信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel bizPropertyModel, boolean validateDefaultProperty);
    /**
     * 保存数据项
     * 
     * @param bizPropertyModel 数据项信息
     * @param validateDefaultProperty 是否进行默认数据项拦截验证
     * @param isImport 来源是否导入
     * 
     * @return 数据项信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel save(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel bizPropertyModel, boolean validateDefaultProperty, boolean isImport);
    /**
     * 修改模型数据项，
     * 
     * @param property 主表数据项信息
     * @param propertyList 子表数据项信息集合
     * 
     * @return true：发布成功；false：发布失败
     */
    Boolean update(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> propertyList);
    /**
     * 获取数据项详情
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * 
     * @return 树形信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel get(String schemaCode, String propertyCode);
    /**
     * 查询数据项（子表code系统唯一 使用）
     * 
     * @param propertyCode 数据项编码
     * 
     * @return 数据项信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel getByPropertyCode(String propertyCode);
    /**
     * 查询数据项（子表code系统唯一 使用）
     * 
     * @param propertyCode 数据项编码
     * 
     * @return 数据项信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel getByPropertyCodeAndCreatedTime(String propertyCode);
    /**
     * 通过数据项编码获取数据项
     * 
     * @param code 数据项编码
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getListByPropertyCode(String code);
    /**
     * 通过数据项编码和类型获取数据项
     * 
     * @param propertyCode 数据项编码
     * @param bizPropertyType 数据项类型
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getByRelativeCodeAndType(String propertyCode, com.authine.cloudpivot.engine.enums.type.BizPropertyType bizPropertyType);
    /**
     * 根据模型编码和数据项编码，删除数据项，同时要对数据表进行更新
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * 
     * @return true：删除成功；false：删除失败
     */
    Boolean delete(String schemaCode, String propertyCode);
    /**
     * 发布数据项
     * 
     * @param property 数据项
     * @param genDbColumn 是否创建表字段
     * @param schemaCode 模型编码
     * @param bizPermGroups 数据项权限组
     * 
     * @return true：发布成功；false：发布失败
     */
    Boolean publish(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel property, boolean genDbColumn, String schemaCode, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPermGroupModel> bizPermGroups);
    /**
     * 发布单个数据项， 如果数据项已经是发布状态，不用做任何改变
     * 
     * @param schemaCode 模型编码
     * @param propertyCode 数据项编码
     * 
     * @return true：发布成功；false：发布失败
     */
    Boolean publish(String schemaCode, String propertyCode);
    /**
     * 根据schemaCode删除所有的数据项
     * 
     * @param schemaCode 模型编码
     * @param deleteDefaultProperty 是否删除默认数据项
     */
    void deleteBySchemaCode(String schemaCode, boolean deleteDefaultProperty);
    /**
     * 根据数据项id更新数据项排序字段
     * 
     * @param key 数据项id
     * @param sortKey 排序值
     */
    void updateSortKeyById(String key, Integer sortKey);
    /**
     * 根据数据项code与模型code更新数据项排序字段
     * 
     * @param schemaCode 模型编码
     * @param key 数据项编码
     * @param value 排序值
     */
    void updateSortKeyBySchemaCodeAndCode(String schemaCode, String key, Integer value);
    /**
     * 根据两个子表的SchemaCode获取相同的字段Code
     * 
     * @param firstChildTabSchemaCode 第一个子表编码
     * @param secondChildSchemaCode 第二个子表编码
     * 
     * @return 相同的字段编辑集合
     */
    java.util.List<String> compareTwoChildTableProperties(String firstChildTabSchemaCode, String secondChildSchemaCode);
    /**
     * 修改数据类型
     * 
     * @param bizPropertyModel 数据项信息
     */
    void modifyBizPropertyModel(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel bizPropertyModel);
    /**
     * 根据数据模型编码查询数据项列表
     * 
     * @param schemaCodes 模型编码集合
     * @param published 发布状态（非必填）
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> findBySchemaCodeIn(java.util.List<String> schemaCodes, Boolean published);
    /**
     * 是否已经初始化数据模型重构数据
     * 
     * @return true：已初始哈；false：未初始化
     */
    boolean initDataModel();
    /**
     * 修改模型数据项，
     * 
     * @param propertyModel 数据项信息
     * 
     * @return 数据项信息
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel update(com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel propertyModel);
    /**
     * Deprecated. use getListBySchemaCode
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getAllPublishedList();
    /**
     * 通过关联模型编码获取数据项
     * 
     * @param schemaCode 关联模型编码
     * 
     * @return 数据项信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> getListByRelativeCode(String schemaCode);
}
