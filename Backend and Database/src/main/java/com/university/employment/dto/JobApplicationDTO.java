package com.university.employment.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * Job application request DTO.
 */
@Data
public class JobApplicationDTO {
    
    /**
     * Job ID.
     */
    @NotNull(message = "Job ID must not be null")
    private Long jobId;
    
    /**
     * Resume ID.
     */
    @NotNull(message = "Resume ID must not be null")
    private Long resumeId;
    
    /**
     * Message content.
     */
    private String message;
    
    /**
     * Attachment URL.
     */
    private String attachmentUrl;
}

