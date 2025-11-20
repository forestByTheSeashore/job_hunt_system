package com.university.employment.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Job application view object.
 */
@Data
public class JobApplicationVO {
    
    private Long id;
    private Long studentId;
    private Long jobId;
    private String jobTitle;
    private String companyName;
    private String companyLogo;
    private String city;
    private Integer salaryMin;
    private Integer salaryMax;
    private String studentName;
    private String studentNo;
    private String college;
    private String major;
    private String grade;
    private Integer status;
    private String statusDesc;
    private String message;
    private String attachmentUrl;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}

