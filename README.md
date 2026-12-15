# Job Portal & Recruitment Platform

- **Task ID:** JV-BN-003
- **Student Code:** DAS-BN-003
- **Company:** Data Alcott Systems
- **Task Link:** https://www.freeinternships.in/blog/
- **GitHub:** https://github.com/SusmithaDudukuri/job-portal-platform
- **YouTube Demo:** https://youtu.be/pbbDxqrN17E
- **Live URL:** https://job-portal-platform-mccc.onrender.com

---

## Project Overview

A complete **Job Portal and Recruitment Platform** built with **Spring Boot 3**, **Spring Security**, **Spring Data JPA**, **Thymeleaf**, and **MySQL** (H2 included for easy local testing).

### Features Implemented

| Feature | Status |
|---------|--------|
| User Registration & Login (Job Seeker / Employer) | ✅ |
| Role-based Access Control (Spring Security) | ✅ |
| Job Postings (Create, Edit, Close, Delete) | ✅ |
| Job Search & Filters (keyword, location, type, experience) | ✅ |
| Job Applications with Resume Upload | ✅ |
| Resume Management | ✅ |
| Employer Dashboard (jobs + applicants) | ✅ |
| Application Status Management | ✅ |
| Job Seeker Dashboard | ✅ |
| Candidate Search (for employers) | ✅ |
| Saved Jobs | ✅ |
| Job Alerts | ✅ |
| Company Profiles | ✅ |
| Responsive UI (Bootstrap 5) | ✅ |

---

## Technology Stack

- **Backend:** Java 17, Spring Boot 3.2.5, Spring Data JPA, Spring Security
- **Frontend:** Thymeleaf, Bootstrap 5, Bootstrap Icons
- **Database:** MySQL 8 (production) / H2 (local testing)
- **Build:** Maven
- **Security:** BCrypt password encoding, form login, role-based authorization

---

## Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.x (optional – H2 works out of the box)

---

## Quick Start (H2 – No MySQL needed)

```bash
# Clone / extract the project
cd job-portal-platform

# Run
./mvnw spring-boot:run
# OR
mvn spring-boot:run
```

Open: **http://localhost:8080**

### Demo Accounts

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| Employer | techcorp | employer123 |
| Employer | innovate | employer123 |
| Job Seeker | john_doe | seeker123 |
| Job Seeker | jane_smith | seeker123 |

---

## MySQL Setup (for submission)

1. Create database and user:

```sql
CREATE DATABASE jobportal_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'jobportal_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON jobportal_db.* TO 'jobportal_user'@'localhost';
FLUSH PRIVILEGES;
```

2. Edit `src/main/resources/application.properties`:
   - Comment out the H2 section
   - Uncomment the MySQL section
   - Set username/password

3. Run the application – tables are auto-created (`ddl-auto=update`).

4. Import sample data (optional): use `database.sql` or rely on `DataInitializer`.

---

## Project Structure

```
src/main/java/com/jobportal/
├── JobPortalApplication.java
├── config/          # Security, Web, DataInitializer
├── controller/      # Home, Auth, Job, Application, Employer, Seeker
├── entity/          # User, Job, Application, Profiles, Alerts, SavedJob
├── repository/      # JPA repositories
└── service/         # Business logic

src/main/resources/
├── application.properties
├── templates/       # Thymeleaf pages
└── static/
```

---

## How to Run Tests

```bash
mvn test
```

---

## Screenshots

(Add your screenshots here after running the application)

1. Home / Job Listings
2. Job Detail Page
3. Login / Register
4. Employer Dashboard
5. Post Job Form
6. Applications Management
7. Job Seeker Dashboard
8. Candidate Search
9. Job Alerts
10. Mobile Responsive View

---

## Learning Outcomes

- Spring Boot project structure and dependency management
- Spring Data JPA entity relationships (OneToOne, OneToMany, ManyToOne)
- Spring Security form login and role-based access
- File upload handling
- Thymeleaf templating with Bootstrap
- Full-stack CRUD operations for a real-world domain

---

## Submission Checklist

- [x] Spring Boot project with all entities, repositories, services, controllers
- [x] User authentication & role-based security
- [x] Job posting, application, resume upload
- [x] Employer & Job Seeker dashboards
- [x] Candidate search & Job alerts
- [x] Responsive design
- [x] README with setup instructions
- [x] Sample data initializer
- [ ] GitHub repository (push this project)
- [ ] Screenshots (min 7)
- [ ] Demo video (3–5 min)
- [ ] Live deployment (optional)
- [ ] Blog post on freeinternships.in

---

**Task Link (add in YouTube description & this README):**  
https://www.freeinternships.in/blog/
 
"## Project Completion" 
"Job Portal Platform development and testing completed." 
