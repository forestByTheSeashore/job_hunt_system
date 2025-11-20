package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * System user mapper interface.
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
}

