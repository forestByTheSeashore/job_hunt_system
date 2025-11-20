package com.university.employment.controller;

import com.university.employment.common.PageResult;
import com.university.employment.common.Result;
import com.university.employment.dto.JobApplicationDTO;
import com.university.employment.entity.ApplicationStatusLog;
import com.university.employment.service.JobApplicationService;
import com.university.employment.vo.JobApplicationVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * Job application controller.
 */
@RestController
@RequestMapping("/api/application")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    /**
     * Submit a job application (student portal).
     */
    @PostMapping("/apply")
    public Result<Void> applyJob(@Valid @RequestBody JobApplicationDTO applicationDTO,
                                @RequestHeader("User-Id") Long studentId) {
        jobApplicationService.applyJob(applicationDTO, studentId);
        Result<Void> result = Result.success();
        result.setMessage("Application submitted successfully");
        return result;
    }

    /**
     * Retrieve a paginated view of student applications.
     */
    @GetMapping("/student/page")
    public Result<PageResult<JobApplicationVO>> getStudentApplicationPage(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestHeader("User-Id") Long studentId) {
        PageResult<JobApplicationVO> result = jobApplicationService.getStudentApplicationPage(studentId, current, size);
        return Result.success(result);
    }

    /**
     * Retrieve a paginated view of HR applications.
     */
    @GetMapping("/hr/page")
    public Result<PageResult<JobApplicationVO>> getHrApplicationPage(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestHeader("User-Id") Long hrId) {
        PageResult<JobApplicationVO> result = jobApplicationService.getHrApplicationPage(hrId, current, size);
        return Result.success(result);
    }

    /**
     * Update an application status (HR portal).
     */
    @PutMapping("/{applicationId}/status")
    public Result<Void> updateApplicationStatus(@PathVariable Long applicationId,
                                               @RequestParam Integer status,
                                               @RequestParam(required = false) String remark,
                                               @RequestHeader("User-Id") Long hrId) {
        jobApplicationService.updateApplicationStatus(applicationId, status, remark, hrId, 2);
        return Result.success();
    }

    /**
     * Fetch application status change logs.
     */
    @GetMapping("/{applicationId}/logs")
    public Result<PageResult<ApplicationStatusLog>> getApplicationStatusLogs(
            @PathVariable Long applicationId,
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size) {
        PageResult<ApplicationStatusLog> result = jobApplicationService.getApplicationStatusLogs(applicationId, current, size);
        return Result.success(result);
    }

    /**
     * Batch update application statuses (HR portal).
     */
    @PostMapping("/batch/status")
    public Result<Void> batchUpdateApplicationStatus(@RequestBody Long[] applicationIds,
                                                    @RequestParam Integer status,
                                                    @RequestParam(required = false) String remark,
                                                    @RequestHeader("User-Id") Long hrId) {
        jobApplicationService.batchUpdateApplicationStatus(applicationIds, status, remark, hrId, 2);
        return Result.success();
    }
}

