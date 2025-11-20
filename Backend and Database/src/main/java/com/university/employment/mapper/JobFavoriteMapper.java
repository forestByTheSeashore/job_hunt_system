package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.JobFavorite;
import org.apache.ibatis.annotations.Mapper;

/**
 * Job favorite mapper interface.
 */
@Mapper
public interface JobFavoriteMapper extends BaseMapper<JobFavorite> {
}

