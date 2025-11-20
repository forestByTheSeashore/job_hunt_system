package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.StudentInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * Student information mapper interface.
 */
@Mapper
public interface StudentInfoMapper extends BaseMapper<StudentInfo> {
}

