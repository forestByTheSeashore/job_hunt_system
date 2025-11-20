package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * HR information entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("hr_info")
public class HrInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * User ID.
     */
    private Long userId;

    /**
     * Company ID.
     */
    private Long companyId;

    /**
     * Department.
     */
    private String department;

    /**
     * Position.
     */
    private String position;

    /**
     * Work phone.
     */
    private String workPhone;

    /**
     * Work email.
     */
    private String workEmail;
}

