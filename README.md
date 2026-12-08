HostelPro – Hostel Management System
A full-stack Hostel Management System built with Java, Spring Boot, MySQL, HTML, CSS, Bootstrap, and JavaScript. The application provides a web interface for managing student records, tracking hostel fee payments, viewing dashboard summaries, and generating student reports.
Project documentation note: This README is based on the source code in the uploaded hostelmanagement.zip archive (dated December 4, 2026). That archive contains the student-management, dashboard, and reports modules. It does not contain the later separate room-management module discussed during development. Update this README if you publish a newer source version with additional modules.

Table of Contents
- Project Overview
- Features
- Technology Stack
- Application Modules
- Student Data Fields
- Validation Rules
- REST API Documentation
- Database Configuration
- Project Structure
- Run the Project Locally
- Docker
- Deployment
- Example API Requests
- Future Enhancements
- Author
Project Overview
HostelPro helps simplify common hostel administration tasks through a browser-based application. Staff can maintain student information, update records, remove records, monitor fee collection, and generate reports.

The frontend communicates with a Spring Boot REST API. Student information is stored in a MySQL database using Spring Data JPA.
Features
1. Dashboard
- Displays the total number of students.
- Displays total fees collected.
- Displays pending fees.
- Presents a fee/revenue chart using Chart.js.
- Shows recent student admissions.
- Displays a live clock and date.
2. Student Registration
- Add a new student.
- Capture student name, room number, admission date, total fees, and fees paid.
- Validate user input before sending it to the backend.
- Display success and error notifications.
3. Student Management
- View student records in a table.
- Search/filter student records.
- Open an existing student record for editing.
- Update student information.
- Delete an individual student after confirmation.
- Select multiple records for bulk deletion.
- Export student data to CSV.
4. Fee Tracking
- Store total fees and fees paid.
- Calculate pending fees.
- Display collected and pending fee summaries.
- Generate a report for students whose pending fees exceed a specified amount.
5. Reports
The reports module supports:
- Students with pending fees above a selected amount.
- Students assigned to a particular room number.
- Students admitted between two dates.
- Displaying report results in the application.
Technology Stack
Layer	Technologies
Frontend	HTML5, CSS3, JavaScript
UI framework	Bootstrap 5.3.3
Icons	Bootstrap Icons 1.11.1
Charts	Chart.js
Backend	Java 17, Spring Boot 4.2.0
REST API	Spring Web MVC
Persistence	Spring Data JPA, Hibernate
Validation	Jakarta Bean Validation
Database	MySQL
Build tool	Maven
Containerization	Docker


Application Modules
Module	Main responsibility
Dashboard (index.html)	Student count, fee summary, chart, recent admissions, date and clock
Add Student (add.html)	Student registration and editing form
Manage Students (manage.html)	Student table, search, edit, delete, bulk selection, CSV export
Reports (reports.html)	Pending-fee, room-wise, and admission-date reports


The shared frontend JavaScript is located at:
src/main/resources/static/js/app.js
The frontend uses the REST API base path:
const API = '/api/v1/hostel-students';
Student Data Fields
Field	Description
studentId	Student's generated ID
studentName	Student's name
roomNumber	Assigned room number
admissionDate	Date of admission
feesPaid	Amount already paid
totalFees	Total hostel fee
pendingFees	Remaining fee amount


Pending Fee Calculation
Pending Fees = Total Fees - Fees Paid
The backend service calculates the pending fee amount when student records are created or updated.
Validation Rules
The application applies validation in the frontend and backend.
Field	Validation
Student name	Required; letters and spaces only in the frontend
Room number	Required; format must match A-101
Admission date	Required
Fees paid	Required; cannot be negative
Total fees	Required; cannot be negative
Fee relationship	Fees paid cannot be greater than total fees


Backend Validation Annotations
The HostelStudentDTO uses Jakarta Bean Validation annotations:
- @NotBlank – student name and room number cannot be blank.
- @Pattern – room number must match ^[A-Z]-[0-9]{3}$.
- @NotNull – admission date and fee values are required.
- DecimalMin("0.0") – fee amounts cannot be negative.
Example room number format:
A-101
B-205
C-302
REST API Documentation
Base URL
/api/v1/hostel-students
Student CRUD Endpoints
HTTP Method	Endpoint	Description
POST	/api/v1/hostel-students	Add a student
GET	/api/v1/hostel-students?page=0&size=5	Get a page of students
GET	/api/v1/hostel-students/{id}	Get one student by ID
PUT	/api/v1/hostel-students/{id}	Update a student
DELETE	/api/v1/hostel-students/{id}	Delete a student


The list endpoint uses pagination. Its default values are page=0 and size=5.
Report Endpoints
HTTP Method	Endpoint	Query parameters	Description
GET	/api/v1/hostel-students/reports/pending-fees	amount	Students whose pending fees are above the supplied amount
GET	/api/v1/hostel-students/reports/room	roomNo	Students in the specified room
GET	/api/v1/hostel-students/reports/admissions	start, end	Students admitted within a date range


