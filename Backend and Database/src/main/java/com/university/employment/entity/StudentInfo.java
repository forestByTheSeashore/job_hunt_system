package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * Student information entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("student_info")
public class StudentInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * User ID.
     */
    private Long userId;

    /**
     * Student number.
     */
    private String studentNo;

    /**
     * College.
     */
    private String college;

    /**
     * Major.
     */
    private String major;

    /**
     * Grade.
     */
    private String grade;

    /**
     * Class name.
     */
    private String className;

    /**
     * Gender: 0 - Female, 1 - Male.
     */
    private Integer gender;

    /**
     * Birth date.
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    /**
     * Political affiliation.
     */
    private String politicalStatus;

    /**
     * Place of origin.
     */
    private String nativePlace;
}

