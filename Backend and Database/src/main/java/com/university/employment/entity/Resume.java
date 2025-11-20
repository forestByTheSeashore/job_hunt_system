package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Resume entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("resume")
public class Resume extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Student ID.
     */
    private Long studentId;

    /**
     * Resume title.
     */
    private String title;

    /**
     * Basic information.
     */
    private String basicInfo;

    /**
     * Education history.
     */
    private String educationInfo;

    /**
     * Project experience.
     */
    private String projectInfo;

    /**
     * Skills.
     */
    private String skillInfo;

    /**
     * Awards.
     */
    private String awardInfo;

    /**
     * Attachment URL.
     */
    private String attachmentUrl;

    /**
     * Completeness percentage.
     */
    private Integer completeness;

    /**
     * Indicates whether this is the default resume.
     */
    private Integer isDefault;
}

