package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Job application entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("job_application")
public class JobApplication extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Student ID.
     */
    private Long studentId;

    /**
     * Job ID.
     */
    private Long jobId;

    /**
     * Resume ID.
     */
    private Long resumeId;

    /**
     * Status: 1 - Applied, 2 - Reviewed, 3 - Interview invited, 4 - Hired, 5 - Rejected.
     */
    private Integer status;

    /**
     * Message content.
     */
    private String message;

    /**
     * Attachment URL.
     */
    private String attachmentUrl;
}

