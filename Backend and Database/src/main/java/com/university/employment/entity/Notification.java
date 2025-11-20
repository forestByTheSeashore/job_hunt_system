package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Notification entity.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("notification")
public class Notification extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * Receiver ID.
     */
    private Long receiverId;

    /**
     * Receiver type: 1 - Student, 2 - HR, 3 - Teacher, 4 - Administrator.
     */
    private Integer receiverType;

    /**
     * Notification title.
     */
    private String title;

    /**
     * Notification content.
     */
    private String content;

    /**
     * Notification type: 1 - System message, 2 - Application status, 3 - Activity reminder.
     */
    private Integer type;

    /**
     * Related record ID.
     */
    private Long relatedId;

    /**
     * Read flag: 0 - Unread, 1 - Read.
     */
    private Integer isRead;

    /**
     * Read timestamp.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime readTime;
}

