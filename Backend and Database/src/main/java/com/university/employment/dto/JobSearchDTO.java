package com.university.employment.dto;

import lombok.Data;

/**
 * Job search DTO.
 */
@Data
public class JobSearchDTO {
    
    /**
     * Industry.
     */
    private String industry;
    
    /**
     * City.
     */
    private String city;
    
    /**
     * Minimum salary.
     */
    private Integer salaryMin;
    
    /**
     * Maximum salary.
     */
    private Integer salaryMax;
    
    /**
     * Education requirement.
     */
    private String educationRequirement;
    
    /**
     * Keyword.
     */
    private String keyword;
    
    /**
     * Current page.
     */
    private Long current = 1L;
    
    /**
     * Page size.
     */
    private Long size = 10L;
}