Admission dates use the YYYY-MM-DD format. The API rejects a date range when the start date is after the end date.
Database Configuration
The project uses MySQL. Database connection values are read from environment variables.
1. Create the database
CREATE DATABASE hostelmanagement;
2. Configure environment variables
Set the following values in your local environment or deployment platform:
DB_HOST=localhost
DB_PORT=3306
DB_NAME=hostelmanagement
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
3. Application configuration
The project's application.properties uses the environment variables:
spring.datasource.url=jdbc:mysql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=${PORT:8080}
Security: Do not place real database passwords in source code or commit them to GitHub. Configure secrets as environment variables.
Project Structure
hostelmanagement/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hostelmanagement/
│   │   │       ├── controller/
│   │   │       │   └── HostelStudentController.java
│   │   │       ├── dto/
│   │   │       │   └── HostelStudentDTO.java
│   │   │       ├── exception/
│   │   │       │   ├── BusinessException.java
│   │   │       │   ├── GlobalExceptionHandler.java
│   │   │       │   └── NotFoundException.java
│   │   │       ├── model/
│   │   │       │   └── HostelStudent.java
│   │   │       ├── repository/
│   │   │       │   └── HostelRepository.java
│   │   │       ├── service/
│   │   │       │   ├── HostelService.java
│   │   │       │   └── HostelServiceImpl.java
│   │   │       └── HostelmanagementApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │       ├── js/
│   │       │       │   └── app.js
│   │       │       ├── index.html
│   │       │       ├── add.html
│   │       │       ├── manage.html
│   │       │       └── reports.html
│   │       └── application.properties
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── Dockerfile
Run the Project Locally
Prerequisites
Install:
- Java Development Kit (JDK) 17
- MySQL Server
- Git
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code
Maven does not need to be installed separately because the project includes Maven Wrapper scripts.
Step 1: Clone the repository
git clone https://github.com/Lavanya-lash/SpringBoot-Project.git
Step 2: Open the project folder
cd SpringBoot-Project
Step 3: Create the MySQL database
CREATE DATABASE hostelmanagement;
Step 4: Configure database environment variables
Set DB_HOST, DB_PORT, DB_NAME, DB_USERNAME, and DB_PASSWORD before starting the application.
Step 5: Start the application
Windows PowerShell:
.\mvnw.cmd spring-boot:run
Linux / macOS:
./mvnw spring-boot:run
Step 6: Open the application
http://localhost:8080/index.html
Docker
A Dockerfile is included in the project.
Build the image
Run this command from the project root:
docker build -t hostelpro .
Run the container
docker run -p 8080:8080 \
  -e DB_HOST=host.docker.internal \
  -e DB_PORT=3306 \
  -e DB_NAME=hostelmanagement \
  -e DB_USERNAME=your_mysql_username \
  -e DB_PASSWORD=your_mysql_password \
  hostelpro
Replace the database username and password with your own values. The MySQL server must be reachable from the container.
Deployment
The application is designed to use the hosting platform's PORT environment variable.

For deployment:
1. Push the project to GitHub.
2. Create a web service in your hosting platform and connect the repository.
3. Configure the MySQL database.
4. Add the database environment variables:
   - DB_HOST
   - DB_PORT
   - DB_NAME
   - DB_USERNAME
   - DB_PASSWORD
5. Deploy the application.
6. Open the generated application URL and test the dashboard, student operations, and reports.
Never publish database credentials, access tokens, or other secrets in the repository.
Example API Requests
Add a student
Request
POST /api/v1/hostel-students
Content-Type: application/json
JSON body
{
  "studentName": "Ananya Rao",
  "roomNumber": "A-101",
  "admissionDate": "2026-12-08",
  "feesPaid": 5000,
  "totalFees": 15000
}
Get students
GET /api/v1/hostel-students?page=0&size=5
Get a student by ID
GET /api/v1/hostel-students/1
Update a student
PUT /api/v1/hostel-students/1
Content-Type: application/json
Send the updated student fields as a JSON request body.
Delete a student
DELETE /api/v1/hostel-students/1
Get students by room
GET /api/v1/hostel-students/reports/room?roomNo=A-101
Get pending-fee report
GET /api/v1/hostel-students/reports/pending-fees?amount=5000
Get admissions within a date range
GET /api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31
Future Enhancements
Possible improvements for future versions include:
- Separate boys' and girls' hostel administration.
- Dedicated room creation and room-occupancy management.
- Automatic bed allocation and room availability tracking.
- Fee receipt generation and payment history.
- Student attendance management.
- Role-based login for administrators and wardens.
- PDF report downloads.


<img width="1365" height="687" alt="1a" src="https://github.com/user-attachments/assets/9cacf13f-99b6-4642-9446-dac030bb84e1" />

<img width="1362" height="679" alt="1b" src="https://github.com/user-attachments/assets/11838a4c-01dc-49fd-932e-4186a333a8fb" />

<img width="1360" height="677" alt="1c" src="https://github.com/user-attachments/assets/c65c9e5f-a7d7-4901-a36d-c98344e29dcb" />

<img width="1362" height="664" alt="1d" src="https://github.com/user-attachments/assets/191cd4c0-49ae-4085-a9f2-da530124cfba" />

<img width="1364" height="675" alt="1e" src="https://github.com/user-attachments/assets/2b693f82-276e-4477-a559-b996831c867d" />

<img width="1360" height="674" alt="1f" src="https://github.com/user-attachments/assets/24321b65-9b21-40f2-ad42-f61881458c71" />

<img width="1359" height="692" alt="1g" src="https://github.com/user-attachments/assets/a0696825-ef27-4ac8-b0d9-b5cd6d24ffa0" />

<img width="1363" height="676" alt="1h" src="https://github.com/user-attachments/assets/6e33ee3a-1937-4829-8fad-29ce20f6187a" />

<img width="1357" height="685" alt="1j" src="https://github.com/user-attachments/assets/ba5cd7b8-da74-4dca-a9ce-162690b04b96" />




##DEPLOY LINK

https://hostel-management-production-9ef08076.up.railway.app/
