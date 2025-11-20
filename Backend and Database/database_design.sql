-- University Employment Data Analytics Platform database design

-- User table
CREATE TABLE `sys_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'User ID',
  `username` varchar(50) NOT NULL COMMENT 'Username',
  `password` varchar(100) NOT NULL COMMENT 'Password',
  `real_name` varchar(50) NOT NULL COMMENT 'Full name',
  `phone` varchar(20) DEFAULT NULL COMMENT 'Phone number',
  `email` varchar(100) DEFAULT NULL COMMENT 'Email address',
  `avatar` varchar(255) DEFAULT NULL COMMENT 'Avatar URL',
  `user_type` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'User type: 1-Student, 2-HR, 3-Teacher, 4-Administrator',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Status: 0-Disabled, 1-Enabled',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='User table';

-- Student information table
CREATE TABLE `student_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Record ID',
  `user_id` bigint(20) NOT NULL COMMENT 'User ID',
  `student_no` varchar(20) NOT NULL COMMENT 'Student number',
  `college` varchar(100) NOT NULL COMMENT 'College',
  `major` varchar(100) NOT NULL COMMENT 'Major',
  `grade` varchar(10) NOT NULL COMMENT 'Grade',
  `class_name` varchar(50) DEFAULT NULL COMMENT 'Class name',
  `gender` tinyint(1) DEFAULT NULL COMMENT 'Gender: 0-Female, 1-Male',
  `birth_date` date DEFAULT NULL COMMENT 'Birth date',
  `political_status` varchar(50) DEFAULT NULL COMMENT 'Political affiliation',
  `native_place` varchar(100) DEFAULT NULL COMMENT 'Place of origin',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`),
  UNIQUE KEY `uk_student_no` (`student_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Student information table';

