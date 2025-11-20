package com.university.employment.service.impl;

import cn.hutool.extra.qrcode.QrCodeUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.common.PageResult;
import com.university.employment.entity.Activity;
import com.university.employment.entity.ActivityRegistration;
import com.university.employment.entity.CompanyInfo;
import com.university.employment.entity.StudentInfo;
import com.university.employment.entity.SysUser;
import com.university.employment.mapper.ActivityMapper;
import com.university.employment.mapper.ActivityRegistrationMapper;
import com.university.employment.mapper.CompanyInfoMapper;
import com.university.employment.mapper.StudentInfoMapper;
import com.university.employment.mapper.SysUserMapper;
import com.university.employment.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Activity service implementation.
 */
@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {

    @Autowired
    private ActivityRegistrationMapper registrationMapper;

    @Autowired
    private StudentInfoMapper studentInfoMapper;

    @Autowired
    private CompanyInfoMapper companyInfoMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public PageResult<Activity> getActivityPage(Long current, Long size, Integer type, String keyword) {
        Page<Activity> page = new Page<>(current, size);
        
        Map<String, Object> params = new HashMap<>();
        params.put("type", type);
        params.put("keyword", keyword);
        
        IPage<Activity> activityPage = baseMapper.selectActivityPage(page, params);
        
        return new PageResult<>(activityPage.getRecords(), activityPage.getTotal(), 
                               activityPage.getCurrent(), activityPage.getSize());
    }

    @Override
    @Transactional
    public void createActivity(Activity activity) {
        activity.setStatus(1);
        activity.setCurrentParticipants(0);
        save(activity);
    }

    @Override
    @Transactional
    public void updateActivity(Activity activity) {
        updateById(activity);
    }

    @Override
    @Transactional
    public void registerActivity(Long activityId, Long participantId, Integer participantType) {
        Activity activity = getById(activityId);
        if (activity == null) {
            throw new RuntimeException("Activity not found");
        }
        if (activity.getStatus() == null || activity.getStatus() != 1) {
            throw new RuntimeException("Activity is not open for registration");
        }
        if (activity.getRegistrationDeadline() != null
                && LocalDateTime.now().isAfter(activity.getRegistrationDeadline())) {
            throw new RuntimeException("Registration has closed");
        }
        if (activity.getMaxParticipants() != null && activity.getCurrentParticipants() != null
                && activity.getCurrentParticipants() >= activity.getMaxParticipants()) {
            throw new RuntimeException("Activity capacity has been reached");
        }

        // Check whether the participant has already registered.
        LambdaQueryWrapper<ActivityRegistration> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ActivityRegistration::getActivityId, activityId);

        if (participantType == 1) {
            wrapper.eq(ActivityRegistration::getStudentId, participantId);
        } else {
            wrapper.eq(ActivityRegistration::getCompanyId, participantId);
        }
        
        if (registrationMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("You have already registered for this activity");
        }
        
        // Create a registration record.
        ActivityRegistration registration = new ActivityRegistration();
        registration.setActivityId(activityId);
        registration.setParticipantType(participantType);
        registration.setStatus(1); // Pending review
        
        if (participantType == 1) {
            registration.setStudentId(participantId);
        } else {
            registration.setCompanyId(participantId);
        }

        registrationMapper.insert(registration);

        // Increase the activity participant count.
        int updated = baseMapper.increaseParticipants(activityId);
        if (updated == 0) {
            throw new RuntimeException("Activity capacity has been reached");
        }
    }

    @Override
    @Transactional
    public void auditActivityRegistration(Long registrationId, Integer status, String remark) {
        ActivityRegistration registration = registrationMapper.selectById(registrationId);
        if (registration == null) {
            throw new RuntimeException("Registration record not found");
        }
        
        registration.setStatus(status);
        registration.setRemark(remark);
        registrationMapper.updateById(registration);
    }

    @Override
    public String generateCheckInQrCode(Long activityId) {
        Activity activity = getById(activityId);
        if (activity == null) {
            throw new RuntimeException("Activity not found");
        }

        String qrContent = "activity:" + activityId + ":" + System.currentTimeMillis();
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            QrCodeUtil.generate(qrContent, 300, 300, "png", outputStream);
            String base64 = Base64.getEncoder().encodeToString(outputStream.toByteArray());

            Activity update = new Activity();
            update.setId(activityId);
            update.setCheckInQrCode(base64);
            updateById(update);

            return "data:image/png;base64," + base64;
        } catch (IOException e) {
            throw new RuntimeException("Failed to generate QR code", e);
        }
    }

    @Override
    public byte[] exportRegistrationList(Long activityId) {
        Activity activity = getById(activityId);
        if (activity == null) {
            throw new RuntimeException("Activity not found");
        }

        LambdaQueryWrapper<ActivityRegistration> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ActivityRegistration::getActivityId, activityId)
               .orderByAsc(ActivityRegistration::getCreateTime);

        List<ActivityRegistration> registrations = registrationMapper.selectList(wrapper);
        if (registrations.isEmpty()) {
            return "Registration ID,Activity Title,Participant Type,Participant Name,Status,Remark,Registration Time\n"
                    .getBytes(StandardCharsets.UTF_8);
        }

        Set<Long> studentIds = registrations.stream()
                .filter(reg -> Objects.equals(reg.getParticipantType(), 1))
                .map(ActivityRegistration::getStudentId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        Map<Long, SysUser> userMap = studentIds.isEmpty()
                ? Collections.emptyMap()
                : sysUserMapper.selectBatchIds(studentIds).stream()
                .collect(Collectors.toMap(SysUser::getId, Function.identity()));

        Set<Long> companyIds = registrations.stream()
                .filter(reg -> Objects.equals(reg.getParticipantType(), 2))
                .map(ActivityRegistration::getCompanyId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        Map<Long, CompanyInfo> companyMap = companyIds.isEmpty()
                ? Collections.emptyMap()
                : companyInfoMapper.selectBatchIds(companyIds).stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(CompanyInfo::getId, Function.identity()));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder builder = new StringBuilder();
        builder.append("Registration ID,Activity Title,Participant Type,Participant Name,Status,Remark,Registration Time").append('\n');

        for (ActivityRegistration registration : registrations) {
            builder.append(registration.getId()).append(',')
                    .append(escapeCsv(activity.getTitle())).append(',')
                    .append(escapeCsv(getParticipantTypeDesc(registration.getParticipantType()))).append(',')
                    .append(escapeCsv(resolveParticipantName(registration, userMap, companyMap)))
                    .append(',').append(escapeCsv(getRegistrationStatusDesc(registration.getStatus())))
                    .append(',').append(escapeCsv(registration.getRemark()))
                    .append(',').append(escapeCsv(formatDateTime(registration.getCreateTime(), formatter)))
                    .append('\n');
        }

        return builder.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String formatDateTime(LocalDateTime time, DateTimeFormatter formatter) {
        return time == null ? "" : formatter.format(time);
    }

    private String resolveParticipantName(ActivityRegistration registration,
                                           Map<Long, SysUser> userMap,
                                           Map<Long, CompanyInfo> companyMap) {
        if (Objects.equals(registration.getParticipantType(), 1)) {
            SysUser user = userMap.get(registration.getStudentId());
            if (user != null) {
                return user.getRealName();
            }
            StudentInfo studentInfo = studentInfoMapper.selectOne(new LambdaQueryWrapper<StudentInfo>()
                    .eq(StudentInfo::getUserId, registration.getStudentId())
                    .last("LIMIT 1"));
            if (studentInfo != null) {
                return studentInfo.getStudentNo();
            }
        } else if (Objects.equals(registration.getParticipantType(), 2)) {
            CompanyInfo companyInfo = companyMap.get(registration.getCompanyId());
            if (companyInfo != null) {
                return companyInfo.getCompanyName();
            }
        }
        return "";
    }

    private String getParticipantTypeDesc(Integer participantType) {
        if (Objects.equals(participantType, 1)) {
            return "Student";
        }
        if (Objects.equals(participantType, 2)) {
            return "Company";
        }
        return "Unknown";
    }

    private String getRegistrationStatusDesc(Integer status) {
        if (Objects.equals(status, 1)) {
            return "Pending review";
        }
        if (Objects.equals(status, 2)) {
            return "Approved";
        }
        if (Objects.equals(status, 3)) {
            return "Rejected";
        }
        return "Unknown";
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        String processed = value.replace("\"", "\"\"");
        if (processed.contains(",") || processed.contains("\n") || processed.contains("\r")) {
            return '"' + processed + '"';
        }
        return processed;
    }
}
