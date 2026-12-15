// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * license相关接口
 * 
 * @author chenhao
 */
public interface LicenseFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 获取license剩余天数
     * 
     * @return 剩余天数
     */
    int licenseExpired();
    /**
     * 获取license基本信息
     * 
     * @return license信息
     */
    com.authine.cloudpivot.engine.api.model.license.LicenseInfoModel licenseInfo();
    /**
     * license授权变更
     * 
     * @param machineCode 机器码
     * 
     * @return true/false
     */
    boolean notifyLicenseChanged(String machineCode);
    /**
     * 删除所有license
     * 
     * @return true/false
     */
    boolean deleteAll();
    /**
     * batchSave license
     * 
     * @param licensePermList 授权信息列表
     * 
     * @return true/false
     */
    boolean batchSave(java.util.List<com.authine.cloudpivot.engine.api.model.license.LicensePermModel> licensePermList);
    /**
     * 根据授权类型获取授权信息请
     * 
     * @param bizType 授权类型
     * 
     * @return 授权信息列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.license.LicensePermModel> findByBizType(com.authine.cloudpivot.engine.enums.status.LicensePermBizType bizType);
    /**
     * 根据开关统计用户数
     * 
     * @return 授权用户数
     */
    int countEnabledUserNum();
    /**
     * 授权管理开关是否打开
     * 
     * @return true/false
     */
    boolean getLicensePermGateway();
    /**
     * 检查用户是否被授权
     * 
     * @param userId 用户Id
     * 
     * @return true/false
     */
    boolean checkUserOfAuthority(String userId);
    /**
     * 检查用户是否被授权
     * 
     * @param authUsers 授权用户
     * @param authDeparts 授权部门
     * @param authRoles 授权角色
     * 
     * @return 授权用户数
     */
    int countPermUserNum(java.util.List<String> authUsers, java.util.List<String> authDeparts, java.util.List<String> authRoles);
    /**
     * 检查用户是否被授权
     * 
     * @param userIds 用户Id列表
     * 
     * @return {key: 用户Id, value: true/false}
     */
    java.util.Map<String,Boolean> usersOfAuthority(java.util.List<String> userIds);
    /**
     * 获取授权方式
     * 
     * @return PermLicenseMode
     */
    com.authine.cloudpivot.engine.enums.type.PermLicenseMode getPermLicenseMode();
    /**
     * 过滤未授权的用户
     * 
     * @param userIds 用户Id列表
     */
    java.util.List<String> filterAuthUser(java.util.List<String> userIds);
    /**
     * 获取固定机器码
     */
    java.util.List<String> getFixedMachineCode();
    /**
     * 获取动态机器码
     */
    java.util.List<String> getDynamicMachineCode();
    /**
     * 添加登录授权用户/部门/角色
     * 
     * @param createLicensePermModel 新增授权数据
     * 
     * @return true/false
     */
    boolean addLicensePerm(com.authine.cloudpivot.engine.api.model.permission.CreateLicensePermModel createLicensePermModel);
    /**
     * 根据授权类型查询授权数据
     * 
     * @param bizType 授权类型
     * 
     * @return 授权类型列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.license.LicensePermModel> findLicensePermByBizType(com.authine.cloudpivot.engine.enums.status.LicensePermBizType bizType);
    /**
     * 根据licenseKey获取license基本信息
     * 
     * @return license信息
     */
    com.authine.cloudpivot.engine.api.model.license.LicenseInfoModel licenseInfo(String licenseKey);
    /**
     * 使用提供的licenseKey初始化license信息
     * 
     * @param licenseKey 加密的license信息
     * 
     * @return 是否加载成功
     */
    boolean saveLicenseInfo(String licenseKey);
}
