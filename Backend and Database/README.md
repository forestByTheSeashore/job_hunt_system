# University Employment Data Analytics Platform – Backend

## Overview

This Spring Boot service powers a university employment platform that serves students, HR partners, teachers, and administrators. The API exposes job search, application tracking, resume management, activity coordination, notifications, and administrative tooling required for a complete campus recruitment workflow.

## Tech Stack

- **Framework**: Spring Boot 2.7.14  
- **Database**: MySQL 8.0  
- **ORM**: MyBatis-Plus 3.5.3.1  
- **Connection pool**: Druid 1.2.18  
- **Security**: Spring Security + JWT (JJWT 0.11.5)  
- **Utilities**: Hutool 5.8.20, FastJSON 2.0.32  
- **Caching**: Redis 6+

## Project Structure

```
src/main/java/com/university/employment/
├── controller/             # REST controllers (job, application, resume, activity, notification)
├── service/                # Service interfaces and implementations
├── mapper/                 # MyBatis-Plus mapper interfaces
├── entity/                 # Entity models with base audit fields
├── dto/                    # Request DTOs (JobSearchDTO, JobApplicationDTO, ...)
├── vo/                     # Response view objects
├── enums/                  # Enumerations (UserType, ApplicationStatus, ...)
├── config/                 # Spring configuration (MyBatis-Plus, security)
├── utils/                  # Utility classes (JWT helpers)
├── common/                 # Shared response wrappers (Result, PageResult)
└── EmploymentPlatformApplication.java  # Application entry point
```

## Core Feature Domains

### Student portal
- Multi-criteria job search (industry, city, salary, education, keywords).  
- Job detail pages with description, requirements, deadlines, and company information.  
- One-click applications, favorites, and a status timeline for every submission.  
- Resume workspace with sectioned editing, attachment upload, and PDF export.  
- Activity catalog for presentations and job fairs with real-time registration status.  
- Notification center aggregating system alerts, application updates, and activity reminders.

### HR portal
- Job publishing and management with card/table views, bulk actions, copy, and lifecycle controls.  
- Candidate workspace combining list navigation with resume preview and status transitions.  
- Campus activity participation, including registration management and documentation.  
- Exposure, view, and application analytics for each posting.

### Teacher portal
- Activity creation, participant review, QR-code based check-in, and roster exports.  
- Employment dashboards visualising industry distribution, role categories, and regional flow.  
- Enterprise qualification review with material inspection and audit history.

### Administrator portal
- User and role management across all personas.  
- Operation log auditing and system configuration.  
- Governance interfaces for teacher and HR permissions.

## Database Highlights

Key tables include:

`sys_user`, `student_info`, `company_info`, `hr_info`, `job_position`, `resume`, `job_application`,  
`application_status_log`, `job_favorite`, `activity`, `activity_registration`, `notification`,  
`company_audit`, `operation_log`.

The schema and sample indexing strategy are documented in `database_design.sql`.

## API Surface (selected)

### Job APIs
- `POST /api/job/page` – Paginated job listings with filters.  
- `GET /api/job/{jobId}` – Job detail.  
- `POST /api/job/publish` – Publish a job (HR).  
- `PUT /api/job/{jobId}` – Update a job (HR).  
- `PUT /api/job/{jobId}/status` – Toggle job availability (HR).

### Application APIs
- `POST /api/application/apply` – Submit an application (student).  
- `GET /api/application/student/page` – Student application history.  
- `GET /api/application/hr/page` – HR-side application view.  
- `PUT /api/application/{applicationId}/status` – Update application status (HR).

### Resume APIs
- `POST /api/resume` – Create resume.  
- `PUT /api/resume/{resumeId}` – Update resume.  
- `GET /api/resume/student` – Retrieve student resumes.  
- `PUT /api/resume/{resumeId}/default` – Set default resume.

### Activity APIs
- `GET /api/activity/page` – Paginated activity list.  
- `POST /api/activity` – Create activity (teacher).  
- `POST /api/activity/{activityId}/register` – Register for an activity.  
- `PUT /api/activity/registration/{registrationId}/audit` – Audit registration (teacher).

### Notification APIs
- `GET /api/notification/page` – Paginated notifications.  
- `PUT /api/notification/{notificationId}/read` – Mark as read.  
- `GET /api/notification/unread-count` – Unread count badge.

## Deployment Guide

### Prerequisites
- JDK 8 or later  
- Maven 3.6+  
- MySQL 8.0+  
- Redis 6.0+

### Steps
1. Create the schema and run `database_design.sql`.  
2. Update database and Redis credentials in `src/main/resources/application.yml`.  
3. Build: `mvn clean install`.  
4. Run: `java -jar target/employment-platform-1.0.0.jar`.

### Configuration Notes
- JWT secret is configured in `JwtUtils`.  
- File upload size limits live in `application.yml`.  
- Logical deletion and audit fields are managed via `BaseEntity` and MyBatis-Plus handlers.

## Coding Guidelines

- Use Lombok for boilerplate reduction.  
- Wrap API responses with `Result` / `PageResult`.  
- Validate request payloads using `@Valid` and `javax.validation` annotations.  
- Keep repository layer thin; encapsulate business logic inside services.  
- Follow consistent naming: snake_case columns, `id` as primary key, `deleted` for soft deletes.

## Future Enhancements

- Richer analytics and reporting dashboards.  
- Pluggable file/object storage for attachments.  
- End-to-end CI/CD pipeline and infrastructure-as-code templates.  
- Automated integration tests for critical flows.
