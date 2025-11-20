package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.Resume;
import org.apache.ibatis.annotations.Mapper;

/**
 * Resume mapper interface.
 */
@Mapper
public interface ResumeMapper extends BaseMapper<Resume> {
}

