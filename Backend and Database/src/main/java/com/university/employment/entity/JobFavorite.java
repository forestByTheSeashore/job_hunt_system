package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Job favorite entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("job_favorite")
public class JobFavorite extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Student ID.
     */
    private Long studentId;

    /**
     * Job ID.
     */
    private Long jobId;
}

