// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 根据部门id获取所有上级部门至跟部门的部门id
 * 
 */
public interface DepartmentFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据部门id获取所有上级部门至跟部门的部门id
     * 
     */
    java.util.List<String> listAllParentId(String departmentId);
    /**
     * 根据部门id获取所有上级部门至跟部门的部门id
     * 
     */
    java.util.List<String> listAllParentId(java.util.List<String> departmentIds);
    /**
     * 根据部门id获取所有上级部门至跟部门的部门id
     * 
     */
    java.util.List<String> listAllParentId(String departmentId, Boolean isDeleted);
    /**
     * 根据用户id获取所属的部门列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listByUserId(String userId);
    /**
     * 根据部门id获取所有上级部门至跟部门的部门列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listAllParent(String departmentId);
    /**
     * 根据id查询部门信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel get(String id);
    /**
     * 根据queryCode列表查询部门信息
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listByQueryCodes(java.util.List<String> queryCodeList, Boolean isDeleted);
    /**
     * 根据queryCode列表查询部门信息
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listByQueryCodes(java.util.List<String> queryCodeList);
    /**
     * 根据部门id查询子部门列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listChildByDeptId(String departmentId, Boolean recursive, Boolean isDeleted);
    /**
     * 根据id列表查询部门列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listByIdList(java.util.List<String> idList);
    /**
     * 查询部门主管id
     * 
     */
    java.util.List<String> listManagerId(String deptId);
    /**
     * 查询部门主管id
     * 
     */
    java.util.List<String> listManagerId(String deptId, Boolean isDeleted);
    /**
     * 从当前节点向上获取最近一级部门主管id
     * 
     */
    java.util.List<String> listLaterManagerId(String deptId, Boolean isDeleted);
    /**
     * 判断记录是否存在
     * 
     */
    Boolean existRecord(String id);
    /**
     * 查询所有部门列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listAll(Boolean isDeleted);
    /**
     * 查询用户的部门用户关系列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> listDeptUserByUserId(String userId);
    /**
     * 根据部门列表查询部门用户关系列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> listDeptUserByDeptIn(java.util.List<String> deptIds);
    /**
     * 根据用户列表查询部门用户关系列表
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentUserModel> listDeptUserByUserIn(java.util.List<String> userIds);
    /**
     * 保存选人控件权限域详情
     * 
     */
    com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel saveSelectionScope(com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel scopeModel);
    /**
     * 获取选人控件权限域详情
     * 
     */
    com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel getSelectionScope(String departmentId);
    /**
     * 获取选人控件权限域详情
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.permission.SelectionScopeModel> listSelectionScopeByDeptIdList(java.util.List<String> deptIdList);
    /**
     * 删除选人控件权限域
     * 
     */
    boolean deleteSelectionScope(String departmentId);
    /**
     * 查询组织的根部门
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel getCorpRootDepartment(String corpId);
    /**
     * 获取部门的部门树列表
     * 
     */
    String getDeptPath(String deptId);
    /**
     * 查询子部门
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listByParentId(String parentId);
    /**
     * 查询子部门
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listByParentId(String parentId, boolean isDeleted);
    /**
     * 保存部门
     * 
     */
    void saveWithoutCheck(com.authine.cloudpivot.engine.api.model.organization.DepartmentModel department);
    /**
     * 更新部门
     * 
     */
    void update(com.authine.cloudpivot.engine.api.model.organization.DepartmentModel departmentModel);
    /**
     * 更新组织id
     * 
     */
    void updateCorpId(String oldId, String corpId);
    /**
     * 清除缓存
     */
    void cleanCache();
    /**
     * 查询所有组织的跟部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listAllCorpRootDepartments();
    /**
     * 删除部门
     * 
     */
    void delete(String id);
    /**
     * 查询部门的根部门列表
     * 
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel>> mapParentDept(java.util.List<String> deptIdList);
    /**
     * 查询用户主部门的部门树列表
     * 
     */
    java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel>> mapUserMainParentDept(java.util.List<String> userIdList);
    /**
     * 查询用户所有部门的部门树列表
     * 
     */
    java.util.Map<String,java.util.Map<String,java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel>>> mapUserParentDept(java.util.List<String> userIdList);
    /**
     * 查询所有根部门列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.DepartmentModel> listAllRootDepartments();
    java.util.List<String> findEnableUsersByDeptId(String deptId);
    /**
     * 根据corpId与code查询部门
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.DepartmentModel findByCorpIdAndCode(String corpId, String code);
}
