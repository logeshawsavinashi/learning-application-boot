# Quick Start Guide - API Examples

## Prerequisites
All services must be running on their respective ports.

## Base URLs
- User Service: `http://localhost:8081`
- Payment Service: `http://localhost:8082`
- Content Service: `http://localhost:8083`
- Course Access Service: `http://localhost:8084`
- Reporting Service: `http://localhost:8085`

---

## Scenario 1: Content Creator Journey

### Step 1: Register as Content Creator
```bash
POST http://localhost:8081/api/auth/register
Content-Type: application/json

{
  "username": "john_creator",
  "email": "john@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe",
  "roles": ["ROLE_CONTENT_CREATOR"]
}
```

**Response:**
```json
{
  "id": 1,
  "username": "john_creator",
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "roles": ["ROLE_CONTENT_CREATOR"],
  "active": true,
  "blocked": false
}
```

### Step 2: Login
```bash
POST http://localhost:8081/api/auth/login
Content-Type: application/json

{
  "username": "john_creator",
  "password": "password123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "john_creator",
  "email": "john@example.com",
  "roles": ["ROLE_CONTENT_CREATOR"]
}
```

**Save the token for subsequent requests!**

### Step 3: Create a Course
```bash
POST http://localhost:8083/api/courses
Content-Type: application/json
Authorization: Bearer {token}

{
  "title": "Introduction to Microservices",
  "description": "Learn microservices architecture from scratch",
  "creatorId": 1,
  "creatorName": "John Doe",
  "level": "BEGINNER",
  "category": "Software Development",
  "price": 49.99
}
```

**Response:**
```json
{
  "id": 1,
  "title": "Introduction to Microservices",
  "description": "Learn microservices architecture from scratch",
  "creatorId": 1,
  "creatorName": "John Doe",
  "level": "BEGINNER",
  "category": "Software Development",
  "price": 49.99,
  "isPublished": false
}
```

### Step 4: Add Module to Course
```bash
POST http://localhost:8083/api/courses/modules
Content-Type: application/json
Authorization: Bearer {token}

{
  "title": "Getting Started",
  "description": "Introduction to microservices concepts",
  "courseId": 1,
  "orderIndex": 1
}
```

### Step 5: Add Lesson to Module
```bash
POST http://localhost:8083/api/courses/lessons
Content-Type: application/json
Authorization: Bearer {token}

{
  "title": "What are Microservices?",
  "content": "Microservices are...",
  "moduleId": 1,
  "contentType": "VIDEO",
  "videoUrl": "https://example.com/video1.mp4",
  "durationMinutes": 15,
  "orderIndex": 1
}
```

### Step 6: Publish Course
```bash
POST http://localhost:8083/api/courses/1/publish
Authorization: Bearer {token}
```

---

## Scenario 2: User Purchase Journey

### Step 1: Browse Published Courses (No Authentication Required)
```bash
GET http://localhost:8083/api/courses
```

### Step 2: Register as User
```bash
POST http://localhost:8081/api/auth/register
Content-Type: application/json

{
  "username": "jane_student",
  "email": "jane@example.com",
  "password": "password123",
  "firstName": "Jane",
  "lastName": "Smith"
}
```

**Note:** By default, users get ROLE_USER

### Step 3: Login
```bash
POST http://localhost:8081/api/auth/login
Content-Type: application/json

{
  "username": "jane_student",
  "password": "password123"
}
```

### Step 4: Initiate Payment
```bash
POST http://localhost:8082/api/payments/initiate
Content-Type: application/json
Authorization: Bearer {token}

{
  "userId": 2,
  "courseId": 1,
  "amount": 49.99,
  "discountCode": "WELCOME10",
  "paymentMethod": "CREDIT_CARD"
}
```

**Response:**
```json
{
  "id": 1,
  "orderId": "ORD-1234567890-abcd1234",
  "userId": 2,
  "courseId": 1,
  "amount": 49.99,
  "discountAmount": 4.99,
  "finalAmount": 44.99,
  "status": "INITIATED",
  "paymentMethod": "CREDIT_CARD"
}
```

### Step 5: Process Payment
```bash
POST http://localhost:8082/api/payments/process/ORD-1234567890-abcd1234?transactionId=TXN123456
Authorization: Bearer {token}
```

**Response:**
```json
{
  "id": 1,
  "orderId": "ORD-1234567890-abcd1234",
  "userId": 2,
  "courseId": 1,
  "status": "COMPLETED",
  "transactionId": "TXN123456",
  "finalAmount": 44.99,
  "completedAt": "2026-01-27T10:30:00"
}
```

**Note:** User is automatically promoted to ROLE_LEARNER

### Step 6: Enroll in Course
```bash
POST http://localhost:8084/api/access/enroll
Content-Type: application/json
Authorization: Bearer {token}

{
  "userId": 2,
  "courseId": 1
}
```

### Step 7: Check Access
```bash
GET http://localhost:8084/api/access/check/2/1
Authorization: Bearer {token}
```

**Response:**
```json
{
  "hasAccess": true
}
```

### Step 8: Update Lesson Progress
```bash
POST http://localhost:8084/api/access/progress
Content-Type: application/json
Authorization: Bearer {token}

{
  "userId": 2,
  "courseId": 1,
  "lessonId": 1,
  "videoProgressSeconds": 450,
  "completed": false
}
```

