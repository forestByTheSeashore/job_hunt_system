package com.university.employment.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Job position view object.
 */
@Data
public class JobPositionVO {
    
    private Long id;
    private Long companyId;
    private String companyName;
    private String companyLogo;
    private String title;
    private String industry;
    private String city;
    private Integer salaryMin;
    private Integer salaryMax;
    private String educationRequirement;
    private String workExperience;
    private String jobType;
    private String description;
    private String requirements;
    private String benefits;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deadline;
    
    private Integer viewCount;
    private Integer applyCount;
    private Boolean isFavorite;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}

