package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.CompanyInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * Company information mapper interface.
 */
@Mapper
public interface CompanyInfoMapper extends BaseMapper<CompanyInfo> {
}

