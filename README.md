# Student Record Management System - Spring Boot REST API

A secure REST API for managing student records with JWT authentication, comprehensive validation, and automatic calculation of percentage and division.

## 🚀 Technologies Used

- **Spring Boot**: 4.0.2
- **Java**: 17
- **JDK**: 25
- **Build Tool**: Maven
- **Database**: H2 (In-memory)
- **Security**: Spring Security + JWT
- **ORM**: Spring Data JPA
- **Validation**: Jakarta Bean Validation
- **Testing**: JUnit 5, Mockito

## 📋 Features

- ✅ JWT-based stateless authentication
- ✅ Complete CRUD operations for student records
- ✅ Automatic percentage and division calculation
- ✅ Comprehensive input validation
- ✅ Global exception handling
- ✅ Unit tests for service layer
- ✅ Docker support
- ✅ H2 in-memory database with console access

## 🛠️ Prerequisites

- JDK 25 (Java 17 compatible)
- Maven 3.8+
- IntelliJ IDEA (recommended) or any Java IDE
- Postman or cURL for API testing
- Docker (optional, for containerization)

## 📦 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/Rishav-Saw/StudentManagement.git
cd student-management
```

### 2. Build the Project
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start at: `http://localhost:8080`

### 4. Access H2 Console (Optional - for database inspection)

- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:studentdb`
- **Username**: `sa`
- **Password**: _(leave blank)_

## 🔐 Default Credentials

Two users are pre-configured:

| Username | Password | Role  |
|----------|----------|-------|
| admin    | password | ADMIN |
| user     | password | USER  |

## 📡 API Endpoints

### Authentication

#### 1. Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "password"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "admin",
  "role": "ADMIN"
}
```

---

### Student Management (Requires Authentication)

#### 2. Create Student
```http
POST /api/students
Authorization: Bearer {your-jwt-token}
Content-Type: application/json

{
  "name": "John Doe",
  "age": 20,
  "subject1": 85,
  "subject2": 78,
  "subject3": 92,
  "subject4": 88,
  "subject5": 75
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "name": "John Doe",
  "age": 20,
  "subject1": 85,
  "subject2": 78,
  "subject3": 92,
  "subject4": 88,
  "subject5": 75,
  "percentage": 83.6,
  "division": "First Division"
}
```

#### 3. Get All Students
```http
GET /api/students
Authorization: Bearer {your-jwt-token}
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "age": 20,
    "subject1": 85,
    "subject2": 78,
    "subject3": 92,
    "subject4": 88,
    "subject5": 75,
    "percentage": 83.6,
    "division": "First Division"
  }
]
```

#### 4. Get Student by ID
```http
GET /api/students/{id}
Authorization: Bearer {your-jwt-token}
```

#### 5. Update Student
```http
PUT /api/students/{id}
Authorization: Bearer {your-jwt-token}
Content-Type: application/json

{
  "name": "John Doe Updated",
  "age": 21,
  "subject1": 90,
  "subject2": 85,
  "subject3": 95,
  "subject4": 92,
  "subject5": 88
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Doe Updated",
  "age": 21,
  "subject1": 90,
  "subject2": 85,
  "subject3": 95,
  "subject4": 92,
  "subject5": 88,
  "percentage": 90.0,
  "division": "First Division"
}
```

#### 6. Delete Student
```http
DELETE /api/students/{id}
Authorization: Bearer {your-jwt-token}
```

**Response (204 No Content)**

---

## 🧪 cURL Examples

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "password"
  }'
```

### Create Student
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Smith",
    "age": 18,
    "subject1": 75,
    "subject2": 80,
    "subject3": 70,
    "subject4": 85,
    "subject5": 78
  }'
```

### Get All Students
```bash
curl -X GET http://localhost:8080/api/students \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Update Student
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Smith Updated",
    "age": 19,
    "subject1": 80,
    "subject2": 85,
    "subject3": 75,
    "subject4": 90,
    "subject5": 82
  }'
```

