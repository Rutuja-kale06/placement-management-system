# Campus Placement & Recruitment Management System

Java Full Stack project (Spring Boot + MySQL + HTML/CSS/JS) for managing campus placements.

## Stack
- Java 21, Spring Boot 3.x (Web, Data JPA, Security, Validation)
- MySQL 8 (prod) / H2 (tests), Maven
- Frontend: HTML/CSS/JS served from `resources/static`

## Architecture
Frontend (HTML/CSS/JS) -> REST Controller -> Service (business rules) -> Repository (Spring Data JPA) -> MySQL

## Features (all phases)
- **Auth & roles:** register/login, BCrypt passwords, HTTP Basic auth, role-based access (`STUDENT`, `RECRUITER`, `ADMIN`)
- **Student:** create/update profile, view jobs, apply, track application status
- **Recruiter:** add company, post jobs, view applicants, shortlist/reject, schedule interviews
- **Admin/Placement Officer:** view students/companies/jobs/applications
- **Workflow rules:** duplicate-apply blocked (service + DB unique), deadline check, min-CGPA eligibility check, application status tracking, interview scheduling
- **Quality:** DTO layer, validation (`@Valid`), global exception handler, JUnit tests

## Project structure
```
src/main/java/com/placement/
  controller/   # REST APIs (Auth, Student, Company, Job, Application, Interview)
  service/      # business logic (eligibility, apply, auth)
  repository/   # Spring Data JPA
  entity/       # JPA entities (User, Student, Company, Job, Application, Interview)
  dto/          # request/response records
  config/       # SecurityConfig
  exception/    # ResourceNotFoundException, GlobalExceptionHandler
src/main/resources/static/  # index.html, student.html, recruiter.html, admin.html, css/, js/
```

## Database (MySQL)
- DB: `placement_management` (auto-created). Tables: `users, students, companies, jobs, applications, interviews`.
- Key constraints: `users.email` UNIQUE, `students.user_id` UNIQUE FK, `applications(student_id,job_id)` UNIQUE, FKs to company/job/student/application.
- JPA: `spring.jpa.hibernate.ddl-auto=update` (schema managed from entities).

## Run locally
1. Start MySQL (port 3306). Update `src/main/resources/application.properties` if your creds differ:
   - `spring.datasource.username` / `spring.datasource.password`
2. Run:
   ```powershell
   cd D:\java\placement-management-system
   .\mvnw.cmd spring-boot:run
   ```
3. Open http://localhost:8081 (port set to 8081; change `server.port` if needed).

## API (main)
- `POST /api/auth/register` `{name,email,password,role}` | `POST /api/auth/login`
- `/api/students` CRUD
- `/api/companies` CRUD
- `/api/jobs` CRUD (needs `companyId`)
- `POST /api/applications` `{studentId,jobId}` | `GET /api/applications/student/{id}` | `PATCH /api/applications/{id}/status`
- `/api/interviews` schedule/list/update (ADMIN/RECRUITER)

## Testing
```powershell
.\mvnw.cmd test
```
Uses H2 in-memory DB (`src/test/resources/application.properties`). Includes context-load + application eligibility/duplicate/deadline tests.

## Notes / interview points
- Controller handles HTTP, Service holds business rules, Repository talks to DB, DTO hides entity internals (e.g. password).
- Passwords hashed with BCrypt; roles enforced via Spring Security `SecurityFilterChain` + HTTP Basic.
- Duplicate applications prevented at both service and DB (`UNIQUE(student_id,job_id)`).
