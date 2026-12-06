# 🎓 Smart Admission Management System

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.0-6DB33F?logo=springboot) ![Spring Security](https://img.shields.io/badge/Spring%20Security-6-6DB33F?logo=springsecurity) ![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white) ![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?logo=thymeleaf)

A full-stack web application that digitizes the complete college admission workflow — from student registration to admission letters, fee slips and bulk data management — with **role-based portals for Admins, Staff (Users) and Students**.

---

## ✨ Features

### 🔐 Authentication & Security
- Spring Security form login with **role-based access control** (`ADMIN`, `USER`, `STUDENT`)
- Passwords hashed with **BCrypt** (staff and students)
- **Forgot password** with e-mail OTP verification
- Change-password screens for every role

### 🛠️ Admin Portal
- Dashboard with admission overview
- Create, view, update and delete staff users
- Full **CRUD on student admission records**
- **Bulk delete** of selected records
- **Search / filter** students by text and numeric fields
- Generate **Admission Letter** and **Fee / Admission Slip** (print-ready)

### 👩‍💼 User (Staff) Portal
- Register students and capture admission details
- Edit, filter, view and delete records
- Generate admission letters and slips

### 🎒 Student Portal
- Self sign-up and login
- Fill in admission form and view submitted details
- Personal dashboard and profile

### 📊 Excel Import / Export (Apache POI)
- **Import** thousands of student records from `.xlsx`
- **Export** all student data to Excel
- Download a ready-made **Excel template** for imports

---

## 🧱 Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3, Spring MVC, Spring Data JPA (Hibernate) |
| Security | Spring Security 6, BCrypt |
| Frontend | Thymeleaf, HTML5, CSS3, Bootstrap, JavaScript |
| Database | MySQL 8 |
| Utilities | Apache POI (Excel), JavaMail (OTP e-mail), Lombok |

## 🏗️ Architecture

```
src/main/java/com/spring
├── Config/       # Spring Security config, custom UserDetails, login success handler
├── controller/   # Home, Admin, User, Student, ForgotPassword controllers
├── service/      # Business logic (students, users, e-mail OTP)
├── dao/          # Spring Data JPA repositories
├── entity/       # JPA entities: User, SignUp_Student, Students_Details
└── helper/       # Session & flash-message helpers
src/main/resources
├── templates/    # Thymeleaf views (admin/, user/, student/)
└── static/       # CSS, JS, images
```

Layered **Controller → Service → Repository** design with role-scoped URL spaces: `/admin/**`, `/user/**`, `/student/**`.

## ⚙️ Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+ (or use the bundled `mvnw`)
- MySQL 8

### 1. Clone
```bash
git clone https://github.com/sachinnayak7017/SmartAdmissionManagementSystem.git
cd SmartAdmissionManagementSystem
```

### 2. Configure environment
Secrets are **never** stored in code. Copy `.env.example` and set the values as environment variables:

| Variable | Description |
|---|---|
| `DB_URL` | JDBC URL, e.g. `jdbc:mysql://localhost:3306/smart_admission_db?createDatabaseIfNotExist=true` |
| `DB_USERNAME` / `DB_PASSWORD` | MySQL credentials |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | Gmail address + [App Password](https://myaccount.google.com/apppasswords) for OTP mails |

```bash
# Linux / macOS / Git Bash
export DB_PASSWORD=yourpass MAIL_USERNAME=you@gmail.com MAIL_PASSWORD=yourapppass
```

### 3. Run
```bash
./mvnw spring-boot:run
```
Open **http://localhost:8080**. Tables are created automatically (`ddl-auto=update`).

## 🗺️ Roadmap
- [ ] REST API + React front end
- [ ] Online fee payment integration
- [ ] Docker Compose setup
- [ ] Unit & integration tests

## 👨‍💻 Author
**Sachin Kumar** — Java Full Stack Developer
[GitHub](https://github.com/sachinnayak7017) · [LinkedIn](https://www.linkedin.com/in/sachin-kumar-860541286)

⭐ If you find this project useful, please give it a star!
