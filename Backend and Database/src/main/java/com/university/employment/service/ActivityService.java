package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.entity.Activity;

/**
 * Activity service interface.
 */
public interface ActivityService extends IService<Activity> {

    /**
     * Retrieve a paginated list of activities.
     */
    PageResult<Activity> getActivityPage(Long current, Long size, Integer type, String keyword);

    /**
     * Create an activity.
     */
    void createActivity(Activity activity);

    /**
     * Update an activity.
     */
    void updateActivity(Activity activity);

    /**
     * Register for an activity.
     */
    void registerActivity(Long activityId, Long participantId, Integer participantType);

    /**
     * Review an activity registration.
     */
    void auditActivityRegistration(Long registrationId, Integer status, String remark);

    /**
     * Generate a check-in QR code.
     */
    String generateCheckInQrCode(Long activityId);

    /**
     * Export the registration roster.
     */
    byte[] exportRegistrationList(Long activityId);
}