### Delete Student
```bash
curl -X DELETE http://localhost:8080/api/students/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

---

## 📊 Business Logic

### Division Calculation Rules

| Percentage Range | Division        |
|-----------------|-----------------|
| >= 60%          | First Division  |
| >= 50% and < 60% | Second Division |
| < 50%           | Fail           |

### Percentage Calculation
```
Percentage = (Subject1 + Subject2 + Subject3 + Subject4 + Subject5) / 5
```

---

## ✅ Validation Rules

| Field    | Validation Rules                        |
|----------|-----------------------------------------|
| Name     | Required, minimum 3 characters          |
| Age      | Required, between 5 and 25              |
| Subject1 | Required, between 0 and 100             |
| Subject2 | Required, between 0 and 100             |
| Subject3 | Required, between 0 and 100             |
| Subject4 | Required, between 0 and 100             |
| Subject5 | Required, between 0 and 100             |

---

## ⚠️ Error Responses

### Validation Error (400 Bad Request)
```json
{
  "timestamp": "2024-02-02T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "messages": [
    "Name must be at least 3 characters",
    "Age must be between 5 and 25"
  ],
  "path": "/api/students"
}
```

### Not Found Error (404 Not Found)
```json
{
  "timestamp": "2024-02-02T10:30:00",
  "status": 404,
  "error": "Not Found",
  "messages": [
    "Student not found with id: 999"
  ],
  "path": "/api/students/999"
}
```

### Authentication Error (401 Unauthorized)
```json
{
  "timestamp": "2024-02-02T10:30:00",
  "status": 401,
  "error": "Unauthorized",
  "messages": [
    "Invalid username or password"
  ],
  "path": "/api/auth/login"
}
```

---

## 🧪 Running Tests
```bash
mvn test
```

Test coverage includes:
- Service layer unit tests
- Repository tests
- Exception handling tests

---

## 🐳 Docker Support

### Build Docker Image
```bash
docker build -t student-management:latest .
```

### Run Docker Container
```bash
docker run -p 8080:8080 student-management:latest
```

### Using Docker Compose (Optional)
Create `docker-compose.yml`:
```yaml
version: '3.8'
services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      - SPRING_PROFILES_ACTIVE=prod
```

Run:
```bash
docker-compose up
```

---

## 📁 Project Structure
```
src/
├── main/
│   ├── java/com/example/studentmanagement/
│   │   ├── config/              # Security & JWT configuration
│   │   ├── controller/          # REST API controllers
│   │   ├── dto/                 # Request/Response DTOs
│   │   ├── entity/              # JPA entities
│   │   ├── exception/           # Custom exceptions & handlers
│   │   ├── repository/          # Data access layer
│   │   ├── security/            # JWT & authentication services
│   │   └── service/             # Business logic layer
│   └── resources/
│       ├── application.properties
│       └── data.sql             # Initial data
└── test/                        # Unit & integration tests
```

---

## 🎯 Design Choices

1. **JWT Authentication**: Chosen for stateless, scalable authentication
2. **Layered Architecture**: Clear separation of concerns (Controller → Service → Repository)
3. **DTOs**: Separate request/response objects from database entities
4. **Transient Fields**: Percentage and division calculated dynamically, not stored
5. **Global Exception Handling**: Centralized error handling with meaningful messages
6. **Bean Validation**: Declarative validation at DTO level
7. **H2 Database**: In-memory database for easy development and testing

---

## 🚀 Future Enhancements

- [ ] Add pagination and sorting for GET /api/students
- [ ] Implement role-based access control (RBAC)
- [ ] Add search and filter functionality
- [ ] Migrate to PostgreSQL/MySQL for production
- [ ] Add Swagger/OpenAPI documentation
- [ ] Implement Redis caching
- [ ] Add audit logging
- [ ] Implement refresh token mechanism

---

## 📝 License

MIT License

---

## 👨‍💻 Author

**Rishav Kumar Saw**
- GitHub: [Rishav-Saw](https://github.com/Rishav-Saw)
- Email: rishavsaw2002@gmail.com

---

## 🙏 Acknowledgments

- Spring Boot Documentation
- Baeldung Tutorials
- JWT.io

---

## 📞 Support

For issues and questions, please create an issue in the GitHub repository.