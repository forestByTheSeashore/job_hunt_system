package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.JobApplication;
import com.university.employment.vo.JobApplicationVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * Job application mapper interface.
 */
@Mapper
public interface JobApplicationMapper extends BaseMapper<JobApplication> {

    /**
     * Retrieve a paginated list of job applications.
     */
    IPage<JobApplicationVO> selectApplicationPage(Page<JobApplicationVO> page,
                                                 @Param("params") Map<String, Object> params);

    /**
     * Query job applications submitted by a student.
     */
    IPage<JobApplicationVO> selectStudentApplicationPage(Page<JobApplicationVO> page,
                                                         @Param("studentId") Long studentId);

    /**
     * Query job applications visible to an HR user.
     */
    IPage<JobApplicationVO> selectHrApplicationPage(Page<JobApplicationVO> page,
                                                   @Param("hrId") Long hrId);
}
