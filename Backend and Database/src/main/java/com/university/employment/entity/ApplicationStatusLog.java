package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Job application status change log entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("application_status_log")
public class ApplicationStatusLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Application ID.
     */
    private Long applicationId;

    /**
     * Previous status.
     */
    private Integer fromStatus;

    /**
     * New status.
     */
    private Integer toStatus;

    /**
     * Operator ID.
     */
    private Long operatorId;

    /**
     * Operator type: 1 - Student, 2 - HR, 3 - Teacher, 4 - Administrator.
     */
    private Integer operatorType;

    /**
     * Remark.
     */
    private String remark;
}

