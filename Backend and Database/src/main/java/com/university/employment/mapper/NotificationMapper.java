package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.Notification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * Notification mapper interface.
 */
@Mapper
public interface NotificationMapper extends BaseMapper<Notification> {

    /**
     * Retrieve a paginated list of user notifications.
     */
    IPage<Notification> selectUserNotificationPage(Page<Notification> page, 
                                                  @Param("receiverId") Long receiverId, 
                                                  @Param("receiverType") Integer receiverType);

    /**
     * Mark a notification as read.
     */
    int markAsRead(@Param("notificationId") Long notificationId);

    /**
     * Batch mark notifications as read.
     */
    int batchMarkAsRead(@Param("receiverId") Long receiverId, @Param("receiverType") Integer receiverType);
}

