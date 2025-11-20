package com.university.employment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.common.PageResult;
import com.university.employment.entity.Notification;
import com.university.employment.mapper.NotificationMapper;
import com.university.employment.service.NotificationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Notification service implementation.
 */
@Service
public class NotificationServiceImpl extends ServiceImpl<NotificationMapper, Notification> implements NotificationService {

    @Override
    public PageResult<Notification> getUserNotificationPage(Long receiverId, Integer receiverType, Long current, Long size) {
        Page<Notification> page = new Page<>(current, size);
        IPage<Notification> notificationPage = baseMapper.selectUserNotificationPage(page, receiverId, receiverType);
        
        return new PageResult<>(notificationPage.getRecords(), notificationPage.getTotal(), 
                               notificationPage.getCurrent(), notificationPage.getSize());
    }

    @Override
    @Transactional
    public void markAsRead(Long notificationId) {
        baseMapper.markAsRead(notificationId);
    }

    @Override
    @Transactional
    public void batchMarkAsRead(Long receiverId, Integer receiverType) {
        baseMapper.batchMarkAsRead(receiverId, receiverType);
    }

    @Override
    public Integer getUnreadCount(Long receiverId, Integer receiverType) {
        LambdaQueryWrapper<Notification> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notification::getReceiverId, receiverId)
               .eq(Notification::getReceiverType, receiverType)
               .eq(Notification::getIsRead, 0);
        
        return Math.toIntExact(count(wrapper));
    }

    @Override
    @Transactional
    public void sendNotification(Long receiverId, Integer receiverType, String title, String content, Integer type, Long relatedId) {
        Notification notification = new Notification();
        notification.setReceiverId(receiverId);
        notification.setReceiverType(receiverType);
        notification.setTitle(title);
        notification.setContent(content);
        notification.setType(type);
        notification.setRelatedId(relatedId);
        notification.setIsRead(0);
        
        save(notification);
    }
}

