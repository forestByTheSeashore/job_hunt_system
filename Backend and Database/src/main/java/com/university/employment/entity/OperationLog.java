package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Operation log entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("operation_log")
public class OperationLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * User ID.
     */
    private Long userId;

    /**
     * User type.
     */
    private Integer userType;

    /**
     * Operation name.
     */
    private String operation;

    /**
     * Request method.
     */
    private String method;

    /**
     * Request parameters.
     */
    private String params;

    /**
     * IP address.
     */
    private String ip;

    /**
     * Operation location.
     */
    private String location;
}

