// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 获取用户拓展属性信息列表
 * 
 * @author huangll
 */
public interface UserExtendFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 获取用户拓展属性信息列表
     * 
     */
    org.springframework.data.domain.Page<com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel> getPage(org.springframework.data.domain.Pageable pageable);
    /**
     * 获取用户拓展属性信息列表的总条数
     * 
     * @param  -
     */
    long getCount();
    /**
     * 获取用户拓展属性信息
     * 
     * @param  -
     */
    com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel getExtAttrInfoById(String id);
    /**
     * 保存用户拓展属性信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel saveExtAttrInfo(com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel userExtAttrModel);
    /**
     * 保存用户对应的拓展信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserUnionExtAttrModel saveUserUnion(com.authine.cloudpivot.engine.api.model.organization.UserUnionExtAttrModel userUnion);
    /**
     * 删除用户拓展属性信息
     * 
     */
    int deleteExtAttrByIds(java.util.List<String> ids);
    /**
     * 获取用户拓展属性信息列表
     * 
     * @param corpId 可以为空，当为空时根据code去查询
     * @param code 扩展属性编码
     */
    com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel getExtAttrByCorpIdAndCode(String corpId, String code);
    /**
     * 获取用户拓展属性信息列表
     * 
     * @param corpId 可以为空，当为空时根据code去查询
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel> listExtAttrByCorpId(String corpId);
    /**
     * 获取用户拓展信息
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserUnionExtAttrModel> getUnionExtAttrsByUserId(String userId);
    /**
     * 获取用户拓展信息
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserUnionExtAttrModel> getUnionExtAttrsByUserIdList(java.util.List<String> userIdList);
    /**
     * 获取用户拓展信息
     * 
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserUnionExtAttrModel> listUnionByUserIdListAndAttrIdList(java.util.List<String> userIdList, java.util.List<String> extendAttrIdList);
    /**
     * 获取用户拓展信息
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel getUserExtendByExtendAttrId(String extendAttrId);
    /**
     * 修改用户拓展信息
     */
    void updateUserUnion(java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserUnionExtAttrModel> userUnion);
    /**
     * 获取已启用的拓展信息
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.organization.UserExtAttrModel> getUserExtendByEnable(short enable);
    /**
     * 通过用户id和拓展字段id获取拓展字段属性值
     * 
     */
    com.authine.cloudpivot.engine.api.model.organization.UserUnionExtAttrModel getUnionExtAttrsByUserIdAndExtendAttrId(String userId, String extendAttrId);
}
