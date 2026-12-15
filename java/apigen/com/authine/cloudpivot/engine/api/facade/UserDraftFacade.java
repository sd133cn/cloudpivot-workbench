// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 用户草稿服务接口
 * 
 * @author shild
 */
public interface UserDraftFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 根据业务标识删除草稿
     * 
     * @param bizObjectKey 业务标识
     */
    void deleteByBizObjectKey(String bizObjectKey);
    /**
     * 根据草稿ID删除草稿
     * 
     * @param userId 用户ID
     * @param ids 草稿ID集合
     */
    void deleteByUserDraftId(String userId, java.util.List<String> ids);
    /**
     * 根据流程实例删除草稿
     * 
     * @param workflowInstanceId 流程实例ID
     */
    void deleteByWorkflowInstanceId(String workflowInstanceId);
    /**
     * 更新草稿
     * 
     * @param userDraftModel 用户草稿
     * 
     * @return userDraftModel 更新后的用户草稿
     */
    com.authine.cloudpivot.engine.api.model.runtime.UserDraftModel update(com.authine.cloudpivot.engine.api.model.runtime.UserDraftModel userDraftModel);
    /**
     * 保存草稿
     * 
     * @param userDraftModel 用户草稿
     * 
     * @return userDraftModel 用户草稿
     */
    com.authine.cloudpivot.engine.api.model.runtime.UserDraftModel save(com.authine.cloudpivot.engine.api.model.runtime.UserDraftModel userDraftModel);
    /**
     * 根据业务标识查询草稿
     * 
     * @param bizObjectKey 业务标识
     * 
     * @return userDraftModel 用户草稿
     */
    com.authine.cloudpivot.engine.api.model.runtime.UserDraftModel findByBizObjectKey(String bizObjectKey);
    /**
     * 查询用户草稿
     * 
     * @param userId 用户ID
     * @param pageable 分页信息
     * 
     * @return Page 分页数据
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.runtime.UserDraftModel> findListByUserId(String userId, org.springframework.data.domain.Pageable pageable);
}
