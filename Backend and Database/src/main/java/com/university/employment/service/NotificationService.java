package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.entity.Notification;

/**
 * Notification service interface.
 */
public interface NotificationService extends IService<Notification> {

    /**
     * Retrieve a paginated list of user notifications.
     */
    PageResult<Notification> getUserNotificationPage(Long receiverId, Integer receiverType, Long current, Long size);

    /**
     * Mark a notification as read.
     */
    void markAsRead(Long notificationId);

    /**
     * Batch mark notifications as read.
     */
    void batchMarkAsRead(Long receiverId, Integer receiverType);

    /**
     * Fetch the number of unread notifications.
     */
    Integer getUnreadCount(Long receiverId, Integer receiverType);

    /**
     * Send a notification.
     */
    void sendNotification(Long receiverId, Integer receiverType, String title, String content, Integer type, Long relatedId);
}

