package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * System user entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user")
public class SysUser extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Username.
     */
    private String username;

    /**
     * Password.
     */
    @JsonIgnore
    private String password;

    /**
     * Full name.
     */
    private String realName;

    /**
     * Phone number.
     */
    private String phone;

    /**
     * Email address.
     */
    private String email;

    /**
     * Avatar URL.
     */
    private String avatar;

    /**
     * User type: 1 - Student, 2 - HR, 3 - Teacher, 4 - Administrator.
     */
    private Integer userType;

    /**
     * Status: 0 - Disabled, 1 - Enabled.
     */
    private Integer status;
}

