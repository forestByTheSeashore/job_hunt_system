package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Activity registration entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("activity_registration")
public class ActivityRegistration extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Activity ID.
     */
    private Long activityId;

    /**
     * Student ID.
     */
    private Long studentId;

    /**
     * Company ID.
     */
    private Long companyId;

    /**
     * Participant type: 1 - Student, 2 - Company.
     */
    private Integer participantType;

    /**
     * Status: 1 - Pending review, 2 - Approved, 3 - Rejected.
     */
    private Integer status;

    /**
     * Remark.
     */
    private String remark;
}

