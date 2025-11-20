package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Job position entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("job_position")
public class JobPosition extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Company ID.
     */
    private Long companyId;

    /**
     * HR ID
     */
    private Long hrId;

    /**
     * Job title.
     */
    private String title;

    /**
     * Industry.
     */
    private String industry;

    /**
     * City.
     */
    private String city;

    /**
     * Minimum salary.
     */
    private Integer salaryMin;

    /**
     * Maximum salary.
     */
    private Integer salaryMax;

    /**
     * Education requirement.
     */
    private String educationRequirement;

    /**
     * Work experience requirement.
     */
    private String workExperience;

    /**
     * Job type.
     */
    private String jobType;

    /**
     * Job description.
     */
    private String description;

    /**
     * Role requirements.
     */
    private String requirements;

    /**
     * Benefits.
     */
    private String benefits;

    /**
     * Application deadline.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deadline;

    /**
     * Status: 0 - Offline, 1 - Online.
     */
    private Integer status;

    /**
     * View count.
     */
    private Integer viewCount;

    /**
     * Application count.
     */
    private Integer applyCount;
}

