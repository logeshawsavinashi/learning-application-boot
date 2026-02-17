# Learning Management System - Microservices Architecture

## Overview
A comprehensive Learning Management System built with microservices architecture to handle different user types and functionalities efficiently.

## User Types

### 1. Content Creators/Authors (ROLE_CONTENT_CREATOR)
- Sign up and create content
- Create complete courses with modules, lessons, videos, blogs, articles
- Create short learning nuggets
- Publish and manage their courses

### 2. Users (ROLE_USER)
- Anonymous users who browse courses and packages
- Can view course details and pricing
- Must sign up to make purchases
- Can sign up without immediate purchase

### 3. Learners (ROLE_LEARNER)
- Users who have purchased at least one course/package
- Access purchased courses
- Track progress through courses
- Watch videos and complete lessons
- View learning history and statistics

### 4. Site Admin (ROLE_ADMIN)
- User analytics and management
- Create and manage packages
- Set prices and apply discounts
- Block/unblock users
- View comprehensive reports

**Note:** Users can have multiple roles (e.g., a Content Creator can also be a Learner)

## Microservices Architecture

### Port Allocation
- **User Service**: 8081
- **Payment Service**: 8082 (Critical Service)
- **Content Service**: 8083
- **Course Access Service**: 8084
- **Reporting Service**: 8085

### 1. User Service (Port 8081)
**Responsibility:** User registration, authentication, and management

**Key Features:**
- User registration with multiple roles
- JWT-based authentication
- Role management (Content Creator, User, Learner, Admin)
- User profile management
- Block/unblock users (Admin)
- Promote user to learner on first purchase

**Technologies:**
- Spring Boot
- Spring Security with JWT
- Spring Data JPA
- H2/MySQL Database

**Key Endpoints:**
```
POST   /api/auth/register          - Register new user
POST   /api/auth/login             - User login (returns JWT)
GET    /api/auth/user/{id}         - Get user details
POST   /api/users/{id}/promote-to-learner - Promote to learner
GET    /api/admin/users            - Get all users (Admin)
POST   /api/admin/users/{id}/block - Block user (Admin)
POST   /api/admin/users/{id}/unblock - Unblock user (Admin)
```

### 2. Payment Service (Port 8082) ⚠️ CRITICAL SERVICE
**Responsibility:** Handle all payment transactions

**Why Standalone & Critical:**
- Cannot afford downtime - direct business loss
- Isolated to ensure reliability
- Implements circuit breaker pattern (Resilience4j)
- Retry mechanism for failed transactions
- Fallback mechanisms

**Key Features:**
- Initiate payments for courses/packages
- Process payment through payment gateway
- Apply discount codes
- Track payment status
- Payment history per user
- Notify user service on successful purchase

**Technologies:**
- Spring Boot
- Spring Data JPA
- Resilience4j (Circuit Breaker & Retry)
- H2/MySQL Database

**Key Endpoints:**
```
POST   /api/payments/initiate      - Initiate payment
POST   /api/payments/process/{orderId} - Process payment
GET    /api/payments/order/{orderId} - Get payment status
GET    /api/payments/user/{userId} - Get user payment history
GET    /api/payments/health        - Health check
```

### 3. Content Service (Port 8083)
**Responsibility:** Course and content management

**Key Features:**
- Create and manage courses
- Add modules to courses
- Add lessons (videos, articles, blogs, nuggets) to modules
- Publish courses
- Create and manage packages
- Set prices and discounts on packages
- Browse published courses

**Technologies:**
- Spring Boot
- Spring Data JPA
- H2/MySQL Database

**Key Endpoints:**
```
POST   /api/courses                - Create course
PUT    /api/courses/{id}           - Update course
POST   /api/courses/{id}/publish   - Publish course
GET    /api/courses                - Get all published courses
GET    /api/courses/creator/{id}   - Get creator's courses
POST   /api/courses/modules        - Add module to course
POST   /api/courses/lessons        - Add lesson to module
POST   /api/packages               - Create package
PUT    /api/packages/{id}/price    - Update package price
PUT    /api/packages/{id}/discount - Apply discount to package
GET    /api/packages               - Get all packages
```

### 4. Course Access Service (Port 8084)
**Responsibility:** Course enrollment and video streaming

**Why Standalone:**
- Video streaming consumes high bandwidth
- Resource-intensive operations
- Can be scaled independently
- Handles large concurrent video views

**Key Features:**
- Enroll users in courses (after purchase)
- Check user access to courses
- Track lesson progress
- Track video watching progress
- Calculate course completion percentage
- Manage enrollment expiry

