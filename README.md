# University Job Hunt System

Campus-wide employment management suite covering a Spring Boot backend, a data-rich MySQL schema, and a browser-based demo frontend. The platform supports students, HR partners, teachers, and administrators through job search, resume workflows, campus activity coordination, and operational analytics.

## Repository layout

| Path | Purpose |
| --- | --- |
| `Backend and Database/` | Spring Boot service plus database assets (`database_design.sql`, architecture notes, quick start). |
| `Backend and Database/src/main/java` | Controllers, services, mappers, DTO/VO models, enums, and shared utilities. |
| `Backend and Database/src/main/resources` | `application.yml`, mapper XML, and seed configuration. |
| `Frontend/` | Standalone HTML/CSS/ES modules for the multi-role demo, with assets, state store, and mock data. |
| `Frontend/database/mysql_schema.sql` | Simplified schema snapshot aligned with the mock frontend. |
| `Frontend/LOGIN_CREDENTIALS.md`, `Frontend/user_manual.md`, `Frontend/technique_manual.md` | Role walkthroughs, demo accounts, and operating instructions. |

## Feature highlights

- **Student portal**: advanced job search, favorites, resume workspace, application timeline, and activity enrollment with notifications.
- **HR portal**: job publishing lifecycle, candidate pipeline status changes, analytics widgets, and campus activity participation.
- **Teacher portal**: activity scheduling, enterprise approvals, QR-code attendance, and employment dashboards.
- **Admin portal**: user and role governance, enterprise qualification audits, system metrics, and operation log review.
- **Shared services**: JWT auth, Redis-backed caching for hot lists and counters, structured operation logs, and asynchronous notifications.

## Technology stack

- **Backend**: Java 21, Spring Boot 2.7.14, Spring Security, MyBatis-Plus, Druid, Redis, Hutool, FastJSON, JJWT, PDFBox.
- **Database**: MySQL 8.0 schema with soft-delete auditing, status logs, and Redis for cache/counter workloads.
- **Frontend demo**: Vanilla ES modules with modular views (`src/views`), global store (`src/state/store.js`), mock data, and utility components (QR generator, i18n helpers, toast notifications).

## Getting started

### 1. Prerequisites

- JDK 21+
- Maven 3.6+
- Node.js 18+ (for running `npx serve` in the frontend, optional if opening `index.html` directly)
- MySQL 8.0+
- Redis 6.0+

### 2. Backend setup

1. **Install dependencies**
   ```bash
   cd "Backend and Database"
   mvn clean install
   ```
2. **Provision the database**
   ```sql
   CREATE DATABASE employment_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   -- Create a dedicated MySQL user or reuse your existing credentials.
   ```
   ```bash
   mysql -u <user> -p employment_platform < database_design.sql
   ```
3. **Configure Spring Boot**
   Edit `src/main/resources/application.yml` with your MySQL and Redis hosts, ports, usernames, and passwords. Keep JWT secrets and file upload limits aligned with `JwtUtils` and the provided config comments.
4. **Run the service**
   ```bash
   mvn spring-boot:run
   # or
   java -jar target/employment-platform-1.0.0.jar
   ```
5. **Smoke test**
   ```bash
   curl http://localhost:8080/actuator/health
   curl -X POST http://localhost:8080/api/job/page -H "Content-Type: application/json" -d "{\"current\":1,\"size\":10}"
   ```

### 3. Frontend demo

1. ```bash
   cd Frontend
   npx serve --listen tcp://127.0.0.1:5000
   ```
   (Any static HTTP server works; you can also double-click `index.html` for a quick preview.)
2. Launch the printed URL (default `http://127.0.0.1:5000`) and log in with one of the demo roles.
3. Clear demo data with the **Reset State** button or by removing the `career-platform-state` item in browser `localStorage`.

### 4. Demo credentials

| Role | Username | Password | Notes |
| --- | --- | --- | --- |
| Student | `student` | `student123` | Browse/apply, manage resumes, register for activities. |
| HR | `hr` | `hr123` | Publish jobs, move candidates, submit campus registrations. |
| Teacher | `teacher` | `teacher123` | Approve enterprises, manage events, view analytics. |
| Admin | `admin` | `admin123` | Configure users, roles, and audit logs. |

Passwords are for development only; update them before any real deployment.

## Development tips

- Keep request validation close to controllers with `@Valid`; wrap responses with `Result` / `PageResult` to preserve consistent payloads.
- Redis keys follow the conventions listed in `Backend and Database/ARCHITECTURE.md` (e.g., `job:list:{sha}`, `notification:unread:{userId}:{type}`).
- Mapper XML lives under `src/main/resources/mapper`; avoid inline SQL inside services.
- Use `database_design.sql` as the source of truth for schema migrations and `Frontend/database/mysql_schema.sql` if you only need the lightweight demo schema.
- Helpful Maven commands:
  ```bash
  mvn clean              # Remove build output
  mvn test               # Run unit tests
  mvn package -DskipTests
  ```

## Documentation map

- `Backend and Database/README.md` - API overview, feature breakdown, deployment checklist.
- `Backend and Database/QUICK_START.md` - detailed environment prep and troubleshooting.
- `Backend and Database/ARCHITECTURE.md` - layered design, caching, security, and operations notes.
- `Frontend/README.md` - browser demo walkthrough and helper tooling.
- `Frontend/user_manual.md` - step-by-step tour for each persona.
- `Frontend/technique_manual.md` - implementation explanation for the front-end prototype.

Use these references when diving deeper into a specific persona, module, or subsystem.
