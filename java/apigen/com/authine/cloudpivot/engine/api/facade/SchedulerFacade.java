// 由 scripts/apigen/generate.mjs 从云枢官方 javadoc 6.14.0 生成，勿手改。
package com.authine.cloudpivot.engine.api.facade;

/**
 * 定时调度管理类
 * 
 * @author qinyt
 */
public interface SchedulerFacade extends com.authine.cloudpivot.engine.api.facade.Versionable {
    /**
     * POST /api/v1/scheduler/groups/:group/jobs 创建job
     * 
     * @param group 调度分组名
     * @param jobModel 调度任务对象
     * 
     * @return 调度任务对象
     */
    com.authine.cloudpivot.engine.api.model.scheduler.JobModel createJob(String group, com.authine.cloudpivot.engine.api.model.scheduler.JobModel jobModel);
    /**
     * GET /api/v1/scheduler/groups/:group/jobs 获取一个group下所有的jobs
     * 
     * @param group 组名
     * 
     * @return List 该组下所有JobModel的列表
     */
    java.util.List<com.authine.cloudpivot.engine.api.model.scheduler.JobModel> findGroupJobs(String group);
    /**
     * GET /api/v1/scheduler/groups/:group/jobs/:name 根据组名和任务名获取任务详情
     * 
     * @param group 组名
     * @param name 任务名
     * 
     * @return 如果存在则返回JobModel，否则返回null
     */
    com.authine.cloudpivot.engine.api.model.scheduler.JobModel findJob(String group, String name);
    /**
     * PUT /api/v1/scheduler/groups/:group/jobs/:name 根据组名和任务名更新任务
     * 
     * @param group 调度分组名
     * @param name 调度任务名
     * @param jobModel 调度对象
     * 
     * @return 调度对象
     */
    com.authine.cloudpivot.engine.api.model.scheduler.JobModel updateJob(String group, String name, com.authine.cloudpivot.engine.api.model.scheduler.JobModel jobModel);
    /**
     * DELETE /api/v1/scheduler/groups/:group/jobs/:name 删除
     * 
     * @param group 调度分组名
     * @param name 调度人物名
     * 
     * @return true/false
     */
    Boolean deleteJob(String group, String name);
    /**
     * GET /api/v1/scheduler/groups/:group/jobs/:name/pause 根据group和name暂停一个job
     * 
     * @param group 调度分组名
     * @param name 调度任务名
     * 
     * @return true/false
     */
    Boolean pauseJob(String group, String name);
    /**
     * GET /api/v1/scheduler/groups/:group/jobs/:name/resume 根据group和name重启一个job
     * 
     * @param group 调度分组名
     * @param name 调度任务名
     * 
     * @return true/false
     */
    Boolean resumeJob(String group, String name);
    /**
     * @param group 调度分组名
     * @param name 调度任务名
     * @param jobModel 调度对象
     * 
     * @return true/false
     */
    Boolean checkSchedulerJob(String group, String name, com.authine.cloudpivot.engine.api.model.scheduler.JobModel jobModel);
}
