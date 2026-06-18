# Secure-Task-Management---SSD

## 1. Project Description
SecureTask is a secure web-based Task Management System developed using Spring Boot 3.2 and Spring Security. The project was created as part of the Secure Software Development course to demonstrate the practical implementation of modern application security principles based on industry-recognized standards including the OWASP Top 10, OWASP Application Security Verification Standard (ASVS), Secure Software Development Framework (SSDF), and secure coding best practices.

The application enables users to securely manage their personal tasks through features such as task creation, viewing, editing, deletion, file attachments, and profile management. Administrative users are provided with additional capabilities including system-wide task oversight and access to comprehensive audit logs for security monitoring and accountability.

## 2. Installation Steps
### Prerequisites
Before running SecureTask, ensure the following software is installed:

* Java JDK 17 or later
* Apache Maven 3.8+
* Git
* Web Browser (Chrome, Firefox, Edge)

### Clone the Repository
git clone https://github.com/yourusername/securetask.git
cd securetask

### Configure Environment Variables
Create or update `application.properties` with your local configuration:

spring.datasource.url=jdbc:h2:file:./data/securetask
spring.datasource.username=sa
spring.datasource.password=yourpassword

### Build the Project
mvn clean install

### Run Database Migration
The application automatically creates the required database tables when started.

## 3. Security Features Summary
SecureTask implements security controls based on OWASP Top 10 and OWASP ASVS standards:

| Security Control         | Implementation                                         |
| ------------------------ | ------------------------------------------------------ |
| Authentication           | Spring Security with custom UserDetailsService         |
| Password Security        | BCrypt hashing (strength factor 12)                    |
| Authorization            | Role-Based Access Control (RBAC)                       |
| Session Security         | 15-minute session timeout                              |
| CSRF Protection          | Enabled by default in Spring Security                  |
| Input Validation         | Bean Validation and DTO validation                     |
| SQL Injection Prevention | Spring Data JPA and parameterized queries              |
| XSS Prevention           | Thymeleaf automatic HTML escaping                      |
| IDOR Prevention          | Resource ownership verification                        |
| File Upload Security     | MIME validation, UUID renaming, file size restrictions |
| Audit Logging            | Structured security event logging                      |
| Secret Management        | Externalized configuration and environment variables   |
| Security Headers         | CSP, HSTS, X-Frame-Options, X-Content-Type-Options     |


## 4. How to Run the Application

### Run Using Maven
mvn spring-boot:run

### Run Generated JAR File
Build the application:
mvn clean package

Run the generated JAR:
java -jar target/securetask-0.0.1-SNAPSHOT.jar

### Access the Application
Open your browser and navigate to:
http://localhost:8080

### Default Accounts (Optional)
Admin Account
Username: admin
Password: Admin@123

User Account
Username: user
Password: User@123

> Change default credentials immediately in production environments.

## 5. Dependencies

### Core Framework
* Spring Boot 3.2
* Spring Security
* Spring Data JPA
* Spring Validation
* Thymeleaf

### Database
* H2 Database (Development)
* MySQL/PostgreSQL (Production Ready)

### Security Libraries
* BCrypt Password Encoder
* Apache Tika (File Type Validation)
* OWASP Dependency Check

### Build Tools
* Maven

### Testing & Analysis Tools
* SonarLint
* OWASP ZAP
* OWASP Dependency Check
* Snyk CLI

### Main Maven Dependencies
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>

<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
</dependency>

## 6. Screenshot of Working Application
### Registration
<img width="609" height="311" alt="register" src="https://github.com/user-attachments/assets/545fbdd2-d57c-4393-88f5-25eaec52609e" />

### Login
<img width="609" height="300" alt="login" src="https://github.com/user-attachments/assets/898bc127-25a7-459d-89ea-525f5efa1ba1" />

### Succesful Login
<img width="609" height="312" alt="successful login" src="https://github.com/user-attachments/assets/cbe4a383-3e26-4764-955d-6d30863fa6f0" />

### Task List Page
<img width="609" height="316" alt="task list" src="https://github.com/user-attachments/assets/2e597cb5-5840-49da-8ecd-81616cd7bb50" />

### Create Task Form
<img width="609" height="314" alt="create new task" src="https://github.com/user-attachments/assets/74e6a9ec-351f-4d25-a9b9-9152a8dc90a4" />

### Edit Task Form
<img width="609" height="311" alt="edit task" src="https://github.com/user-attachments/assets/a83bce56-d1d8-419f-a397-32bfcdb15bd1" />

### Delete Task
<img width="609" height="237" alt="delete task" src="https://github.com/user-attachments/assets/10354ecb-49bb-4d70-ba4d-949a4810e40a" />

### Create Task with valid PDF or image attachment
<img width="609" height="165" alt="create task with pdf" src="https://github.com/user-attachments/assets/c4f54f10-3452-4057-b5b1-6c49fbc41ac5" />

### User Profile Page
<img width="609" height="316" alt="user profile" src="https://github.com/user-attachments/assets/32531e29-7a0a-458c-aba6-53db8440216e" />

### Admin Dashboard
<img width="609" height="314" alt="admin page" src="https://github.com/user-attachments/assets/9015729c-5940-4686-9fdd-48336e149912" />

### Admin view all tasks across all users
<img width="609" height="408" alt="admin view all task" src="https://github.com/user-attachments/assets/5ba62981-e026-4fc2-9c4a-5a7c8f7eb185" />

### Audit Log
<img width="609" height="310" alt="audit log" src="https://github.com/user-attachments/assets/9e125356-fb56-443f-bc37-ecd094b26658" />





