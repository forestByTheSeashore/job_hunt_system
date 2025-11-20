package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Activity entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("activity")
public class Activity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Activity title.
     */
    private String title;

    /**
     * Activity type: 1 - Information session, 2 - Career fair.
     */
    private Integer type;

    /**
     * Activity description.
     */
    private String description;

    /**
     * Start time.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * End time.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * Location.
     */
    private String location;

    /**
     * Maximum participants.
     */
    private Integer maxParticipants;

    /**
     * Current participants.
     */
    private Integer currentParticipants;

    /**
     * Organizer ID (teacher ID).
     */
    private Long organizerId;

    /**
     * Status: 0 - Cancelled, 1 - Active, 2 - Completed.
     */
    private Integer status;

    /**
     * Registration deadline.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationDeadline;

    /**
     * Check-in QR code.
     */
    private String checkInQrCode;
}