-- Company information table
CREATE TABLE `company_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Company ID',
  `company_name` varchar(200) NOT NULL COMMENT 'Company name',
  `company_code` varchar(50) DEFAULT NULL COMMENT 'Unified social credit code',
  `industry` varchar(100) DEFAULT NULL COMMENT 'Industry',
  `company_size` varchar(50) DEFAULT NULL COMMENT 'Company size',
  `company_type` varchar(50) DEFAULT NULL COMMENT 'Company type',
  `address` varchar(255) DEFAULT NULL COMMENT 'Address',
  `website` varchar(255) DEFAULT NULL COMMENT 'Website URL',
  `description` text COMMENT 'Company description',
  `logo` varchar(255) DEFAULT NULL COMMENT 'Logo URL',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Status: 0-Disabled, 1-Enabled',
  `is_verified` tinyint(1) NOT NULL DEFAULT '0' COMMENT 'Verification flag: 0-Unverified, 1-Verified',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_name` (`company_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Company information table';

-- HR information table
CREATE TABLE `hr_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Record ID',
  `user_id` bigint(20) NOT NULL COMMENT 'User ID',
  `company_id` bigint(20) NOT NULL COMMENT 'Company ID',
  `department` varchar(100) DEFAULT NULL COMMENT 'Department',
  `position` varchar(100) DEFAULT NULL COMMENT 'Position title',
  `work_phone` varchar(20) DEFAULT NULL COMMENT 'Work phone',
  `work_email` varchar(100) DEFAULT NULL COMMENT 'Work email',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`),
  KEY `idx_company_id` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='HR information table';

-- Job position table
CREATE TABLE `job_position` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Job ID',
  `company_id` bigint(20) NOT NULL COMMENT 'Company ID',
  `hr_id` bigint(20) NOT NULL COMMENT 'HR ID',
  `title` varchar(200) NOT NULL COMMENT 'Job title',
  `industry` varchar(100) DEFAULT NULL COMMENT 'Industry',
  `city` varchar(50) DEFAULT NULL COMMENT 'City',
  `salary_min` int(11) DEFAULT NULL COMMENT 'Minimum salary',
  `salary_max` int(11) DEFAULT NULL COMMENT 'Maximum salary',
  `education_requirement` varchar(50) DEFAULT NULL COMMENT 'Education requirement',
  `work_experience` varchar(50) DEFAULT NULL COMMENT 'Work experience requirement',
  `job_type` varchar(50) DEFAULT NULL COMMENT 'Job type',
  `description` text COMMENT 'Job description',
  `requirements` text COMMENT 'Role requirements',
  `benefits` text COMMENT 'Benefits',
  `deadline` datetime DEFAULT NULL COMMENT 'Application deadline',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Status: 0-Offline, 1-Online',
  `view_count` int(11) NOT NULL DEFAULT '0' COMMENT 'View count',
  `apply_count` int(11) NOT NULL DEFAULT '0' COMMENT 'Application count',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_hr_id` (`hr_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Job position table';

-- Resume table
CREATE TABLE `resume` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Resume ID',
  `student_id` bigint(20) NOT NULL COMMENT 'Student ID',
  `title` varchar(200) NOT NULL COMMENT 'Resume title',
  `basic_info` json COMMENT 'Basic information JSON',
  `education_info` json COMMENT 'Education history JSON',
  `project_info` json COMMENT 'Project experience JSON',
  `skill_info` json COMMENT 'Skills JSON',
  `award_info` json COMMENT 'Awards JSON',
  `attachment_url` varchar(255) DEFAULT NULL COMMENT 'Attachment URL',
  `completeness` int(3) NOT NULL DEFAULT '0' COMMENT 'Completeness percentage',
  `is_default` tinyint(1) NOT NULL DEFAULT '0' COMMENT 'Default resume flag',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  KEY `idx_student_id` (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Resume table';

-- Job application table
CREATE TABLE `job_application` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Application ID',
  `student_id` bigint(20) NOT NULL COMMENT 'Student ID',
  `job_id` bigint(20) NOT NULL COMMENT 'Job ID',
  `resume_id` bigint(20) NOT NULL COMMENT 'Resume ID',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Status: 1-Applied, 2-Reviewed, 3-Interview invited, 4-Hired, 5-Rejected',
  `message` text COMMENT 'Message content',
  `attachment_url` varchar(255) DEFAULT NULL COMMENT 'Attachment URL',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_job` (`student_id`, `job_id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Job application table';

-- Application status log table
CREATE TABLE `application_status_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Log ID',
  `application_id` bigint(20) NOT NULL COMMENT 'Application ID',
  `from_status` tinyint(1) DEFAULT NULL COMMENT 'Previous status',
  `to_status` tinyint(1) NOT NULL COMMENT 'New status',
  `operator_id` bigint(20) NOT NULL COMMENT 'Operator ID',
  `operator_type` tinyint(1) NOT NULL COMMENT 'Operator type: 1-Student, 2-HR, 3-Teacher, 4-Administrator',
  `remark` varchar(500) DEFAULT NULL COMMENT 'Remark',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  PRIMARY KEY (`id`),
  KEY `idx_application_id` (`application_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Application status log table';

-- Job favorite table
CREATE TABLE `job_favorite` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Favorite ID',
  `student_id` bigint(20) NOT NULL COMMENT 'Student ID',
  `job_id` bigint(20) NOT NULL COMMENT 'Job ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_job` (`student_id`, `job_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Job favorite table';

-- Activity table
CREATE TABLE `activity` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Activity ID',
  `title` varchar(200) NOT NULL COMMENT 'Activity title',
  `type` tinyint(1) NOT NULL COMMENT 'Activity type: 1-Information session, 2-Career fair',
  `description` text COMMENT 'Activity description',
  `start_time` datetime NOT NULL COMMENT 'Start time',
  `end_time` datetime NOT NULL COMMENT 'End time',
  `location` varchar(255) NOT NULL COMMENT 'Location',
  `max_participants` int(11) DEFAULT NULL COMMENT 'Maximum participants',
  `current_participants` int(11) NOT NULL DEFAULT '0' COMMENT 'Current participants',
  `organizer_id` bigint(20) NOT NULL COMMENT 'Organizer ID (teacher ID)',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Status: 0-Cancelled, 1-Active, 2-Completed',
  `registration_deadline` datetime DEFAULT NULL COMMENT 'Registration deadline',
  `check_in_qr_code` varchar(255) DEFAULT NULL COMMENT 'Check-in QR code',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  KEY `idx_organizer_id` (`organizer_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Activity table';

-- Activity registration table
CREATE TABLE `activity_registration` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Registration ID',
  `activity_id` bigint(20) NOT NULL COMMENT 'Activity ID',
  `student_id` bigint(20) DEFAULT NULL COMMENT 'Student ID',
  `company_id` bigint(20) DEFAULT NULL COMMENT 'Company ID',
  `participant_type` tinyint(1) NOT NULL COMMENT 'Participant type: 1-Student, 2-Company',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Status: 1-Pending review, 2-Approved, 3-Rejected',
  `remark` varchar(500) DEFAULT NULL COMMENT 'Remark',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_activity_student` (`activity_id`, `student_id`),
  UNIQUE KEY `uk_activity_company` (`activity_id`, `company_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Activity registration table';

-- Notification table
CREATE TABLE `notification` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Notification ID',
  `receiver_id` bigint(20) NOT NULL COMMENT 'Receiver ID',
  `receiver_type` tinyint(1) NOT NULL COMMENT 'Receiver type: 1-Student, 2-HR, 3-Teacher, 4-Administrator',
  `title` varchar(200) NOT NULL COMMENT 'Notification title',
  `content` text NOT NULL COMMENT 'Notification content',
  `type` tinyint(1) NOT NULL COMMENT 'Notification type: 1-System message, 2-Application status, 3-Activity reminder',
  `related_id` bigint(20) DEFAULT NULL COMMENT 'Related entity ID',
  `is_read` tinyint(1) NOT NULL DEFAULT '0' COMMENT 'Read flag: 0-Unread, 1-Read',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `read_time` datetime DEFAULT NULL COMMENT 'Read time',
  PRIMARY KEY (`id`),
  KEY `idx_receiver` (`receiver_id`, `receiver_type`),
  KEY `idx_is_read` (`is_read`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Notification table';

-- Company audit table
CREATE TABLE `company_audit` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Audit ID',
  `company_id` bigint(20) NOT NULL COMMENT 'Company ID',
  `auditor_id` bigint(20) NOT NULL COMMENT 'Auditor ID (teacher ID)',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Status: 1-Pending review, 2-Approved, 3-Rejected',
  `audit_materials` json COMMENT 'Audit materials JSON',
  `audit_opinion` text COMMENT 'Audit remarks',
  `audit_time` datetime DEFAULT NULL COMMENT 'Audit time',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (`id`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_auditor_id` (`auditor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Company audit table';

-- Operation log table
CREATE TABLE `operation_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Log ID',
  `user_id` bigint(20) NOT NULL COMMENT 'User ID',
  `user_type` tinyint(1) NOT NULL COMMENT 'User type',
  `operation` varchar(100) NOT NULL COMMENT 'Operation name',
  `method` varchar(200) DEFAULT NULL COMMENT 'Request method',
  `params` text COMMENT 'Request parameters',
  `ip` varchar(50) DEFAULT NULL COMMENT 'IP address',
  `location` varchar(100) DEFAULT NULL COMMENT 'Operation location',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Operation log table';
