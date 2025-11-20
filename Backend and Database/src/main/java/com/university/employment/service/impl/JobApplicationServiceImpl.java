package com.university.employment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.common.PageResult;
import com.university.employment.dto.JobApplicationDTO;
import com.university.employment.entity.ApplicationStatusLog;
import com.university.employment.entity.JobApplication;
import com.university.employment.entity.JobPosition;
import com.university.employment.entity.Resume;
import com.university.employment.enums.ApplicationStatus;
import com.university.employment.mapper.ApplicationStatusLogMapper;
import com.university.employment.mapper.JobApplicationMapper;
import com.university.employment.mapper.JobPositionMapper;
import com.university.employment.mapper.ResumeMapper;
import com.university.employment.service.JobApplicationService;
import com.university.employment.vo.JobApplicationVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Job application service implementation.
 */
@Service
public class JobApplicationServiceImpl extends ServiceImpl<JobApplicationMapper, JobApplication> implements JobApplicationService {

    @Autowired
    private ApplicationStatusLogMapper statusLogMapper;

    @Autowired
    private JobPositionMapper jobPositionMapper;

    @Autowired
    private ResumeMapper resumeMapper;

    @Override
    @Transactional
    public void applyJob(JobApplicationDTO applicationDTO, Long studentId) {
        // Check for duplicate submissions.
        LambdaQueryWrapper<JobApplication> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(JobApplication::getStudentId, studentId)
               .eq(JobApplication::getJobId, applicationDTO.getJobId());

        if (count(wrapper) > 0) {
            throw new RuntimeException("You have already applied for this position");
        }

        // Validate job posting status.
        JobPosition jobPosition = jobPositionMapper.selectById(applicationDTO.getJobId());
        if (jobPosition == null || jobPosition.getStatus() == null || jobPosition.getStatus() == 0) {
            throw new RuntimeException("This position is not accepting applications");
        }

        // Validate resume ownership.
        Resume resume = resumeMapper.selectById(applicationDTO.getResumeId());
        if (resume == null || !studentId.equals(resume.getStudentId())) {
            throw new RuntimeException("Resume not found or access denied");
        }

        // Create application record.
        JobApplication application = new JobApplication();
        application.setStudentId(studentId);
        application.setJobId(applicationDTO.getJobId());
        application.setResumeId(applicationDTO.getResumeId());
        application.setStatus(ApplicationStatus.APPLIED.getCode());
        application.setMessage(applicationDTO.getMessage());
        application.setAttachmentUrl(applicationDTO.getAttachmentUrl());
        
        save(application);

        // Increment job application count.
        jobPositionMapper.increaseApplyCount(applicationDTO.getJobId());

        // Record status change log.
        recordStatusLog(application.getId(), null, ApplicationStatus.APPLIED.getCode(), 
                       studentId, 1, "Student submission");
    }

    @Override
    public PageResult<JobApplicationVO> getStudentApplicationPage(Long studentId, Long current, Long size) {
        Page<JobApplicationVO> page = new Page<>(current, size);
        IPage<JobApplicationVO> applicationPage = baseMapper.selectStudentApplicationPage(page, studentId);

        List<JobApplicationVO> voList = applicationPage.getRecords().stream()
                .peek(vo -> vo.setStatusDesc(getStatusDesc(vo.getStatus())))
                .collect(Collectors.toList());

        return new PageResult<>(voList, applicationPage.getTotal(), applicationPage.getCurrent(), applicationPage.getSize());
    }

    @Override
    public PageResult<JobApplicationVO> getHrApplicationPage(Long hrId, Long current, Long size) {
        Page<JobApplicationVO> page = new Page<>(current, size);
        IPage<JobApplicationVO> applicationPage = baseMapper.selectHrApplicationPage(page, hrId);

        List<JobApplicationVO> voList = applicationPage.getRecords().stream()
                .peek(vo -> vo.setStatusDesc(getStatusDesc(vo.getStatus())))
                .collect(Collectors.toList());

        return new PageResult<>(voList, applicationPage.getTotal(), applicationPage.getCurrent(), applicationPage.getSize());
    }

    @Override
    @Transactional
    public void updateApplicationStatus(Long applicationId, Integer status, String remark, Long operatorId, Integer operatorType) {
        JobApplication application = getById(applicationId);
        if (application == null) {
            throw new RuntimeException("Application record not found");
        }
        
        Integer oldStatus = application.getStatus();
        application.setStatus(status);
        updateById(application);
        
        // Record status change log.
        recordStatusLog(applicationId, oldStatus, status, operatorId, operatorType, remark);
    }

    @Override
    public PageResult<ApplicationStatusLog> getApplicationStatusLogs(Long applicationId, Long current, Long size) {
        Page<ApplicationStatusLog> page = new Page<>(current, size);
        LambdaQueryWrapper<ApplicationStatusLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ApplicationStatusLog::getApplicationId, applicationId)
               .orderByDesc(ApplicationStatusLog::getCreateTime);
        
        IPage<ApplicationStatusLog> logPage = statusLogMapper.selectPage(page, wrapper);
        
        return new PageResult<>(logPage.getRecords(), logPage.getTotal(), logPage.getCurrent(), logPage.getSize());
    }

    @Override
    @Transactional
    public void batchUpdateApplicationStatus(Long[] applicationIds, Integer status, String remark, Long operatorId, Integer operatorType) {
        for (Long applicationId : applicationIds) {
            updateApplicationStatus(applicationId, status, remark, operatorId, operatorType);
        }
    }

    /**
     * Record an application status change log entry.
     */
    private void recordStatusLog(Long applicationId, Integer fromStatus, Integer toStatus, 
                                Long operatorId, Integer operatorType, String remark) {
        ApplicationStatusLog log = new ApplicationStatusLog();
        log.setApplicationId(applicationId);
        log.setFromStatus(fromStatus);
        log.setToStatus(toStatus);
        log.setOperatorId(operatorId);
        log.setOperatorType(operatorType);
        log.setRemark(remark);
        statusLogMapper.insert(log);
    }

    private String getStatusDesc(Integer status) {
        ApplicationStatus applicationStatus = ApplicationStatus.getByCode(status);
        return applicationStatus != null ? applicationStatus.getDesc() : "";
    }
}
