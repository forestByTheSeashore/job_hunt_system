package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Company information entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("company_info")
public class CompanyInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Company name.
     */
    private String companyName;

    /**
     * Company code.
     */
    private String companyCode;

    /**
     * Industry.
     */
    private String industry;

    /**
     * Company size.
     */
    private String companySize;

    /**
     * Company type.
     */
    private String companyType;

    /**
     * Address.
     */
    private String address;

    /**
     * Website.
     */
    private String website;

    /**
     * Company description.
     */
    private String description;

    /**
     * Company logo.
     */
    private String logo;

    /**
     * Status: 0 - Disabled, 1 - Enabled.
     */
    private Integer status;

    /**
     * Verification flag: 0 - Unverified, 1 - Verified.
     */
    private Integer isVerified;
}

