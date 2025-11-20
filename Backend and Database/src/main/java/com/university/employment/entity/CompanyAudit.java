package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Company qualification audit entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("company_audit")
public class CompanyAudit extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Company ID.
     */
    private Long companyId;

    /**
     * Auditor ID (teacher ID).
     */
    private Long auditorId;

    /**
     * Status: 1 - Pending review, 2 - Approved, 3 - Rejected.
     */
    private Integer status;

    /**
     * Audit materials.
     */
    private String auditMaterials;

    /**
     * Audit remarks.
     */
    private String auditOpinion;

    /**
     * Audit timestamp.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime auditTime;
}