**Technologies:**
- Spring Boot
- Spring Data JPA
- H2/MySQL Database
- CDN integration (for production video delivery)

**Key Endpoints:**
```
POST   /api/access/enroll          - Enroll user in course
GET    /api/access/check/{userId}/{courseId} - Check access
GET    /api/access/enrollments/{userId} - Get user enrollments
POST   /api/access/progress        - Update lesson progress
GET    /api/access/progress/{userId}/{courseId} - Get course progress
```

### 5. Reporting Service (Port 8085)
**Responsibility:** Analytics and reporting for all roles

**Key Features:**
- Admin dashboard with comprehensive statistics
- User statistics (total, active, blocked, by role)
- Revenue statistics and analytics
- Course statistics and popularity
- Content creator performance reports
- Learner progress reports

**Technologies:**
- Spring Boot
- RestTemplate (to fetch data from other services)
- Aggregates data from all services

**Key Endpoints:**
```
GET    /api/reports/admin/dashboard - Admin dashboard
GET    /api/reports/users          - User statistics
GET    /api/reports/revenue        - Revenue statistics
GET    /api/reports/courses        - Course statistics
GET    /api/reports/content-creator/{id} - Creator report
GET    /api/reports/learner/{id}   - Learner report
```

## Database Design

Each microservice has its own database (Database per Service pattern):
- **userdb** - User Service
- **paymentdb** - Payment Service
- **contentdb** - Content Service
- **accessdb** - Course Access Service
- Reporting Service - No database (fetches data from other services)

## Running the Services

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Build All Services
```powershell
cd C:\Users\KaLo599\github\projects\microservices
mvn clean install
```

### Run Individual Services

**User Service:**
```powershell
cd user-service
mvn spring-boot:run
```

**Payment Service (CRITICAL):**
```powershell
cd payment-service
mvn spring-boot:run
```

**Content Service:**
```powershell
cd content-service
mvn spring-boot:run
```

**Course Access Service:**
```powershell
cd course-access-service
mvn spring-boot:run
```

**Reporting Service:**
```powershell
cd reporting-service
mvn spring-boot:run
```

## Typical User Flows

### Flow 1: Content Creator Creates Course
1. Register as Content Creator (User Service)
2. Login and get JWT token (User Service)
3. Create a course (Content Service)
4. Add modules to course (Content Service)
5. Add lessons to modules (Content Service)
6. Publish course (Content Service)

### Flow 2: User Purchases and Accesses Course
1. Browse published courses (Content Service)
2. Register as User (User Service)
3. Initiate payment (Payment Service)
4. Process payment (Payment Service)
   - On success: User automatically promoted to Learner (User Service)
5. Enroll in purchased course (Course Access Service)
6. Access course content and track progress (Course Access Service)

### Flow 3: Admin Creates Package with Discount
1. Login as Admin (User Service)
2. Create package with multiple courses (Content Service)
3. Set package price (Content Service)
4. Apply discount (Content Service)
5. View analytics dashboard (Reporting Service)
6. Manage users (User Service)

## Security

- JWT-based authentication across all services
- Role-based access control (RBAC)
- Secured admin endpoints
- Password encryption with BCrypt
- Token expiration (24 hours)

## Production Considerations

### Payment Service
- Implement proper payment gateway integration (Stripe, PayPal)
- Set up monitoring and alerts
- Implement database replication
- Set up load balancing
- Configure circuit breaker thresholds

### Course Access Service
- Integrate with CDN for video delivery (CloudFront, Cloudflare)
- Implement video streaming protocols (HLS, DASH)
- Set up caching for frequently accessed content
- Configure auto-scaling based on load

### All Services
- Replace H2 with production databases (MySQL, PostgreSQL)
- Implement service discovery (Eureka, Consul)
- Add API Gateway (Spring Cloud Gateway)
- Implement distributed tracing (Sleuth, Zipkin)
- Add centralized logging (ELK Stack)
- Set up monitoring (Prometheus, Grafana)
- Implement rate limiting
- Add CORS configuration for production domains

## Testing

Each service can be tested independently using:
- H2 Console: http://localhost:{port}/h2-console
- Postman/cURL for API testing
- JUnit for unit tests

## Future Enhancements

1. Service Discovery with Netflix Eureka
2. API Gateway with Spring Cloud Gateway
3. Centralized Configuration with Spring Cloud Config
4. Message Queue integration (RabbitMQ/Kafka) for async communication
5. Docker containerization
6. Kubernetes orchestration
7. Redis caching layer
8. Email notification service
9. Certificate generation service
10. Social authentication (OAuth2)

## License
MIT License

## Support
For issues and questions, please create an issue in the repository.
