// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 业务集成，包含目录、业务服务、业务方法
 * 
 * @author LuoJingHua
 */
public interface BizServiceFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 新增目录
     * 
     * @param name 目录名称
     * 
     * @return 目录
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceCategoryModel addBizServiceCategory(String name);
    /**
     * 保存目录
     * 
     * @param categoryModel 目录
     * 
     * @return 目录
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceCategoryModel saveBizServiceCategory(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceCategoryModel categoryModel);
    /**
     * 根据目录id更新目录名称
     * 
     * @param categoryId 目录id
     * @param name 目录名称
     * 
     * @return true成功/false失败
     */
    Boolean updateBizServiceCategory(String categoryId, String name);
    /**
     * 根据目录id 删除目录
     * 
     * @param categoryId 目录id
     * 
     * @return true成功/false失败
     */
    Boolean removeBizServiceCategory(String categoryId);
    /**
     * 获取集成目录列表
     * 
     * @return 目录列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceCategoryModel> getBizServiceCategories();
    /**
     * 获取服务目录
     * 
     * @param categoryId 目录Id
     * 
     * @return 集成服务目录
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceCategoryModel getByServiceCategoryId(String categoryId);
    /**
     * 获取数据源目录
     * 
     * @param categoryId 目录Id
     * 
     * @return 数据源目录
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceCategoryModel getByDataSourceCategoryId(String categoryId);
    /**
     * 新增业务服务
     * 
     * @param bizServiceModel 业务服务对象
     * 
     * @return 业务服务
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceModel addBizService(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceModel bizServiceModel);
    /**
     * 更新业务服务
     * 
     * @param bizServiceModel 业务服务对象
     * 
     * @return true成功/false失败
     */
    Boolean updateBizService(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceModel bizServiceModel);
    /**
     * 根据业务服务id删除业务服务
     * 
     * @param serviceId 业务服务id
     * 
     * @return true成功/false失败
     */
    Boolean removeBizService(String serviceId);
    /**
     * 根据id 获取业务集成详情
     * 
     * @param serviceId 业务服务id
     * 
     * @return 业务服务
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceModel getBizService(String serviceId);
    /**
     * 根据业务服务编码获取业务
     * 
     * @param code 业务服务编码
     * 
     * @return 业务服务
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceModel getBizServiceByCode(String code);
    /**
     * 根据目录id 获取业务集成列表
     * 
     * @param categoryId 目录id
     * 
     * @return 业务服务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceModel> getBizServices(String categoryId);
    /**
     * 通过目录id和创建人id查询集成服务列表
     * 
     * @param categoryId 目录id
     * @param userId 创建人id，用户id
     * 
     * @return 业务服务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceModel> getBizServicesByUserId(String categoryId, String userId);
    /**
     * 获取业务集成的头部列表信息
     * 
     * @return 业务方法头部信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceHeaderModel> getBizServiceHeaders();
    /**
     * 获取业务集成的头部列表信息
     * 
     * @param userIds 共享用户id，多个用户逗号隔开
     * 
     * @return 业务方法头部信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceHeaderModel> getBizServiceHeadersByUserIds(String userIds);
    /**
     * 获取业务集成适配器的配置
     * 
     * @return AdapterConfigParam 对象的json字符串
     */
    String getBizServiceAdapterConfig();
    /**
     * 新增业务集成方法
     * 
     * @param bizServiceMethodModel 业务方法对象
     * 
     * @return 业务方法
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel addBizServiceMethod(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel bizServiceMethodModel);
    /**
     * 批量新增业务集成方法
     * 
     * @param bizServiceMethodModelList 业务方法对象
     * 
     * @return 业务方法
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel> addBizServiceMethodBatch(java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel> bizServiceMethodModelList);
    /**
     * 更新业务集成方法
     * 
     * @param bizServiceMethodModel 业务方法对象
     * 
     * @return true成功/失败false
     */
    Boolean updateBizServiceMethod(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel bizServiceMethodModel);
    /**
     * 删除业务集成方法
     * 
     * @param methodId 业务方法id
     * 
     * @return true成功/失败false
     */
    Boolean removeBizServiceMethod(String methodId);
    /**
     * 根据方法id 获取业务集成方法详情
     * 
     * @param methodId 业务方法id
     * 
     * @return 业务方法
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel getBizServiceMethod(String methodId);
    /**
     * 根据业务集成编码查询方法列表
     * 
     * @param serviceCode 业务服务编码
     * 
     * @return 业务方法列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel> getBizServiceMethods(String serviceCode);
    /**
     * 根据业务集成编码查询方法列表(静态方法)
     * 
     * @param serviceCode 业务服务编码
     * 
     * @return 业务方法列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel> getStaticBizServiceMethods(String serviceCode);
    /**
     * 根据业务集成编码查询方法
     * 
     * @param serviceCode 业务服务编码
     * 
     * @return 业务服务
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel getBizServiceMethodByCode(String serviceCode, String methodCode);
    /**
     * 根据业务集成编码查询方法（静态数据）
     * 
     * @param serviceCode 业务服务编码
     * @param methodCode 业务方法编码
     * 
     * @return 业务方法
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel getStaticBizServiceMethodByCode(String serviceCode, String methodCode);
    /**
     * 运行业务集成方法是否成功
     * 
     * @param serviceCode 业务服务编码
     * @param serviceMethodCode 业务方法编码
     * @param testInputParametersMap 输入参数{key:value}
     */
    java.util.Map<String,Object> testBizServiceMethod(String serviceCode, String serviceMethodCode, java.util.Map<String,Object> testInputParametersMap);
    /**
     * 根据业务服务编码重新加载服务
     * 
     * @param serviceCode 业务服务编码
     * 
     * @return 业务服务列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel> refresh(String serviceCode);
    /**
     * 获取所有业务数据连接池
     * 
     * @return 业务数据连接池列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel> getBizDbConnPoolList();
    /**
     * 获取业务集成数据库适配器所支持的数据库类型
     * 
     * @return 数据库类型列表
     */
    java.util.List<String> getBizDbConnPoolDbTypeList();
    /**
     * 获取业务集成数据库适配器所支持的其它数据源类型
     * 
     * @return 其它数据源类型列表
     */
    java.util.List<String> getBizDsConnPoolDsTypeList();
    /**
     * 根据id获取数据源连接池详情
     * 
     * @param connPoolId 数据源连接池Id
     * 
     * @return 数据源连接池详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel getBizDbConnPoolById(String connPoolId);
    /**
     * 根据code获取数据源连接池详情
     * 
     * @param code 数据源连接池编码
     * 
     * @return 数据源连接池详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel getBizDbConnPoolByCode(String code);
    /**
     * 新增数据源连接池
     * 
     * @param bizDbConnPoolModel 数据源连接池详情
     * 
     * @return 数据源连接池详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel addBizDbConnPool(com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel bizDbConnPoolModel);
    /**
     * 更新数据源连接池
     * 
     * @param bizDbConnPoolModel 数据源连接池详情
     * 
     * @return 数据源连接池详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel updateBizDbConnPool(com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel bizDbConnPoolModel);
    /**
     * 根据目录id删除数据源连接池
     * 
     * @param connPoolId 数据源连接池Id
     * 
     * @return true/false
     */
    Boolean removeBizDbConnPool(String connPoolId);
    /**
     * 根据目录id删除数据源连接池
     * 
     * @param bizDbConnPoolModel 数据源连接池model
     * 
     * @return true/false
     */
    Boolean removeBizDbConnPool(com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel bizDbConnPoolModel);
    /**
     * 根据连接池code获取对应库里面的所有表
     * 
     * @param connPoolCode 数据库连接池编码
     * 
     * @return 数据库表名列表
     */
    java.util.List<String> getTableNamesByDbConnPoolCode(String connPoolCode, Integer page, Integer size, String keyword);
    /**
     * 根据连接池code获取对应库里面的所有表
     * 
     * @param connPoolCode 数据库连接池编码
     * @param tableName 数据库表名
     * 
     * @return 数据库表中列名列表
     */
    java.util.List<String> getTableColumnByDbConnPoolCodeAndTableName(String connPoolCode, String tableName);
    /**
     * 根据集成服务code获取对应库里面的所有表
     * 
     * @param serviceCode 集成服务编码
     * @param page 页数
     * @param size 每页条目数
     * @param keyword 查询关键字
     * 
     * @return 数据库表名列表
     */
    java.util.List<String> getTableNamesByServiceCode(String serviceCode, Integer page, Integer size, String keyword);
    /**
     * 根据集成服务code获取对应库里面的所有表
     * 
     * @param serviceCode 集成服务编码
     * 
     * @return 数据库表名列表
     */
    java.util.List<String> getTableColumnByServiceCodeAndTableName(String serviceCode, String tableName);
    /**
     * 根据name或code查询连接池
     * 
     * @param key 查询关键字
     * 
     * @return 连接池详情列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel> getBizDbConnPoolListByCodeOrName(String key);
    /**
     * 根据servicecode获取数据源连接池详情
     * 
     * @param serviceCode 集成服务编码
     * 
     * @return 连接池详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel getBizDbConnPoolByBizServiceCode(String serviceCode);
    /**
     * 根据集成服务code获取对应库里面的所有表
     * 
     * @param serviceCode 集成服务编码
     * @param tableName 表名
     * 
     * @return 主键
     */
    java.util.List<String> getTablePrimaryKeyByServiceCodeAndTableName(String serviceCode, String tableName);
    /**
     * 新增目录
     * 
     * @param name 目录名称
     * 
     * @return 目录
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceCategoryModel addBizDatasourceCategory(String name);
    /**
     * 保存数据源目录
     * 
     * @param categoryModel 目录
     * 
     * @return 目录
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceCategoryModel saveBizDatasourceCategory(com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceCategoryModel categoryModel);
    /**
     * 根据目录id更新目录名称
     * 
     * @param categoryId 目录id
     * @param name 目录名称
     * 
     * @return true成功/false失败
     */
    Boolean updateBizDatasourceCategory(String categoryId, String name);
    /**
     * 根据目录id 删除目录
     * 
     * @param categoryId 目录id
     * 
     * @return true成功/false失败
     */
    Boolean removeBizDatasourceCategory(String categoryId);
    /**
     * 获取集成目录列表
     * 
     * @return 目录列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceCategoryModel> getBizDatasourceCategories();
    /**
     * 新增数据源集成方法
     * 
     * @param bizDatasourceMethodModel 新增数据源集成方法
     * 
     * @return 数据源集成方法
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel addBizDataSourceMethod(com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel bizDatasourceMethodModel);
    /**
     * 更新数据源集成方法
     * 
     * @param bizDatasourceMethodModel 更新数据源集成方法
     * 
     * @return true成功/失败false
     */
    Boolean updateBizDatasourceMethod(com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel bizDatasourceMethodModel);
    /**
     * 删除数据源集成方法
     * 
     * @param methodId 业务方法id
     * 
     * @return true成功/失败false
     */
    Boolean removeBizDatasourceMethod(String methodId);
    /**
     * 根据id获取数据源集成方法详情
     * 
     * @param methodId 方法id
     * 
     * @return 数据源集成方法详情
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel getBizDatasourceMethod(String methodId);
    /**
     * 根据数据源目录Id查询方法列表
     * 
     * @param categoryId 数据源目录Id
     * 
     * @return 数据源集成方法列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel> getBizDatasourceMethodList(String categoryId);
    /**
     * 通过目录id和创建人id查询报表数据源列表
     * 
     * @param categoryId 目录id
     * @param userId 创建人id，用户id
     * 
     * @return 数据源集成方法列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel> getBizDatasourceMethodsByUserId(String categoryId, String userId);
    /**
     * 根据数据源集成方法编码查询方法
     * 
     * @param methodCode 数据源集成方法编码
     * 
     * @return 数据源集成方法列表
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel getBizDatasourceMethodByCode(String methodCode);
    /**
     * 根据reportObjectId查询
     * 
     */
    com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel getBizDataSourceMethodByReportObjectId(String reportObjectId);
    /**
     * 运行数据源集成方法是否成功
     * 
     * @param bizDatasourceMethodModel 数据源集成方法详情
     * @param testInputParametersMap 传入参数
     * 
     * @return 数据源集成方法运行返回
     */
    java.util.Map<String,Object> testBizDatasourceMethod(com.authine.cloudpivot.engine.api.model.bizservice.BizDatasourceMethodModel bizDatasourceMethodModel, java.util.Map<String,Object> testInputParametersMap);
    /**
     * bizServiceMethodNotify
     * 
     * @param bizServiceMethodModel 业务方法对象
     * 
     * @return BizNotifyResponse列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizNotifyResponse> bizServiceMethodNotifyChange(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel bizServiceMethodModel);
    /**
     * bizServiceMethodNotify
     * 
     * @param bizServiceMethodModel 业务方法对象
     * 
     * @return BizNotifyResponse列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizNotifyResponse> bizServiceMethodNotifyDelete(com.authine.cloudpivot.engine.api.model.bizservice.BizServiceMethodModel bizServiceMethodModel);
    /**
     * getDataTableSql
     * 
     * @param serviceCode 集成服务编码
     * @param tableName 表名
     * 
     * @return DataTable生成的sql列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.DataTableSqlModel> getDataTableSql(String serviceCode, String tableName);
    /**
     * listLocationTypes 查询应用位置类型
     * 
     * @return 应用位置类型列表
     */
    java.util.List<java.util.Map<String,Object>> listLocationTypes();
    /**
     * listParamTypes 查询方法参数类型
     * 
     * @return 参数类型列表
     */
    java.util.List<java.util.Map<String,Object>> listParamTypes();
    /**
     * listHttpTypes 查询http请求类型
     * 
     * @return http请求类型详情
     */
    java.util.Map<String,java.util.List<java.util.Map<String,Object>>> listHttpTypes();
    /**
     * 批量更新业务规则分组
     * 
     */
    java.util.Map<String,String> bizServiceGroupBatchUpdate(java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizServiceCategoryModel> categoryModelList);
    /**
     * 数据源的批量更新保存
     * 
     * 
     * @return boolean
     */
    boolean bizServiceConnectionPoolBatchUpdate(java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.BizDatabaseConnectionPoolModel> connectionPoolModels);
    /**
     * 根据code获取数据源连接池解密后密文
     * 
     * @param code 数据源连接池编码
     * 
     * @return 数据源连接池连接解密后密文
     */
    String getBizDbConnPoolPasswordDecodeByCode(String code);
    /**
     * 根据connPoolCode,连接池type及参数获取BaseDataSourceService
     * 
     * @param connPoolCode 数据源连接池编码
     * @param type 数据源连接池类型
     * @param params 连接池参数(json化)
     * 
     * @return 数据源连接池BaseDataSourceService
     */
    com.authine.cloudpivot.engine.spi.datasource.BaseDataSourceService getDatasourceService(String connPoolCode, String type, String params);
    /**
     * 处理集成方法至标准格式(soap等不存在inputParameters的需要自行处理)
     * 
     * @param type 标准格式类别
     * @param inputParameters 集成方法参数描述
     * @param args 集成方法参数map
     * 
     * @return 处理完成后的集成方法参数map
     */
    java.util.Map<String,Object> getFinalArgs(com.authine.cloudpivot.engine.api.model.bizservice.FinalParamType type, java.util.List<com.authine.cloudpivot.engine.api.model.bizservice.ParameterModel> inputParameters, java.util.Map<String,Object> args);
}
