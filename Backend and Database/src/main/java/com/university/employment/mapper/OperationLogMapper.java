package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * Operation log mapper interface.
 */
@Mapper
public interface OperationLogMapper extends BaseMapper<OperationLog> {
}

