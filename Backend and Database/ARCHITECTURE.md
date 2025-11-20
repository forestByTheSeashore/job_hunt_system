# University Employment Data Analytics Platform – System Architecture

## Overall Architecture

The platform follows a layered architecture that separates presentation, business logic, and data access responsibilities.

- **Frontend layer**  
  - Student portal: job discovery, application tracking, resume management, activity enrollment.  
  - HR portal: job publishing, candidate review, interview scheduling, activity participation.  
  - Teacher portal: activity creation, participant auditing, performance dashboards, enterprise reviews.  
  - Administrator portal: user and role management, enterprise audits, system configuration, operation logs.
- **API gateway**  
  Handles request routing, authentication, rate limiting, and request logging before delegating to backend services.
- **Application services**  
  Spring Boot controllers expose REST APIs, service classes orchestrate business logic, and MyBatis-Plus mappers encapsulate persistence.
- **Infrastructure layer**  
  MySQL stores transactional data, Redis accelerates high-read workloads and counters, while object storage (or local disk) persists attachments such as resumes.

## Runtime Flow

### 1. Authentication and access control
1. Client submits credentials to `/api/auth/**`.
2. Backend validates the password (BCrypt) and issues a JWT containing user ID, type, and username.
3. Subsequent requests include the token in the header; the gateway authorizes access based on role mappings.

### 2. Student application workflow
1. Student browses job listings (paginated query with filters such as industry, city, salary).
2. Student selects a resume and submits an application; the system validates duplicate submissions and ownership.
3. The application is persisted, view/apply counters are updated, and a status-change log entry is recorded.
4. Both HR and student receive notifications that reflect the current status of the application.

### 3. HR review workflow
1. HR accesses their job postings and associated applications through dedicated endpoints.
2. HR updates application statuses (e.g., reviewed, interview invited, hired, rejected); the platform writes audit logs for each change.
3. Batch status updates share the same validation and logging routines to ensure consistency.

### 4. Teacher-led activity management
1. Teachers create campus activities, define participant quotas, and publish registration deadlines.
2. Students or companies register; duplicate registrations and capacity limits are enforced transactionally.
3. Teachers audit registrations, export participant lists, and generate QR codes for on-site check-in.
4. Registration CSV exports include participant meta-data merged from user and company tables.

## Database Design

### 3.1 Core entities
- `SysUser` – master user record; extended by `StudentInfo`, `HrInfo`, and teacher-specific data.  
- `CompanyInfo` – enterprise metadata paired with `CompanyAudit` records for qualification review.  
- `JobPosition`, `JobApplication`, `JobFavorite`, and `ApplicationStatusLog` – encapsulate recruitment workflows.  
- `Resume` – serialized resume content and completeness scores.  
- `Activity` and `ActivityRegistration` – activity management and sign-up tracking.  
- `Notification` and `OperationLog` – cross-cutting communication and audit trails.

### 3.2 Indexing strategy
```sql
-- Primary runtime indexes
CREATE INDEX idx_job_position_company_id ON job_position(company_id);
CREATE INDEX idx_job_position_status ON job_position(status);
CREATE INDEX idx_job_application_student_id ON job_application(student_id);
CREATE INDEX idx_job_application_job_id ON job_application(job_id);
CREATE INDEX idx_job_application_status ON job_application(status);
CREATE INDEX idx_activity_status ON activity(status);
CREATE INDEX idx_notification_receiver ON notification(receiver_id, receiver_type);
CREATE INDEX idx_notification_is_read ON notification(is_read);
```

## Caching Strategy

Redis is used to reduce load on MySQL for hot datasets and counters.

| Cache type            | Key pattern                               | TTL      | Purpose                         |
|----------------------|--------------------------------------------|----------|---------------------------------|
| User profile         | `user:info:{userId}`                       | 30 min   | User detail lookups             |
| Job list             | `job:list:{sha}`                           | 10 min   | Filtered job search results     |
| Job detail           | `job:detail:{jobId}`                       | 30 min   | Job description and metadata    |
| Activity list        | `activity:list:{sha}`                      | 10 min   | Activity catalog                |
| Notification counter | `notification:unread:{userId}:{type}`      | 5 min    | Unread badge counts             |
| View counter         | `job:view:{jobId}`                         | 1 hour   | Buffered view statistics        |
| Apply counter        | `job:apply:{jobId}`                        | 1 hour   | Buffered application statistics |

## Security Design

- **Identity and authentication**: JWT-based stateless sessions, BCrypt password hashing, optional login throttling.  
- **Authorization**: Role-based access control aligned with user types, endpoint-level permissions, and data scoping.  
- **Data protection**: Parameter validation, SQL injection prevention (MyBatis-Plus), XSS/CSRF mitigation for exposed endpoints, and encryption for sensitive payloads.  
- **API hardening**: Request rate limiting at the gateway, consistent error handling with sanitized responses, and audit logging.

## Performance Optimization

- Pagination via MyBatis-Plus interceptors for every list endpoint.  
- Redis caching for hot queries and activity statistics.  
- Asynchronous notification delivery to decouple user actions from side effects.  
- Batched database updates for counters and status changes where possible.

## Operations & Monitoring

- Structured operation logs capture user, action, parameters, and origin IP for all privileged operations.  
- System health dashboards surface key metrics: application throughput, cache hit ratio, job/activity counts, and notification backlog.  
- Alerting rules monitor latency spikes, database connection pools, and cache saturation.

## Deployment Architecture

### Single-node deployment

A consolidated server can host Nginx (reverse proxy), the Spring Boot application, MySQL, and Redis for lightweight scenarios such as demos or coursework submissions.

### Scaled deployment

For production-like environments:
- Place Nginx or a managed load balancer in front of multiple Spring Boot instances.
- Run MySQL in a primary/replica configuration with automated backups.
- Deploy Redis in cluster mode to separate cache and counter workloads.
- Externalize static assets and resume attachments to object storage.

### DevOps considerations

- CI/CD pipeline builds the Maven project, runs automated tests, and publishes Docker images.  
- Environment-specific configuration is injected via profiles and secrets management.  
- Infrastructure as code (e.g., Terraform or Ansible) standardizes environment provisioning.
