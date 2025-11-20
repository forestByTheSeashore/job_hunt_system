package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.ApplicationStatusLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * Job application status log mapper interface.
 */
@Mapper
public interface ApplicationStatusLogMapper extends BaseMapper<ApplicationStatusLog> {
}

