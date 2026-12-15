// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 获取所有的缓存keys
 */
public interface OpsFacade {
    /**
     * 获取所有的缓存keys
     */
    com.authine.cloudpivot.engine.api.model.system.MetadataCacheListModel getAllMetadataKeys();
    /**
     * 清除所有key的缓存
     */
    void cleanAllMetadataCache();
    /**
     * 获取所有的缓存keys
     */
    void cleanMetadataCaches(java.util.List<String> keys);
}
