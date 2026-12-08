# HostelPro – Hostel Management System

A full-stack **Hostel Management System** built using Java, Spring Boot, MySQL, HTML, CSS, Bootstrap, and JavaScript.

HostelPro provides a centralized web application for managing student records, hostel rooms, fee payments, dashboard summaries, and reports.

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Features](#2-features)
3. [Technology Stack](#3-technology-stack)
4. [Application Modules](#4-application-modules)
5. [Student Data Fields](#5-student-data-fields)
6. [Validation Rules](#6-validation-rules)
7. [REST API Documentation](#7-rest-api-documentation)
8. [Database Configuration](#8-database-configuration)
9. [Project Structure](#9-project-structure)
10. [Run the Project Locally](#10-run-the-project-locally)
11. [Docker](#11-docker)
12. [Deployment](#12-deployment)
13. [Example API Requests](#13-example-api-requests)
14. [Future Enhancements](#14-future-enhancements)
15. [Author](#15-author)

---

## 1. Project Overview

HostelPro helps simplify common hostel administration tasks through a browser-based application.

The system allows hostel administrators to:

- Register and manage students.
- Create and manage hostel rooms.
- Monitor room occupancy and available beds.
- Track hostel fee payments.
- Calculate pending fees.
- View dashboard statistics.
- Generate student reports.

The frontend communicates with a Spring Boot REST API. Student and hostel information is stored in a MySQL database using Spring Data JPA.

## 2. Features

### Dashboard
- Displays total student count.
- Displays total fees collected.
- Displays pending fees.
- Presents fee and revenue charts using Chart.js.
- Shows recent student admissions.
- Displays live date and time.

### Student Registration
- Register new students.
- Capture student name, room number, admission date, total fees, and fees paid.
- Validate input before submitting.
- Display success and error notifications.

### Student Management
- View student records in a table.
- Search and filter student records.
- Edit existing student details.
- Update student information.
- Delete individual student records.
- Select multiple records for bulk deletion.
- Export student data to CSV.

### Room Management
- Create and manage hostel rooms.
- Set room capacity.
- View occupied and available beds.
- Track room occupancy.
- Identify FULL and AVAILABLE rooms.
- Support automatic bed allocation where implemented.

### Fee Tracking
- Store total fees and fees paid.
- Calculate pending fees automatically.
- Display collected and pending fee summaries.
- Generate reports for students with pending fees above a specified amount.

### Reports
- Students with pending fees above a selected amount.
- Students assigned to a particular room number.
- Students admitted between selected dates.
- Display report results in the application.

## 3. Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | HTML5, CSS3, JavaScript |
| UI Framework | Bootstrap 5.3.3 |
| Icons | Bootstrap Icons |
| Charts | Chart.js |
| Backend | Java 17, Spring Boot |
| REST API | Spring Web MVC |
| Persistence | Spring Data JPA, Hibernate |
| Validation | Jakarta Bean Validation |
| Database | MySQL |
| Build Tool | Maven |
| Containerization | Docker |
| Deployment | Railway |

## 4. Application Modules

| Module | Main Responsibility |
|---|---|
| Dashboard (`index.html`) | Student statistics, fee summary, charts, recent admissions |
| Add Student (`add.html`) | Student registration and editing |
| Manage Students (`manage.html`) | Student table, search, edit, delete, CSV export |
| Room Management (`rooms.html`) | Room creation, capacity, occupancy, bed availability |
| Reports (`reports.html`) | Pending-fee, room-wise, and admission-date reports |

Shared frontend JavaScript:

`src/main/resources/static/js/app.js`

Student API base path:

```javascript
const API = '/api/v1/hostel-students';
```

## 5. Student Data Fields

| Field | Description |
|---|---|
| studentId | Automatically generated student ID |
| studentName | Student's name |
| roomNumber | Assigned room number |
| admissionDate | Date of admission |
| feesPaid | Amount already paid |
| totalFees | Total hostel fee |
| pendingFees | Remaining fee amount |

### Pending Fee Calculation

```text
Pending Fees = Total Fees - Fees Paid
```

The backend service calculates pending fees when student records are created or updated.

## 6. Validation Rules

The application applies validation in both the frontend and backend.

| Field | Validation |
|---|---|
| Student Name | Required; letters and spaces only |
| Room Number | Required; format must match A-101 |
| Admission Date | Required |
| Fees Paid | Required; cannot be negative |
| Total Fees | Required; cannot be negative |
| Fee Relationship | Fees paid cannot exceed total fees |

### Backend Validation Annotations

The `HostelStudentDTO` uses Jakarta Bean Validation annotations:

- `@NotBlank` – prevents blank student names and room numbers.
- `@Pattern` – validates room numbers.
- `@NotNull` – ensures required values are provided.
- `@DecimalMin("0.0")` – prevents negative fee amounts.

Example room number format:

```text
A-101
B-205
C-302
```

Room number validation pattern:

```regex
^[A-Z]-[0-9]{3}$
```

## 7. REST API Documentation

### Student API

Base URL:

```text
/api/v1/hostel-students
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/hostel-students` | Add a student |
| GET | `/api/v1/hostel-students?page=0&size=5` | Get paginated students |
| GET | `/api/v1/hostel-students/{id}` | Get one student |
| PUT | `/api/v1/hostel-students/{id}` | Update a student |
| DELETE | `/api/v1/hostel-students/{id}` | Delete a student |

The list endpoint uses pagination. Default values are `page=0` and `size=5`.

### Report Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/hostel-students/reports/pending-fees?amount=5000` | Students with pending fees above the supplied amount |
| GET | `/api/v1/hostel-students/reports/room?roomNo=A-101` | Students assigned to a room |
| GET | `/api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31` | Students admitted within a date range |

Admission dates use the `YYYY-MM-DD` format.

The API rejects a date range when the start date is after the end date.

### Room API

Room management uses the following base path:

```text
/api/v1/rooms
```

Refer to the room controller for the exact supported room endpoints.

## 8. Database Configuration

The project uses MySQL to store student and hostel information.

### Step 1: Create the database

```sql
CREATE DATABASE hostelmanagement;
```

### Step 2: Configure environment variables

```text
DB_HOST=localhost
DB_PORT=3306
DB_NAME=hostelmanagement
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

### Step 3: Application configuration

The `application.properties` file uses environment variables:

```properties
spring.datasource.url=jdbc:mysql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=${PORT:8080}
```

**Security:** Never place real database passwords or secret credentials in source code or commit them to GitHub. Configure secrets using environment variables.

## 9. Project Structure

```text
hostelmanagement/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hostelmanagement/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── exception/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── HostelmanagementApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   ├── images/
│   │       │   ├── index.html
│   │       │   ├── add.html
│   │       │   ├── manage.html
│   │       │   ├── rooms.html
│   │       │   └── reports.html
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── Dockerfile
└── README.md
```

This is a representative structure. Keep the actual package and file names from your source code.

## 10. Run the Project Locally

### Prerequisites

- Java Development Kit (JDK) 17
- MySQL Server
- Git
- IDE such as IntelliJ IDEA, Eclipse, or VS Code

Maven does not need to be installed separately because the project includes Maven Wrapper scripts.

### Step 1: Clone the repository

```bash
git clone https://github.com/Lavanya-lash/SpringBoot-Project.git
```

### Step 2: Open the project folder

```bash
cd SpringBoot-Project
```

### Step 3: Create the MySQL database

```sql
CREATE DATABASE hostelmanagement;
```

### Step 4: Configure environment variables

Set `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME`, and `DB_PASSWORD` before starting the application.

### Step 5: Start the application

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

### Step 6: Open the application

```text
http://localhost:8080/index.html
```

## 11. Docker

A Dockerfile is included in the project.

### Build the Docker image

```bash
docker build -t hostelpro .
```

### Run the Docker container

```bash
docker run -p 8080:8080 \
  -e DB_HOST=host.docker.internal \
  -e DB_PORT=3306 \
  -e DB_NAME=hostelmanagement \
  -e DB_USERNAME=your_mysql_username \
  -e DB_PASSWORD=your_mysql_password \
  hostelpro
```

Replace the database username and password with your own values.

The MySQL server must be reachable from the container.

## 12. Deployment

The application is designed to use the hosting platform's `PORT` environment variable.

The deployment process:

1. Push the project to GitHub.
2. Create a web service on Railway.
3. Connect the GitHub repository.
4. Configure the MySQL database.
5. Add the required database environment variables.
6. Deploy the application.
7. Open the generated application URL and test the modules.

Required environment variables:

- `DB_HOST`
- `DB_PORT`
- `DB_NAME`
- `DB_USERNAME`
- `DB_PASSWORD`

Never publish database credentials, access tokens, or other secrets in the repository.

## 13. Example API Requests

### Add a student

**Method:** POST

**Endpoint:**

```text
/api/v1/hostel-students
```

**Content-Type:** `application/json`

Request body:

```json
{
  "studentName": "Ananya Rao",
  "roomNumber": "A-101",
  "admissionDate": "2026-12-08",
  "feesPaid": 5000,
  "totalFees": 15000
}
```

### Get students

```http
GET /api/v1/hostel-students?page=0&size=5
```

### Get a student by ID

```http
GET /api/v1/hostel-students/1
```

### Update a student

```http
PUT /api/v1/hostel-students/1
```

Send the updated student fields as a JSON request body.

### Delete a student

```http
DELETE /api/v1/hostel-students/1
```

### Get students by room

```http
GET /api/v1/hostel-students/reports/room?roomNo=A-101
```

### Get pending-fee report

```http
GET /api/v1/hostel-students/reports/pending-fees?amount=5000
```

### Get admissions within a date range

```http
GET /api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31
```

## 14. Future Enhancements

Possible improvements for future versions:

- Online fee payment integration.
- Fee receipt generation and payment history.
- Student attendance management.
- Role-based login for administrators and wardens.
- Email and SMS notifications.
- Advanced analytics and reporting.

## 15. Author

**Lavanya**  
Computer Science and Engineering Student

GitHub: [Lavanya-lash](https://github.com/Lavanya-lash)

LinkedIn: [Lavanya](https://linkedin.com/in/Lavanya-lavanya/)

---

**HostelPro – Simplifying Hostel Administration.**


<img width="1365" height="687" alt="1a" src="https://github.com/user-attachments/assets/9cacf13f-99b6-4642-9446-dac030bb84e1" />

<img width="1362" height="679" alt="1b" src="https://github.com/user-attachments/assets/11838a4c-01dc-49fd-932e-4186a333a8fb" />

<img width="1360" height="677" alt="1c" src="https://github.com/user-attachments/assets/c65c9e5f-a7d7-4901-a36d-c98344e29dcb" />

<img width="1362" height="664" alt="1d" src="https://github.com/user-attachments/assets/191cd4c0-49ae-4085-a9f2-da530124cfba" />

<img width="1364" height="675" alt="1e" src="https://github.com/user-attachments/assets/2b693f82-276e-4477-a559-b996831c867d" />

<img width="1355" height="671" alt="1q" src="https://github.com/user-attachments/assets/aae5cb82-509c-4337-a3ac-5cff8c0a5bb7" />

<img width="1360" height="674" alt="1f" src="https://github.com/user-attachments/assets/24321b65-9b21-40f2-ad42-f61881458c71" />

<img width="1356" height="678" alt="1k" src="https://github.com/user-attachments/assets/242a2fd3-6045-44f3-a2ed-8b9b21667fda" />

<img width="1366" height="674" alt="1s" src="https://github.com/user-attachments/assets/43511e46-ea75-46b9-95ca-3b1f9154e523" />

<img width="1355" height="687" alt="1l" src="https://github.com/user-attachments/assets/a7ec150a-ee35-4368-86d4-9d73e5f63b68" />

<img width="1366" height="676" alt="1r" src="https://github.com/user-attachments/assets/1e24d106-7dca-4310-88ae-6596f9c391a5" />

<img width="1359" height="692" alt="1g" src="https://github.com/user-attachments/assets/a0696825-ef27-4ac8-b0d9-b5cd6d24ffa0" />

<img width="1361" height="680" alt="1m" src="https://github.com/user-attachments/assets/ec57275a-7483-4f13-885c-060ab4747bc1" />

<img width="1366" height="675" alt="1t" src="https://github.com/user-attachments/assets/61b26a1c-ab72-4b23-a9f6-ebdfbb556898" />

<img width="1333" height="672" alt="1n" src="https://github.com/user-attachments/assets/fa4d5fdf-5905-46e7-9fc3-58e66465391c" />

<img width="1360" height="677" alt="1p" src="https://github.com/user-attachments/assets/65ac0893-8776-4229-a613-61391e1396aa" />

<img width="1363" height="676" alt="1h" src="https://github.com/user-attachments/assets/6e33ee3a-1937-4829-8fad-29ce20f6187a" />

<img width="1357" height="685" alt="1j" src="https://github.com/user-attachments/assets/ba5cd7b8-da74-4dca-a9ce-162690b04b96" />



##DEPLOY LINK

https://hostel-management-production-9ef08076.up.railway.app/
