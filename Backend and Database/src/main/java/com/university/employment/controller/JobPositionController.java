package com.university.employment.controller;

import com.university.employment.common.PageResult;
import com.university.employment.common.Result;
import com.university.employment.dto.JobSearchDTO;
import com.university.employment.entity.JobPosition;
import com.university.employment.service.JobPositionService;
import com.university.employment.vo.JobPositionVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * Job position controller.
 */
@RestController
@RequestMapping("/api/job")
public class JobPositionController {

    @Autowired
    private JobPositionService jobPositionService;

    /**
     * Retrieve a paginated list of job openings.
     */
    @PostMapping("/page")
    public Result<PageResult<JobPositionVO>> getJobPage(@RequestBody JobSearchDTO searchDTO,
                                                       @RequestHeader("User-Id") Long studentId) {
        PageResult<JobPositionVO> result = jobPositionService.getJobPage(searchDTO, studentId);
        return Result.success(result);
    }

    /**
     * Fetch job position details.
     */
    @GetMapping("/{jobId}")
    public Result<JobPositionVO> getJobDetail(@PathVariable Long jobId,
                                             @RequestHeader("User-Id") Long studentId) {
        JobPositionVO result = jobPositionService.getJobDetail(jobId, studentId);
        return Result.success(result);
    }

    /**
     * Publish a job position (HR portal).
     */
    @PostMapping("/publish")
    public Result<Void> publishJob(@Valid @RequestBody JobPosition jobPosition,
                                  @RequestHeader("User-Id") Long hrId) {
        jobPosition.setHrId(hrId);
        jobPositionService.publishJob(jobPosition);
        return Result.success();
    }

    /**
     * Update a job position (HR portal).
     */
    @PutMapping("/{jobId}")
    public Result<Void> updateJob(@PathVariable Long jobId,
                                 @Valid @RequestBody JobPosition jobPosition,
                                 @RequestHeader("User-Id") Long hrId) {
        jobPosition.setId(jobId);
        jobPosition.setHrId(hrId);
        jobPositionService.updateJob(jobPosition);
        return Result.success();
    }

    /**
     * Toggle job availability (HR portal).
     */
    @PutMapping("/{jobId}/status")
    public Result<Void> toggleJobStatus(@PathVariable Long jobId,
                                       @RequestParam Integer status,
                                       @RequestHeader("User-Id") Long hrId) {
        jobPositionService.toggleJobStatus(jobId, status);
        return Result.success();
    }

    /**
     * Duplicate a job posting (HR portal).
     */
    @PostMapping("/{jobId}/copy")
    public Result<Void> copyJob(@PathVariable Long jobId,
                               @RequestHeader("User-Id") Long hrId) {
        jobPositionService.copyJob(jobId);
        return Result.success();
    }

    /**
     * Perform batch job operations (HR portal).
     */
    @PostMapping("/batch")
    public Result<Void> batchOperateJobs(@RequestBody Long[] jobIds,
                                        @RequestParam String operation,
                                        @RequestHeader("User-Id") Long hrId) {
        jobPositionService.batchOperateJobs(jobIds, operation);
        return Result.success();
    }
}