### Step 9: Mark Lesson as Completed
```bash
POST http://localhost:8084/api/access/progress
Content-Type: application/json
Authorization: Bearer {token}

{
  "userId": 2,
  "courseId": 1,
  "lessonId": 1,
  "completed": true
}
```

### Step 10: View Course Progress
```bash
GET http://localhost:8084/api/access/progress/2/1
Authorization: Bearer {token}
```

---

## Scenario 3: Admin Journey

### Step 1: Register as Admin
```bash
POST http://localhost:8081/api/auth/register
Content-Type: application/json

{
  "username": "admin",
  "email": "admin@example.com",
  "password": "admin123",
  "firstName": "System",
  "lastName": "Admin",
  "roles": ["ROLE_ADMIN"]
}
```

### Step 2: Login as Admin
```bash
POST http://localhost:8081/api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

### Step 3: View All Users
```bash
GET http://localhost:8081/api/admin/users
Authorization: Bearer {admin_token}
```

### Step 4: Block a User
```bash
POST http://localhost:8081/api/admin/users/2/block
Authorization: Bearer {admin_token}
```

### Step 5: Unblock a User
```bash
POST http://localhost:8081/api/admin/users/2/unblock
Authorization: Bearer {admin_token}
```

### Step 6: Create a Package
```bash
POST http://localhost:8083/api/packages
Content-Type: application/json
Authorization: Bearer {admin_token}

{
  "name": "Complete Developer Bundle",
  "description": "All development courses in one package",
  "courseIds": [1, 2, 3],
  "price": 149.99,
  "discountPercentage": 20,
  "createdBy": 3
}
```

### Step 7: Update Package Price
```bash
PUT http://localhost:8083/api/packages/1/price?price=129.99
Authorization: Bearer {admin_token}
```

### Step 8: Apply Package Discount
```bash
PUT http://localhost:8083/api/packages/1/discount?discountPercentage=30
Authorization: Bearer {admin_token}
```

### Step 9: View Admin Dashboard
```bash
GET http://localhost:8085/api/reports/admin/dashboard
Authorization: Bearer {admin_token}
```

### Step 10: View Revenue Statistics
```bash
GET http://localhost:8085/api/reports/revenue
Authorization: Bearer {admin_token}
```

---

## Scenario 4: Reporting

### Content Creator Report
```bash
GET http://localhost:8085/api/reports/content-creator/1
Authorization: Bearer {token}
```

### Learner Report
```bash
GET http://localhost:8085/api/reports/learner/2
Authorization: Bearer {token}
```

### User Statistics
```bash
GET http://localhost:8085/api/reports/users
Authorization: Bearer {admin_token}
```

### Course Statistics
```bash
GET http://localhost:8085/api/reports/courses
Authorization: Bearer {admin_token}
```

---

## Testing with cURL

### Register User
```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com","password":"password123","firstName":"Test","lastName":"User"}'
```

### Login
```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123"}'
```

### Create Course (with JWT)
```bash
curl -X POST http://localhost:8083/api/courses \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{"title":"Test Course","description":"Test Description","creatorId":1,"creatorName":"Test User","price":29.99}'
```

---

## Testing with PowerShell

### Register User
```powershell
$body = @{
    username = "testuser"
    email = "test@example.com"
    password = "password123"
    firstName = "Test"
    lastName = "User"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8081/api/auth/register" `
  -Method POST `
  -ContentType "application/json" `
  -Body $body
```

### Login
```powershell
$loginBody = @{
    username = "testuser"
    password = "password123"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8081/api/auth/login" `
  -Method POST `
  -ContentType "application/json" `
  -Body $loginBody

$token = $response.token
```

### Create Course
```powershell
$courseBody = @{
    title = "Test Course"
    description = "Test Description"
    creatorId = 1
    creatorName = "Test User"
    price = 29.99
} | ConvertTo-Json

$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}

Invoke-RestMethod -Uri "http://localhost:8083/api/courses" `
  -Method POST `
  -Headers $headers `
  -Body $courseBody
```

---

## Health Checks

Check if all services are running:

```bash
# User Service
curl http://localhost:8081/actuator/health

# Payment Service
curl http://localhost:8082/api/payments/health

# Content Service
curl http://localhost:8083/actuator/health

# Course Access Service
curl http://localhost:8084/actuator/health

# Reporting Service
curl http://localhost:8085/actuator/health
```

---

## Common Issues

### 401 Unauthorized
- Ensure you're including the JWT token in the Authorization header
- Format: `Authorization: Bearer {token}`
- Token expires after 24 hours

### 403 Forbidden
- Check if the user has the required role
- Admin endpoints require ROLE_ADMIN
- Content creation requires ROLE_CONTENT_CREATOR

### Service Not Found
- Ensure all services are running
- Check the port numbers
- Verify application.properties configuration

---

## Next Steps

1. Test all scenarios with Postman or cURL
2. Import the API collection into Postman
3. Set up environment variables for base URLs and tokens
4. Explore additional endpoints in each service
5. Monitor logs for debugging

For complete API documentation, refer to the README.md file.
