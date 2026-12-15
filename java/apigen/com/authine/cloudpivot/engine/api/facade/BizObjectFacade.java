// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务对象服务类
 * 
 * @author longhai
 */
public interface BizObjectFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 校验包含甘特子节点
     * 
     * @param levelPropertyCode 层级机构字段
     * @param schemaCode 模型编码
     * @param ids 数据id
     * 
     * @return 是否包含所有子节点
     */
    Boolean validContainsGanttChildNode(String levelPropertyCode, String schemaCode, java.util.List<String> ids);
    /**
     * 加载业务数据对象，如果指定的objectId为空返回一个新分配的id，如果者指定的对象不存在抛出异常
     * 
     * @param userId 用户id
     * @param schemaCode 业务模型code
     * @param objectId 业务对象id
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectCreatedModel getBizObject(String userId, String schemaCode, String objectId);
    /**
     * 加载业务数据对象，返回结果中不包含子表数据
     * 
     * @param userId 用户id
     * @param schemaCode 业务模型code
     * @param objectId 业务对象id
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectCreatedModel getBizObjectWithoutChild(String userId, String schemaCode, String objectId);
    /**
     * 加载业务数据对象，返回结果中不包含子表数据
     * 
     * @param userId 用户id
     * @param schemaCode 业务模型code
     * @param objectId 业务对象id
     * @param options 额外参数
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectCreatedModel getBizObject(String userId, String schemaCode, String objectId, com.authine.cloudpivot.foundation.orm.api.model.BizObjectOptions options);
    /**
     * 加载业务数据对象，如果指定的objectId为空返回一个新分配的id，如果者指定的对象不存在抛出异常
     * 
     * @param schemaCode 业务模型code
     * @param objectId 业务对象id
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectCreatedModel getBizObject(String schemaCode, String objectId);
    /**
     * 加载业务数据对象，返回结果中不包含子表数据
     * 
     * @param schemaCode 业务模型code
     * @param objectId 业务对象id
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectCreatedModel getBizObjectWithoutChild(String schemaCode, String objectId);
    /**
     * 判断业务数据对象是否存在
     * 
     * @param schemaCode 业务模型code
     * @param objectId 业务对象id
     * 
     * @return 业务对象
     */
    boolean existsBizObject(String schemaCode, String objectId);
    /**
     * Deprecated. syncInstance 无效参数
     * 
     * @param userId 用户id
     * @param bizObject 更新的业务对象
     * @param syncInstance 同步实例
     * 
     * @return 对象id
     */
    String saveBizObject(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject, Boolean syncInstance);
    /**
     * Deprecated. syncInstance 无效参数
     * 
     * @param userId 用户id
     * @param bizObject 更新的业务对象
     * @param syncInstance 同步实例
     * @param options orm参数(可选)
     * 
     * @return 对象id
     */
    String saveBizObject(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject, Boolean syncInstance, com.authine.cloudpivot.foundation.orm.api.model.BizObjectOptions options);
    /**
     * 保存或新创建业务对象
     * 
     * @param userId 用户id
     * @param bizObject 更新的业务对象
     * @param queryField 需处理的数据项 （sequenceNo：单据号；name：数据标题）
     * 
     * @return 对象id
     */
    String saveBizObjectModel(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject, String queryField);
    /**
     * 更新业务对象
     * 
     * @param userId 用户id
     * @param bizObject 更新的业务对象
     * @param bizSchemaModel 模型信息
     * @param options 额外参数
     * 
     * @return 更新后业务对象
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel updateBizObjectModel(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel, com.authine.cloudpivot.foundation.orm.api.model.BizObjectOptions options);
    /**
     * 批量生成业务数据
     * 
     * @param exeRuleFlag 是否执行处理的数据项
     * @param userId 用户id
     * @param bizObjects 业务对象
     * @param queryField 需处理的数据项 （sequenceNo：单据号；name：数据标题）
     * 
     * @return 业务对象id集合
     */
    java.util.List<String> addBizObjects(Boolean exeRuleFlag, String userId, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> bizObjects, String queryField);
    /**
     * 批量插入数据
     * 
     * @param userId 用户id
     * @param bizObjectList 业务对象的集合
     * @param queryField 需处理的数据项 （sequenceNo：单据号；name：数据标题）
     */
    void batchSaveBizObjectModel(String userId, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> bizObjectList, String queryField);
    /**
     * 批量更新业务数据
     * 
     * @param userId 用户id
     * @param bizObjects 业务对象的集合
     * @param bizSchemaModel 模型信息
     * 
     * @return 修改后的业务对象集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> modifiedBizObjects(String userId, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> bizObjects, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel);
    /**
     * 异步更新业务数据
     * 
     * @param userId 用户id
     * @param bizObjects 业务对象的集合
     * @param bizSchemaModel 模型信息
     * 
     * @return 修改后的业务对象集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> asyncModifyBizObjects(String userId, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> bizObjects, com.authine.cloudpivot.engine.api.model.bizmodel.BizSchemaModel bizSchemaModel);
    /**
     * 列表导入校验表单是否关联流程实例
     * 
     * @param userId 用户ID
     * @param bizObject 业务对象
     * @param queryField 需处理的数据项 （sequenceNo：单据号；name：数据标题）
     * 
     * @return 有关联：true；无关联：false
     */
    Boolean checkBindWorkFlowInstance(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject, String queryField);
    /**
     * 删除业务对象
     * 
     * @param userId 用户id
     * @param schemaCode 业务模型code
     * @param objectId 业务对象id
     * 
     * @return 删除成功：true；删除失败：false
     */
    Boolean removeBizObject(String userId, String schemaCode, String objectId);
    /**
     * 列表批量删除数据
     * 
     * @param userId 用户id
     * @param schemaCode 模型编码
     * @param objectIds 业务对象id集合
     * 
     * @return 删除成功：true；删除失败：false
     */
    Boolean removeBizObjects(String userId, String schemaCode, java.util.List<String> objectIds);
    /**
     * 删除数据前检查
     * 
     * @param schemaCode 模型编码
     * @param objectIds 业务对象id集合
     * @param noDeleteIDs 不删除的业务对象id集合
     * 
     * @return 校验结果信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.CheckResultForRemoveBizObject> checkForRemoveBizObject(String schemaCode, java.util.List<String> objectIds, java.util.List<String> noDeleteIDs);
    /**
     * 根据业务模型编码查询业务表的数量
     * 
     * @param userId 用户id
     * @param schemaCode 业务模型code
     * 
     * @return 业务数据表的数据量
     */
    long countBizObject(String userId, String schemaCode);
    /**
     * 获取查询列表相关数据
     * 
     * @param bizObjectQueryModel 列表查询对象
     * 
     * @return 查询列表分页
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryBizObjects(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel bizObjectQueryModel);
    /**
     * 获取查询列表相关数据
     * 
     * @param bizObjectQueryModel 列表查询对象
     * @param page 页码
     * @param size 每页条数
     * 
     * @return 分页的查询结果
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryBizObjectsFilter(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel bizObjectQueryModel, int page, int size);
    /**
     * 获取导出的列表相关数据
     * 
     * @param bizObjectQueryModel 列表查询对象
     * @param properties 数据项信息
     * @param mobile 是否移动端
     * @param columnModels 展示列信息
     * @param userId 用户id
     * @param childNumricalFormat 子表数值数据
     * 
     * @return 分页的查询结果
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryExportDatas(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel bizObjectQueryModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> properties, Boolean mobile, java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> columnModels, String userId, java.util.Map<String,java.util.Map<String,Object>> childNumricalFormat);
    /**
     * @param bizObjectQueryModel 列表查询对象
     * @param properties 数据项信息
     * @param mobile 是否移动端
     * @param columnModels 展示列信息
     * @param userId 用户id
     * 
     * @return 分页的查询结果
     */
    java.util.Map<String,java.util.Map<String,Object>> queryChildNumricalFormat(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel bizObjectQueryModel, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> properties, Boolean mobile, java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> columnModels, String userId);
    /**
     * 获取查询列表的id
     * 
     * @param bizObjectQueryModel 列表查询对象
     * 
     * @return 业务对象id集合
     */
    java.util.List<String> queryBizObjectIds(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel bizObjectQueryModel);
    /**
     * 根据流程实例id、tokenId和任务id查询表单的审批意见
     * 
     * @param workflowInstanceId 流程实例id
     * @param tokenId tokenId
     * 
     * @return 表单的审批意见集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel> getComments(String workflowInstanceId, String tokenId);
    /**
     * 根据附件id获取附件对象(包括附件和图片等)
     * 
     * @param attachmentId 附件id
     * 
     * @return 附件信息
     */
    com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel getAttachmentByRefId(String attachmentId);
    /**
     * 获取表单评论附件信息
     * 
     * @param attachmentId 附件id
     * 
     * @return 附件信息
     */
    com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel getFormCommentAttachmentByRefId(String attachmentId);
    /**
     * 批量插入资源记录列表
     * 
     * @param attachmentModelList 附件id
     * 
     * @return 插入条数
     */
    Integer batchInsertAttachments(java.util.List<com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel> attachmentModelList);
    /**
     * 保存键值对
     * 
     * @param pairSettingModel 待保存的键值对信息
     * 
     * @return 保存后的键值对信息
     */
    com.authine.cloudpivot.engine.api.model.system.PairSettingModel savePairSetting(com.authine.cloudpivot.engine.api.model.system.PairSettingModel pairSettingModel);
    /**
     * 通过键值对编码查询
     * 
     * @param pairCode 键值对code
     * 
     * @return 键值对信息
     */
    com.authine.cloudpivot.engine.api.model.system.PairSettingModel findByPairCode(String pairCode);
    java.util.List<com.authine.cloudpivot.engine.api.model.system.PairSettingModel> findAllPairSetting();
    /**
     * 通过parentId和子表的编码查询子表的id
     * 
     * @param parentId 子表所属主表对象id
     * @param subSchemaCode 子表模型编码
     * 
     * @return 子表信息
     */
    java.util.List<java.util.Map<String,Object>> getChildDatas(String parentId, String subSchemaCode);
    /**
     * 批量生成短码（不考虑重复请求，一次请求生成一批短码）
     * 
     * @param pairSettingModels 短码信息集合
     * 
     * @return 短码信息集合
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.system.PairSettingModel> savePairCodes(java.util.List<com.authine.cloudpivot.engine.api.model.system.PairSettingModel> pairSettingModels);
    /**
     * 根据用户ID,schemaCode,单据状态查找业务数据列表 -- 工作交接使用 该接口默认是PC端的业务数据，APP端未做适配调整
     * 
     * @param owner 拥有者
     * @param sequenceStatus 单据号状态
     * @param schemaCode 模型编码
     * @param page 页码
     * @param size 每页条数
     * 
     * @return 分页的查询结果
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryBizObjectItemDatas(String owner, String sequenceStatus, String schemaCode, Integer page, Integer size);
    /**
     * 获取表名
     * 
     * @param schemaCode 模型编码
     * 
     * @return 表名
     */
    String getTableName(String schemaCode);
    /**
     * 通过sheetId获取临时授权的表单信息
     * 
     * @param sheetId 表单id
     * 
     * @return 表单信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormModel getTempAuthSchemaCodes(String sheetId);
    /**
     * 获取查询相关数据
     * 
     * @param bizObjectQueryModel 查询条件
     * 
     * @return 分页的查询结果
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryBizObjectSkipQuery(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel bizObjectQueryModel);
    /**
     * 保存表单评论，返回评论id
     * 
     * @param bizFormCommentModel 表单评论信息
     * 
     * @return 数据id
     */
    String saveBizFormComment(com.authine.cloudpivot.engine.api.model.bizform.BizFormCommentModel bizFormCommentModel);
    /**
     * 删除表单评论
     * 
     * @param id 评论id
     * @param userId 操作用户id
     */
    void deleteBizFormComment(String id, String userId);
    /**
     * 取单条表单评论
     * 
     * @param id 评论id
     * 
     * @return 表单评论信息
     */
    com.authine.cloudpivot.engine.api.model.bizform.BizFormCommentModel getBizFormCommentModel(String id);
    /**
     * 表单评论列表（包含回复信息）
     * 
     * @param bizObjectId 业务数据id
     * @param schemaCode 模型编码
     * @param page 页码
     * @param pageSize 每页数量
     * 
     * @return 分页的查询结果
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizform.BizFormCommentModel> fromCommentList(String bizObjectId, String schemaCode, int page, int pageSize);
    /**
     * 表单评论回复列表（包含回复信息）
     * 
     * @param commentId 表单评论id
     * @param page 页码
     * @param pageSize 每页数量
     * 
     * @return 分页的查询结果
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizform.BizFormCommentModel> replyCommentList(String commentId, int page, int pageSize);
    /**
     * 表单评论数量查询
     * 
     * @param bizObjectId 业务数据id
     * @param schemaCode 模型编码
     * 
     * @return 数量
     */
    Integer countBizFormComment(String bizObjectId, String schemaCode);
    /**
     * 表单评论可@的人员列表
     * 
     * @param keyword 关键词
     * @param bizObjectId 业务数据id
     * @param schemaCode 模型编码
     * @param wfInstanceId 流程实例id
     * @param pageable 分页信息
     * 
     * @return 人员列表
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.SelectionValue> pullPerson(String keyword, String bizObjectId, String schemaCode, String wfInstanceId, org.springframework.data.domain.Pageable pageable);
    /**
     * 获取单个选人数据项在二次重试导入数据的校验
     * 
     * @param code 选人数据项编码
     * @param schemaCode 子表编码
     * @param corpId 当前登录用户的企业ID
     * @param map 一行子表数据
     * @param orgType 组织类型
     * 
     * @return 人员列表
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.runtime.SelectionValue>> getSecondImportDatas(String code, String schemaCode, String corpId, java.util.Map<String,Object> map, com.authine.cloudpivot.engine.enums.type.OrgType orgType);
    /**
     * 保存列表数据批量修改记录
     * 
     * @param bizObjectBatchUpdateRecordModel 列表数据
     */
    void saveBizObjectBatchUpdateRecord(com.authine.cloudpivot.engine.api.model.runtime.BizObjectBatchUpdateRecordModel bizObjectBatchUpdateRecordModel);
    /**
     * 查询列表数据批量修改记录
     * 
     * @param schemaCode 模型编码
     * @param pageable 分页信息
     * 
     * @return 数据批量修改记录
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectBatchUpdateRecordModel> queryBizObjectBatchUpdateRecord(String schemaCode, org.springframework.data.domain.Pageable pageable);
    /**
     * 更新业务对象
     * 
     * @param userId 用户id
     * @param bizObject 表单传递过来的业务对象
     * @param objectExisted 数据库存在的业务对象
     */
    void updateBizObject(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject, com.authine.cloudpivot.engine.domain.runtime.BizObject objectExisted);
    /**
     * 更新业务对象
     * 
     * @param userId 用户id
     * @param bizObject 表单传递过来的业务对象
     * @param objectExisted 数据库存在的业务对象
     * @param options 控制参数（可选）.
     */
    void updateBizObject(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject, com.authine.cloudpivot.engine.domain.runtime.BizObject objectExisted, com.authine.cloudpivot.foundation.orm.api.model.BizObjectOptions options);
    /**
     * 保存审批意见
     * 
     * @param bizCommentModel 审批意见
     * 
     * @return 审批意见id
     */
    String saveComment(com.authine.cloudpivot.engine.api.model.runtime.BizCommentModel bizCommentModel);
    /**
     * 加载业务对象. 格式基本同createBizObjectForm. 选人控件（包括系统字段为选人控件类型）：返回值类型List, 增加"name"字段, 选人控件和系统字段是用户类型的还增加了‘imgUrl’头像字段 关联表字段返回值类型Map, 会做数据增强, 增加对应"name"字段, 格式如: {"id": "xxx1", "schemaCode": "user1", "name": "name1"} 逻辑字段输出值统一为Boolean 数字字段输出格式统一为BigDecimal 日期字段输出格式统一为java.time.Timestamp, 对应到前端JSON格式化格式: "2018-12-01 18:20:31" 短文本、长文本输出格式统一为String 附件字段输出格式统一为List>, 对应到前端JSON格式版本: [{"refId":"xxx", "name":"resource name", "fileSize": 10000, "fileExtension": ".pdf", "mimeType": "application/pdf", "creater": {"id":"xxx", "name":"xxx"}, "createdTime": "2018-12-01 18:20:31"}], 注意: 此接口不加载返回审批意见类数据，包括审批、协办和加签意见. 要获取审批意见相关数据请使用调用listWorkflowInstanceComments接口.
     * 
     * @param schemaCode 业务模型编码
     * @param objectId 业务对象id
     * @param data 预先填充的数据. 可用于第一次load时获取额外的数据（第三方预先填充）
     * 
     * @return 返回业务对象数据.
     */
    com.authine.cloudpivot.engine.domain.runtime.BizObject loadBizObject(String schemaCode, String objectId, java.util.Map<String,Object> data);
    /**
     * 创建业务对象
     * 
     * @param userId 用户id
     * @param bizObject 业务对象
     * 
     * @return 业务对象
     * @throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException
     * @throws com.authine.cloudpivot.engine.api.exceptions.ServiceException
     */
    com.authine.cloudpivot.engine.domain.runtime.BizObject createAndGetBizObject(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObject) throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException, com.authine.cloudpivot.engine.api.exceptions.ServiceException;
    /**
     * 更新业务对象(按需更新). 只会更新出现在bizObject#data里的数据项. 注意： 此接口不包含审批意见相关的数据创建和更新， 操作审批意见请使用saveComment接口.
     * 
     * @param bizObject 业务对象(更新格式基本同createBizObjectForm) 更新格式基本同createBizObjectForm 1. 子表、附件带id表示更新， 不带id表示新增，删除的记录不填充（由后端检测并执行删除）， 2. 子表数据为全量更新
     * @throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException 流程引擎运行时异常.
     * @throws com.authine.cloudpivot.engine.api.exceptions.ServiceException
     */
    void updateBizObject(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject) throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException, com.authine.cloudpivot.engine.api.exceptions.ServiceException;
    /**
     * 更新业务对象(按需更新). 只会更新出现在bizObject#data里的数据项. 注意： 此接口不包含审批意见相关的数据创建和更新， 操作审批意见请使用saveComment接口.
     * 
     * @param bizObject 业务对象.
     * @param options 控制参数（可选）.
     * @throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException 流程引擎运行时异常.
     * @throws com.authine.cloudpivot.engine.api.exceptions.ServiceException
     */
    void updateBizObject(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, com.authine.cloudpivot.foundation.orm.api.model.BizObjectOptions options) throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException, com.authine.cloudpivot.engine.api.exceptions.ServiceException;
    /**
     * 删除业务对象.
     * 
     * @param schemaCode 业务模型编码
     * @param objectId 业务对象id
     */
    void deleteBizObject(String schemaCode, String objectId);
    /**
     * 执行业务规则，返回映射的数据项数据
     * 
     * @param schemaCode 模型编码
     * @param objectId 业务对象id
     * @param bizObject 业务对象
     * @param businessRuleCode 业务规则编码
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.domain.runtime.BizObject invokeBizRule(String schemaCode, String objectId, com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, String businessRuleCode);
    /**
     * 执行自定义业务规则，返回自定义业务规则结果
     * 
     */
    Object invokeBizRule(String businessRuleCode, String schemaCode, Object object);
    /**
     * 调用自定义业务方法.
     * 
     * @param bizObject 业务对象
     * @param bizSchemaMethodCode 业务方法编码
     */
    void invokeMethod(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, String bizSchemaMethodCode);
    /**
     * 产生一个全局唯一的业务对象id.
     * 
     * @return 业务对象id
     */
    String genBizObjectId();
    /**
     * 创建业务对象.
     * 
     * @param bizObject 业务对象
     * 
     * @return 业务对象id
     * @throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException 引擎运行异常
     * @throws com.authine.cloudpivot.engine.api.exceptions.ServiceException 业务异常
     */
    String createBizObject(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject) throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException, com.authine.cloudpivot.engine.api.exceptions.ServiceException;
    /**
     * 保存并返回BO
     * 
     * @param bizObject 业务对象
     * 
     * @return 业务对象
     * @throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException 引擎运行异常
     * @throws com.authine.cloudpivot.engine.api.exceptions.ServiceException 业务异常
     */
    com.authine.cloudpivot.engine.domain.runtime.BizObject createAndGetBizObject(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject) throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException, com.authine.cloudpivot.engine.api.exceptions.ServiceException;
    /**
     * 更新BO
     * 
     * @param bizObject 业务对象
     * @throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException 引擎运行异常
     * @throws com.authine.cloudpivot.engine.api.exceptions.ServiceException 业务异常
     */
    void modifiedBizObject(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject) throws com.authine.cloudpivot.engine.service.runtime.EngineRuntimeException, com.authine.cloudpivot.engine.api.exceptions.ServiceException;
    /**
     * 更新BO
     * 
     * @param bizObject 业务对象
     * @param isGet 是否需要返回bizObject TODO
     */
    void modifyBizObject(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, Boolean isGet);
    /**
     * 执行查询集合业务方法
     * 
     * @param bizObjectQueryObject 查询条件
     * @param bizMethodMappingModel 模型方法
     * 
     * @return 业务方法
     */
    com.authine.cloudpivot.engine.component.query.api.Page doInvokeMethodForCollection(com.authine.cloudpivot.foundation.orm.api.model.BizObjectQueryObject bizObjectQueryObject, com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel bizMethodMappingModel);
    /**
     * 单纯查询业务对象模型里面的属性不关联业务方法
     * 
     * @param bizObjectQueryObject 查询条件
     * 
     * @return 业务对象数据
     */
    com.authine.cloudpivot.engine.component.query.api.Page<java.util.Map<String,Object>> queryBizObjectsWithNoBind(com.authine.cloudpivot.foundation.orm.api.model.BizObjectQueryObject bizObjectQueryObject);
    /**
     * 业务对象数据查询.
     * 
     * @param bizObjectQueryObject 查询方法
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.component.query.api.Page<java.util.Map<String,Object>> queryBizObjects(com.authine.cloudpivot.foundation.orm.api.model.BizObjectQueryObject bizObjectQueryObject);
    /**
     * 查询业务对象id.
     * 
     * @param bizObjectQueryObject 业务对象动态查询对象
     * 
     * @return 业务对象id集合
     */
    java.util.List<String> queryBizObjectIds(com.authine.cloudpivot.foundation.orm.api.model.BizObjectQueryObject bizObjectQueryObject);
    /**
     * 删除业务对象的流程信息
     * 
     * @param objectId 业务对象id
     */
    void deleteObjectWorkFlow(String objectId);
    /**
     * 统计指定业务模型下业务对象总数
     * 
     * @param schemaCode 业务模型编码
     * 
     * @return 业务对象数量
     */
    long countBizObject(String schemaCode);
    /**
     * 调用自定义业务方法.
     * 
     * @param schemaCode 业务模型编码
     * @param objectId 业务对象id
     * @param bizSchemaMethodCode 业务方法编码
     */
    void invokeMethod(String schemaCode, String objectId, String bizSchemaMethodCode);
    /**
     * 调用自定义业务方法.
     * 
     * @param bizObject 业务对象
     * @param methodMappingModel 方法映射
     * 
     * @return 业务对象
     */
    com.authine.cloudpivot.engine.domain.runtime.BizObject invokeMethod(com.authine.cloudpivot.engine.domain.runtime.BizObject bizObject, com.authine.cloudpivot.engine.api.model.bizmodel.BizMethodMappingModel methodMappingModel);
    /**
     * 批量插入资源记录
     * 
     * @param attachmentModelList 资源信息
     * 
     * @return 插入数量
     */
    Integer insertAttachments(java.util.List<com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel> attachmentModelList);
    /**
     * 关联查询
     * 
     * @param bizObjectQueryRelationModel 关联查询对象
     * 
     * @return 业务对象信息
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> relationQuery(com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryRelationModel bizObjectQueryRelationModel);
    /**
     * 判断业务对象是否存在
     * 
     * @param schemaCode 模型编码
     * @param ids 业务对象id集合
     * 
     * @return Map> true：存在，false：不存在
     */
    java.util.Map<Boolean,java.util.Set<String>> checkDataExist(String schemaCode, java.util.List<String> ids);
    /**
     * 批量校验树形模型数据循环依赖
     * 
     * @param data 业务数据
     * @param schemaCode 模型编码
     * 
     * @return 有问题的数据信息
     */
    java.util.List<java.util.Map<String,Object>> batchCheckTreeCircularRef(java.util.List<java.util.Map<String,Object>> data, String schemaCode);
    /**
     * 树形模型-查询父节点、爷爷节点的id
     * 
     * @param schemaCode 模型编码
     * @param objectId 数据id
     * 
     * @return 父节点id集合
     */
    java.util.List<String> getAllTreeParentIds(String schemaCode, String objectId);
    /**
     * 比较业务对象某个数据是否变化
     * 
     * @param oldValue 业务数据旧值
     * @param newValue 业务数据新值
     * @param propertyType 数据项类型
     * 
     * @return true：相等；false：不相等
     */
    boolean compareObject(Object oldValue, Object newValue, com.authine.cloudpivot.engine.enums.type.BizPropertyType propertyType);
    /**
     * 获取表单数据
     * 
     * @param userId 用户id
     * @param queryData 查询条件
     * @param isExport 导入数据
     * @param isOwner 是否拥有者
     * 
     * @return 表单数据集合
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryBizObjects(String userId, com.authine.cloudpivot.engine.api.model.bizmodel.QueryDataModel queryData, Boolean isExport, Boolean isAuthFilter, Boolean isOwner);
    /**
     * 获取关联查询/反关联列表数据信息
     * 
     * @param userId 用户id
     * @param queryData 查询条件
     * @param isExport 导入数据
     * @param isOwner 是否拥有者
     * 
     * @return 表单数据集合
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryBizObjectsForRelation(String userId, com.authine.cloudpivot.engine.api.model.bizmodel.QueryDataModel queryData, Boolean isExport, Boolean isAuthFilter, Boolean isOwner);
    /**
     * 获取表单默认视图编码
     * 
     * @param schemaCode 模型编码
     * @param isMobile 是否为移动端
     * 
     * @return 视图编码
     */
    String getQueryCodeFromQuery(String schemaCode, boolean isMobile);
    /**
     * 获取关联查询/反关联查询条件对象
     * 
     * @param userId 用户id
     * @param queryDataVO 查询数据结果
     * @param bizQueryModel 列表详细信息
     * @param isAuthFilter 是否权限查询
     * @param isOwner 拥有者修改时调用查找权限时用的字段
     * @param isRelation 是否为关联查询/反关联查询条件对象
     * 
     * @return 查询条件
     */
    com.authine.cloudpivot.engine.api.model.runtime.BizObjectQueryModel getBizObjectQuery(String userId, com.authine.cloudpivot.engine.api.model.bizmodel.QueryDataModel queryDataVO, com.authine.cloudpivot.engine.api.model.bizquery.BizQueryModel bizQueryModel, Boolean isAuthFilter, Boolean isOwner, boolean isRelation);
    /**
     * 获取导出的数据bizObjects
     * 
     * @param userId 用户id
     * @param queryData 查询数据结果
     * @param isExport 是否导入
     * @param isAuthFilter 是否权限查询
     * @param properties 数据项信息
     * @param columns 展示字段信息
     * @param childNumberFormat 子表数值格式
     * 
     * @return 业务数据
     */
    com.authine.cloudpivot.engine.component.query.api.Page<com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel> queryExportData(String userId, com.authine.cloudpivot.engine.api.model.bizmodel.QueryDataModel queryData, Boolean isExport, Boolean isAuthFilter, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> properties, java.util.List<com.authine.cloudpivot.engine.api.model.bizquery.BizQueryColumnModel> columns, java.util.Map<String,java.util.Map<String,Object>> childNumberFormat);
    /**
     * 列表数据重新导入
     * 
     * @param operationResult 导入结果
     * 
     * @return 导入结果
     */
    com.authine.cloudpivot.engine.api.model.importData.FileOperationResult secondImportData(com.authine.cloudpivot.engine.api.model.importData.FileOperationResult operationResult);
    /**
     * 处理关联数据
     * 
     * @param userId 用户id
     * @param bizPropertyModelList 数据项信息
     * @param data 业务数据信息
     * @param publishedAttributesJson 表单配置大json
     */
    void parseRelevanceData(String relevanceInfo, String userId, java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.BizPropertyModel> bizPropertyModelList, java.util.Map<String,Object> data, String publishedAttributesJson);
    /**
     * 判断父节点是否属于子孙节点
     * 
     * @param levelPropertyCode 模型的层级编码
     * @param bizObjectId 业务数据id
     * @param parentLevelPropertyValue 父级值
     * @param schemaCode 模型编码
     */
    boolean checkParentNodeIsChildNode(String levelPropertyCode, String bizObjectId, String parentLevelPropertyValue, String schemaCode);
    /**
     * 获取子表数据
     * 
     * @param userId 用户id
     * @param queryDataModel 查询条件
     * 
     * @return 子表分页数据
     */
    com.authine.cloudpivot.engine.component.query.api.Page<java.util.Map<String,Object>> queryChildBizObjects(String userId, com.authine.cloudpivot.engine.api.model.bizmodel.QueryDataModel queryDataModel);
    void parseQuoteDatas(String schemaCode, java.util.Map<String,Object> param);
    /**
     * 转换BizObjectModel到BizObject
     * 
     */
    com.authine.cloudpivot.engine.domain.runtime.BizObject initBizObject(String userId, com.authine.cloudpivot.engine.api.model.runtime.BizObjectModel bizObjectModel);
}
