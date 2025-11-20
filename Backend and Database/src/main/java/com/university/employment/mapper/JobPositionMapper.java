package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.JobPosition;
import com.university.employment.vo.JobPositionVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * Job position mapper interface.
 */
@Mapper
public interface JobPositionMapper extends BaseMapper<JobPosition> {

    /**
     * Retrieve a paginated list of job positions with filters.
     */
    IPage<JobPositionVO> selectJobPage(Page<JobPositionVO> page,
                                      @Param("studentId") Long studentId,
                                      @Param("params") Map<String, Object> params);

    /**
     * Query job position details.
     */
    JobPositionVO selectJobDetail(@Param("jobId") Long jobId,
                                  @Param("studentId") Long studentId);

    /**
     * Increment the view count.
     */
    int increaseViewCount(@Param("jobId") Long jobId);

    /**
     * Increment the application count.
     */
    int increaseApplyCount(@Param("jobId") Long jobId);
}

