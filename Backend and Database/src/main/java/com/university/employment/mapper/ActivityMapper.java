package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.Activity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * Activity mapper interface.
 */
@Mapper
public interface ActivityMapper extends BaseMapper<Activity> {

    /**
     * Retrieve a paginated list of activities.
     */
    IPage<Activity> selectActivityPage(Page<Activity> page, @Param("params") Map<String, Object> params);

    /**
     * Increment the participant count.
     */
    int increaseParticipants(@Param("activityId") Long activityId);
}

