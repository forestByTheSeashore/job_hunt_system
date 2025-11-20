package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.dto.JobSearchDTO;
import com.university.employment.entity.JobPosition;
import com.university.employment.vo.JobPositionVO;

/**
 * Job position service interface.
 */
public interface JobPositionService extends IService<JobPosition> {

    /**
     * Retrieve a paginated list of job openings.
     */
    PageResult<JobPositionVO> getJobPage(JobSearchDTO searchDTO, Long studentId);

    /**
     * Fetch job position details.
     */
    JobPositionVO getJobDetail(Long jobId, Long studentId);

    /**
     * Increase the view count.
     */
    void increaseViewCount(Long jobId);

    /**
     * Publish a job position.
     */
    void publishJob(JobPosition jobPosition);

    /**
     * Update a job position.
     */
    void updateJob(JobPosition jobPosition);

    /**
     * Toggle job availability.
     */
    void toggleJobStatus(Long jobId, Integer status);

    /**
     * Duplicate a job posting.
     */
    void copyJob(Long jobId);

    /**
     * Perform batch job operations.
     */
    void batchOperateJobs(Long[] jobIds, String operation);
}

