// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 文件上传
 * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
 */
public interface FileStoreFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * 文件上传
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    void fileUpload(String fileName, java.io.InputStream inputStream) throws Exception;
    /**
     * 文件下载
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    java.io.InputStream downloadFile(String fileName, javax.servlet.http.HttpServletResponse response) throws Exception;
    /**
     * 文件下载
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    java.io.InputStream downloadFile(String fileName) throws Exception;
    /**
     * 文件下载
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    java.io.File downloadFile(String fileName, String filePath) throws Exception;
    /**
     * 删除文件
     * 
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    void delete(java.util.List<String> deleteIds) throws Exception;
    /**
     * 下载文件到指定路径
     * 
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    void downloadFileToDir(String fileName, String dirPath, String refid) throws Exception;
    /**
     * 通过oss文件id获取下载地址
     * 
     */
    String buildDownloadUrlCatchException(String logoUrlId);
    /**
     * 批量下载
     * 
     */
    boolean batchDownloadFile(String filePath, java.util.List<com.authine.cloudpivot.engine.api.model.runtime.AttachmentModel> attachmentModelList);
    /**
     * 生成某个OSS对象的下载链接
     * 
     * @throws <a href="http://docs.oracle.com/javase/7/docs/api/java/lang/Exception.html?is external=true" title="class or interface in java.lang">Exception
     */
    String buildDownloadUrl(String refId, Long expireTime) throws Exception;
    /**
     * 释放服务
     */
    void disconnet();
}
