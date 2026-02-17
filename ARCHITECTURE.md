# Microservices Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         CLIENT APPLICATIONS                              │
│              (Web Browser, Mobile App, Admin Dashboard)                  │
└──────────────────────────────┬──────────────────────────────────────────┘
                               │
                               ↓
┌─────────────────────────────────────────────────────────────────────────┐
│                      API GATEWAY (Future)                                │
│                     Port: 8080 (Not yet implemented)                     │
│           - Request routing, Load balancing, Authentication              │
└──────────────────────────────┬──────────────────────────────────────────┘
                               │
                ┌──────────────┴──────────────┐
                │                             │
                ↓                             ↓
┌───────────────────────────┐   ┌────────────────────────────┐
│   USER SERVICE            │   │  REPORTING SERVICE         │
│   Port: 8081              │   │  Port: 8085                │
│                           │   │                            │
│  - User Registration      │   │  - Admin Dashboard         │
│  - Authentication (JWT)   │   │  - User Analytics          │
│  - Role Management        │   │  - Revenue Reports         │
│  - User Profiles          │   │  - Course Statistics       │
│  - Block/Unblock Users    │   │                            │
│                           │   │  Fetches data from:        │
│  Database: userdb (H2)    │   │  ↓ User Service            │
└───────────┬───────────────┘   │  ↓ Payment Service         │
            │                   │  ↓ Content Service         │
            │                   │  ↓ Course Access Service   │
            │                   └────────────────────────────┘
            │
            ↓
┌───────────────────────────┐
│   PAYMENT SERVICE ⚠️      │
│   Port: 8082              │
│   CRITICAL SERVICE        │
│                           │
│  - Payment Processing     │
│  - Order Management       │
│  - Discount Application   │
│  - Transaction History    │
│  - Circuit Breaker        │
│  - Retry Mechanism        │
│                           │
│  On successful payment:   │
│  → Calls User Service     │
│     to promote to Learner │
│                           │
│  Database: paymentdb (H2) │
└───────────┬───────────────┘
            │
            ↓
┌───────────────────────────┐
│   CONTENT SERVICE         │
│   Port: 8083              │
│                           │
│  - Course Management      │
│  - Module Management      │
│  - Lesson Management      │
│  - Package Management     │
│  - Pricing & Discounts    │
│  - Course Publishing      │
│                           │
│  Database: contentdb (H2) │
└───────────┬───────────────┘
            │
            ↓
┌───────────────────────────┐
│ COURSE ACCESS SERVICE     │
│ Port: 8084                │
│ High Bandwidth Service    │
│                           │
│  - Course Enrollment      │
│  - Access Control         │
│  - Video Streaming        │
│  - Progress Tracking      │
│  - Lesson Completion      │
│                           │
│  Future: CDN Integration  │
│                           │
│  Database: accessdb (H2)  │
└───────────────────────────┘
```

## User Type Interactions

```
┌──────────────────┐
│  CONTENT CREATOR │
└────────┬─────────┘
         │
         ├─► User Service (Register/Login)
         │
         ├─► Content Service (Create/Publish Courses)
         │
         ├─► Reporting Service (View Creator Stats)
         │
         └─► (Can also act as Learner if purchases courses)


┌──────────────────┐
│  ANONYMOUS USER  │
└────────┬─────────┘
         │
         ├─► Content Service (Browse Courses & Packages)
         │
         └─► User Service (Sign Up)


┌──────────────────┐
│     LEARNER      │
└────────┬─────────┘
         │
         ├─► User Service (Login)
         │
         ├─► Payment Service (Purchase Courses)
         │
         ├─► Course Access Service (Access Courses, Track Progress)
         │
         └─► Reporting Service (View Learning Stats)


┌──────────────────┐
│   SITE ADMIN     │
└────────┬─────────┘
         │
         ├─► User Service (Manage Users, Block/Unblock)
         │
         ├─► Content Service (Create Packages, Set Prices)
         │
         ├─► Payment Service (View Transactions)
         │
         └─► Reporting Service (Comprehensive Dashboard)
