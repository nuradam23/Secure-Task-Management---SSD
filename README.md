# Secure-Task-Management---SSD

## Project Description
SecureTask is a secure web-based Task Management System developed using Spring Boot 3.2 and Spring Security. The project was created as part of the Secure Software Development course to demonstrate the practical implementation of modern application security principles based on industry-recognized standards including the OWASP Top 10, OWASP Application Security Verification Standard (ASVS), Secure Software Development Framework (SSDF), and secure coding best practices.

The application enables users to securely manage their personal tasks through features such as task creation, viewing, editing, deletion, file attachments, and profile management. Administrative users are provided with additional capabilities including system-wide task oversight and access to comprehensive audit logs for security monitoring and accountability.

## Installation Steps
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

## Security Features Summary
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


## How to Run the Application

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

## Dependencies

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



