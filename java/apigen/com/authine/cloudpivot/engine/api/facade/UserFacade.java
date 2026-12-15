// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 根据name或userName模糊匹配查询用户id列表
 * 
 */
public interface UserFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据name或userName模糊匹配查询用户id列表
     * 
     */
    java.util.List<String> listIdByNameLikeOrUsernameLike(String name);
    /**
     * 根据id列表和用户状态统计该条件下的用户个数
     * 
     */
    int countByStatusAndIdIn(com.authine.cloudpivot.engine.enums.status.UserStatus status, java.util.List<String> ids);
    /**
     * 根据id获取用户信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel get(String id);
    /**
     * 根据id列表获取用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> listByIdList(java.util.List<String> idList);
    /**
     * 条件分页查询用户
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserModel> pageByCondition(String userName, java.util.List<String> userIds, java.util.List<String> deptIds, java.util.List<String> roleIds, org.springframework.data.domain.Pageable pageable);
    /**
     * 根据部门id查询该部门下的用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> listByDeptIdList(java.util.List<String> deptIdList);
    /**
     * 根据部门id查询该部门下的用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> listByDeptId(String deptId);
    /**
     * 查询部门id下的用户id列表
     * 
     */
    java.util.List<String> listIdByDeptId(String departmentId, Boolean recursive);
    /**
     * 根据角色id查询用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> listByRoleId(String roleId);
    /**
     * 查询部门id下定量的id列表
     * 
     */
    java.util.List<String> listLimitIdByDeptId(String departmentId, Boolean recursive, Integer limit);
    /**
     * 根据角色查询用户列表
     * 
     */
    java.util.List<String> listIdByUserIdsAndRoleCode(java.util.List<String> userIds, String roleCode, Boolean isDeleted);
    /**
     * 查询用户的主管列表
     * 
     */
    java.util.List<String> listManagerIdByUserId(String userId, Boolean isDeleted);
    /**
     * 查询父部门主管id
     * 
     */
    String getParentDeptManagerIdByUserId(String userId, Boolean isDeleted);
    /**
     * 判断记录是否存在
     * 
     */
    Boolean existRecord(String id);
    /**
     * 流程参与者获取用户主管
     * 
     */
    java.util.List<String> listWorkflowManagerByUserId(String userId, String originator, String noSupervisor, String initiator);
    /**
     * 流程参与者获取部门主管
     * 
     */
    java.util.List<String> listWorkflowManagerByDeptId(String deptId, String originator, String noSupervisor, String initiator);
    /**
     * 根据用户id与corpId获取用户信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getByUserIdAndCorpId(String userId, String corpId);
    /**
     * 查询所有在职用户
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> findAllExceptDeleted();
    /**
     * 更新用户信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel update(com.authine.cloudpivot.engine.api.model.organization.UserModel userModel);
    /**
     * 查询角色下管理包含部门的用户id列表
     * 
     */
    java.util.List<String> listUserIdByRoleCodeWithScope(java.util.List<String> departmentIds, String roleCode, Boolean isDeleted);
    /**
     * 查询固定数量部门主管id
     * 
     */
    java.util.List<String> listLevelDeptManagerId(java.util.List<String> userIds, java.util.List<String> deptIds, Integer level, Boolean isDeleted);
    /**
     * 查询部门主管id
     * 
     */
    java.util.List<String> listReverseLevelRecurseManagerId(java.util.List<String> userIds, java.util.List<String> deptIds, Integer level, Boolean isDeleted);
    /**
     * 查询多级父部门主管
     * 
     */
    java.util.List<String> listManagerId(java.util.List<String> deptIds, java.util.List<String> userIds, int level);
    /**
     * 根据班级或学生查询教师用户id列表
     * 
     */
    java.util.List<String> listTeacherIdByClassOrStudent(java.util.List<String> deptIds, java.util.List<String> userIds);
    /**
     * 查询多级直属主管用户id
     * 
     */
    String getLevelDirectManagerId(String userId, String deptId, Integer level);
    /**
     * 查询在职用户数量
     * 
     */
    int countEnableUsersByDeptId(String deptId);
    /**
     * 查询在职用户
     * 
     */
    java.util.List<String> listEnableUserIdsByDeptIdAndUserIds(String deptId, java.util.List<String> userIds);
    /**
     * 根据用户状态和id列表查询用户
     * 
     */
    java.util.List<String> listIdsByStatusAndIdIn(com.authine.cloudpivot.engine.enums.status.UserStatus status, java.util.List<String> userIds);
    /**
     * 查询用户总数
     */
    Integer getTotalNum();
    /**
     * 查询用户主管列表
     * 
     */
    java.util.List<String> listManagersOfUser(String userId, Boolean isDeleted);
    /**
     * 是否外部用户
     * 
     */
    Boolean isExternalUser(String userId);
    /**
     * 保存用户意见
     * 
     */
    void saveCommonComment(com.authine.cloudpivot.engine.api.model.runtime.CommonCommentModel commonCommentModel);
    /**
     * 更新组织id
     * 
     */
    void updateCorpId(String oldId, String corpId);
    /**
     * 清理缓存
     */
    void cleanCache();
    /**
     * 根据名称查询用户
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserModel> listByNameLikeOrUsernameLike(String creater);
    /**
     * 根据用户账号查询第一个用户
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getFirstByUserName(String param);
    /**
     * 根据手机号查询第一个用户
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getFirstByMobile(String param);
    /**
     * 查询主组织id
     */
    String getMainCorpId();
    /**
     * 根据用户账号与组织id查询用户
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getByUsernameAndCorpId(String param, String corpId);
    /**
     * 根据手机号与组织id查询用户信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getByMobileAndCorpId(String param, String corpId);
    /**
     * 根据关联id与组织id查询用户信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserModel getBySourceIdAndCorpId(String sourceId, String corpId);
    /**
     * 查询用户可交接信息记录
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizmodel.UserTransferInfoBO> pageUserTransferInfo(String currentUserId, String deptId, String userName, String roleId, com.authine.cloudpivot.engine.enums.type.UserWorkStatus userWorkStatus, int pageNumber, int pageSize);
    /**
     * 分页查询交接记录
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.bizmodel.UserTransferRecordBO> pageUserTransferRecord(com.authine.cloudpivot.engine.api.model.bizmodel.UserTransferRecordQueryBO userTransferRecordQueryBO);
    /**
     * 查询交接记录详情
     * 
     */
    com.authine.cloudpivot.engine.api.model.bizmodel.UserTransferDetailBO getUserTransferDetail(String recordId);
    /**
     * 保存交接记录
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserTransferRecordModel saveUserTransferRecord(com.authine.cloudpivot.engine.api.model.organization.UserTransferRecordModel userTransferRecordModel);
    /**
     * 保存交接记录详情
     * 
     */
    void saveUserTransferDetail(com.authine.cloudpivot.engine.api.model.organization.UserTransferDetailModel model);
    /**
     * 检查用户是否存在可交接记录
     * 
     */
    boolean checkUserTransferData(String userId);
    /**
     * 查询导出用户列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.bizmodel.UserExportDetailBO> listUserExportDetail(String deptId, java.util.List<String> userIdList);
    java.util.List<String> getIdsByStatusAndIdIn(com.authine.cloudpivot.engine.enums.status.UserStatus enable, java.util.List<String> userIds);
    com.authine.cloudpivot.engine.api.model.organization.UserModel findSuperAdmin();
}