```

## Data Flow: User Purchase Flow

```
1. User browses courses
   └─► Content Service: GET /api/courses

2. User registers
   └─► User Service: POST /api/auth/register
       Role: ROLE_USER

3. User initiates payment
   └─► Payment Service: POST /api/payments/initiate
       └─► Creates payment record with status: INITIATED

4. User completes payment
   └─► Payment Service: POST /api/payments/process/{orderId}
       └─► Updates payment status to: COMPLETED
       └─► Calls User Service: POST /api/users/{userId}/promote-to-learner
           └─► User now has: ROLE_USER + ROLE_LEARNER

5. System enrolls user in course
   └─► Course Access Service: POST /api/access/enroll
       └─► Creates enrollment record

6. User accesses course content
   └─► Course Access Service: GET /api/access/check/{userId}/{courseId}
       └─► Returns: hasAccess = true

7. User watches lessons and tracks progress
   └─► Course Access Service: POST /api/access/progress
       └─► Updates lesson completion
       └─► Updates course progress percentage
```

## Database Schema Overview

### User Service (userdb)
```
users
├─ id (PK)
├─ username (UNIQUE)
├─ email (UNIQUE)
├─ password (encrypted)
├─ first_name
├─ last_name
├─ is_active
├─ is_blocked
├─ created_at
└─ last_login

roles
├─ id (PK)
├─ name (ENUM: ROLE_CONTENT_CREATOR, ROLE_USER, ROLE_LEARNER, ROLE_ADMIN)
└─ description

user_roles (Many-to-Many)
├─ user_id (FK)
└─ role_id (FK)
```

### Payment Service (paymentdb)
```
payments
├─ id (PK)
├─ user_id
├─ order_id (UNIQUE)
├─ course_id
├─ package_id
├─ amount
├─ discount_amount
├─ final_amount
├─ status (ENUM)
├─ payment_method (ENUM)
├─ transaction_id (UNIQUE)
├─ created_at
└─ completed_at
```

### Content Service (contentdb)
```
courses
├─ id (PK)
├─ title
├─ description
├─ creator_id
├─ creator_name
├─ level (ENUM)
├─ category
├─ price
├─ is_published
├─ created_at
└─ updated_at

modules
├─ id (PK)
├─ title
├─ description
├─ order_index
└─ course_id (FK)

lessons
├─ id (PK)
├─ title
├─ content
├─ content_type (ENUM)
├─ video_url
├─ article_url
├─ duration_minutes
├─ order_index
└─ module_id (FK)

packages
├─ id (PK)
├─ name
├─ description
├─ price
├─ discount_percentage
└─ is_active
```

### Course Access Service (accessdb)
```
enrollments
├─ id (PK)
├─ user_id
├─ course_id
├─ enrolled_at
├─ expires_at
├─ is_active
└─ progress_percentage

lesson_progress
├─ id (PK)
├─ user_id
├─ course_id
├─ lesson_id
├─ is_completed
├─ video_progress_seconds
├─ last_accessed
└─ completed_at
```

## Technology Stack

### Backend
- Java 11
- Spring Boot 2.5.6
- Spring Security + JWT
- Spring Data JPA
- Hibernate
- Resilience4j (Circuit Breaker)
- Lombok

### Database
- H2 (Development)
- MySQL/PostgreSQL (Production)

### Build Tool
- Maven 3.6+

### Future Additions
- Spring Cloud Netflix Eureka (Service Discovery)
- Spring Cloud Gateway (API Gateway)
- Spring Cloud Config (Centralized Configuration)
- Docker & Kubernetes
- Redis (Caching)
- RabbitMQ/Kafka (Message Queue)
- ELK Stack (Logging)
- Prometheus & Grafana (Monitoring)
