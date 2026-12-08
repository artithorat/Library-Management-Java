# Library Management System (Java Backend - Spring Boot MVC)

A full-stack Java Backend **Spring Boot MVC** Library Management System built with **Spring Web (MVC)**, **Spring Data JPA (Hibernate)**, **Thymeleaf**, **H2 / MySQL**, **Bean Validation**, **Swagger / OpenAPI**, and **JUnit 5**.

## Tech Stack
- **Language:** Java 11
- **Framework:** Spring Boot 2.7.18 (Spring Web MVC, Spring Data JPA, Spring Validation)
- **View Engine:** Thymeleaf + Bootstrap 5
- **Database:** H2 In-Memory (default, zero-config) + MySQL 8 Connector/J
- **API Docs:** Springdoc OpenAPI / Swagger UI (`/swagger-ui.html`)
- **Build & Testing:** Apache Maven, JUnit 5, MockMvc

## Run Locally
```powershell
$env:JAVA_HOME = "D:\BigData\Java"
"D:\Rutika library managementjava\.tools\apache-maven-3.9.9\bin\mvn.cmd" spring-boot:run
```
- **Web Dashboard:** http://localhost:8080
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **H2 Console:** http://localhost:8080/h2-console
