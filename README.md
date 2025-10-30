# Online Student Management System (Mini Project)

This is a simple Spring Boot + Hibernate (JPA) based mini project demonstrating:
- Dependency Injection using Spring
- CRUD operations using Spring Data JPA / Hibernate
- Transaction management for fee payments and refunds
- RESTful controllers for Students and Fee operations

## Setup
1. Install MySQL and create database `ssms_db`:
```sql
CREATE DATABASE ssms_db;
```

2. Update `src/main/resources/application.properties` with your MySQL username/password.

3. Build and run:
```bash
mvn clean package
mvn spring-boot:run
```

## Endpoints (examples)
- `POST /api/students` - create student (JSON body)
- `GET /api/students` - list students
- `POST /api/fees/pay` - make payment `{ "studentId": 1, "amount": 1000 }`
- `POST /api/fees/refund` - make refund `{ "studentId": 1, "amount": 200 }`

