package com.university.employment.controller;

import com.university.employment.common.PageResult;
import com.university.employment.common.Result;
import com.university.employment.entity.Activity;
import com.university.employment.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * Activity controller.
 */
@RestController
@RequestMapping("/api/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    /**
     * Retrieve a paginated list of activities.
     */
    @GetMapping("/page")
    public Result<PageResult<Activity>> getActivityPage(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) String keyword) {
        PageResult<Activity> result = activityService.getActivityPage(current, size, type, keyword);
        return Result.success(result);
    }

    /**
     * Create an activity (teacher portal).
     */
    @PostMapping
    public Result<Void> createActivity(@Valid @RequestBody Activity activity,
                                      @RequestHeader("User-Id") Long teacherId) {
        activity.setOrganizerId(teacherId);
        activityService.createActivity(activity);
        return Result.success();
    }

    /**
     * Update an activity (teacher portal).
     */
    @PutMapping("/{activityId}")
    public Result<Void> updateActivity(@PathVariable Long activityId,
                                      @Valid @RequestBody Activity activity,
                                      @RequestHeader("User-Id") Long teacherId) {
        activity.setId(activityId);
        activity.setOrganizerId(teacherId);
        activityService.updateActivity(activity);
        return Result.success();
    }

    /**
     * Register for an activity.
     */
    @PostMapping("/{activityId}/register")
    public Result<Void> registerActivity(@PathVariable Long activityId,
                                        @RequestParam Integer participantType,
                                        @RequestHeader("User-Id") Long participantId) {
        activityService.registerActivity(activityId, participantId, participantType);
        Result<Void> result = Result.success();
        result.setMessage("Registration successful");
        return result;
    }

    /**
     * Review activity registrations (teacher portal).
     */
    @PutMapping("/registration/{registrationId}/audit")
    public Result<Void> auditActivityRegistration(@PathVariable Long registrationId,
                                                 @RequestParam Integer status,
                                                 @RequestParam(required = false) String remark,
                                                 @RequestHeader("User-Id") Long teacherId) {
        activityService.auditActivityRegistration(registrationId, status, remark);
        return Result.success();
    }

    /**
     * Generate a check-in QR code (teacher portal).
     */
    @GetMapping("/{activityId}/qr-code")
    public Result<String> generateCheckInQrCode(@PathVariable Long activityId,
                                               @RequestHeader("User-Id") Long teacherId) {
        String qrCode = activityService.generateCheckInQrCode(activityId);
        return Result.success(qrCode);
    }

    /**
     * Export the registration roster (teacher portal).
     */
    @GetMapping("/{activityId}/export")
    public Result<byte[]> exportRegistrationList(@PathVariable Long activityId,
                                                @RequestHeader("User-Id") Long teacherId) {
        byte[] result = activityService.exportRegistrationList(activityId);
        return Result.success(result);
    }
}

