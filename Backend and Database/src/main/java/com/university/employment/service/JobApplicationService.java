package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.dto.JobApplicationDTO;
import com.university.employment.entity.ApplicationStatusLog;
import com.university.employment.entity.JobApplication;
import com.university.employment.vo.JobApplicationVO;

/**
 * Job application service interface.
 */
public interface JobApplicationService extends IService<JobApplication> {

    /**
     * Submit a job application.
     */
    void applyJob(JobApplicationDTO applicationDTO, Long studentId);

    /**
     * Retrieve a paginated list of student applications.
     */
    PageResult<JobApplicationVO> getStudentApplicationPage(Long studentId, Long current, Long size);

    /**
     * Retrieve a paginated list of HR applications.
     */
    PageResult<JobApplicationVO> getHrApplicationPage(Long hrId, Long current, Long size);

    /**
     * Update an application status.
     */
    void updateApplicationStatus(Long applicationId, Integer status, String remark, Long operatorId, Integer operatorType);

    /**
     * Fetch application status change logs.
     */
    PageResult<ApplicationStatusLog> getApplicationStatusLogs(Long applicationId, Long current, Long size);

    /**
     * Batch update application statuses.
     */
    void batchUpdateApplicationStatus(Long[] applicationIds, Integer status, String remark, Long operatorId, Integer operatorType);
}

