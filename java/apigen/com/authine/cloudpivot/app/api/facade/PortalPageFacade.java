// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.app.api.facade;

/**
 * 新增
 * 
 */
public interface PortalPageFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 新增
     * 
     */
    com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel create(com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel model);
    /**
     * 删除
     * 
     */
    void delete(String id);
    /**
     * 删除
     * 
     */
    void deleteByAppCode(String appCode);
    /**
     * 更新
     * 
     */
    com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel update(com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel model);
    /**
     * 查询详情
     * 
     */
    com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel getById(String id);
    /**
     * 查询详情
     * 
     */
    com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel getByCode(String code);
    java.util.List<com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel> listByType(com.authine.cloudpivot.engine.enums.type.PortalPageType type);
    /**
     * @param fullData 是否加载所有数据列
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.apppage.PortalPageModel> listByTypeAndAppCode(com.authine.cloudpivot.engine.enums.type.PortalPageType type, String appCode, boolean fullData);
}
