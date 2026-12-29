# Employee Management API

A RESTful backend API built with **Spring Boot**, **Spring Data JPA**, and **MySQL** for managing employee records with full CRUD operations.

## Tech Stack
- **Java** & **Spring Boot**
- **Spring Data JPA** (Hibernate)
- **MySQL**
- **Maven**
- **Postman** (API testing)

## Project Structure
```text
src/main/java/com/bhavya/employee_management/
├── controller/   # REST API endpoints (EmployeeController)
├── model/        # JPA Entity (Employee)
├── repository/   # Database access layer (EmployeeRepository)
├── service/      # Business logic (EmployeeService)
└── EmployeeManagementApplication.java
```

## Setup & Running Locally

1. **Clone the repository**
   ```bash
   git clone https://github.com/bhavyagargdev/employee-management-api.git
   cd employee-management-api
   ```

2. **Create the MySQL database**
   ```sql
   CREATE DATABASE employeedb;
   ```

3. **Set the database password environment variable**
   This project uses `${DB_PASSWORD}` in `application.properties` so credentials stay out of GitHub.
    - **In IntelliJ IDEA:** Go to **Run/Debug Configurations** → **Modify options** → **Environment variables**, then add:
      ```text
      DB_PASSWORD=your_mysql_password
      ```
    - **In PowerShell:**
      ```powershell
      $env:DB_PASSWORD="your_mysql_password"
      ```
    - **In Bash/Linux/macOS:**
      ```bash
      export DB_PASSWORD=your_mysql_password
      ```

4. **Run the application**
   Run `EmployeeManagementApplication` from IntelliJ, or use Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
   The server starts on `http://localhost:8080`.

## API Endpoints

*(Adjust the paths below if your `EmployeeController.java` uses different URLs.)*

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/employees` | Get all employees |
| `GET` | `/employees/{id}` | Get an employee by ID |
| `POST` | `/employees` | Add a new employee |
| `PUT` | `/employees/{id}` | Update an existing employee |
| `DELETE` | `/employees/{id}` | Delete an employee |

### Sample Request Body (`POST` / `PUT`)
```json
{
  "name": "Aarav Sharma",
  "salary": 75000,
  "email": "aarav@example.com"
}
```
