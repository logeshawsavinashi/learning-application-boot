# Postman Collection - Learning Management System

## 📦 Collection Files

This folder contains the complete Postman collection for testing all microservices:

1. **Learning-Management-System.postman_collection.json** - Main collection with all API requests
2. **LMS-Local-Environment.postman_environment.json** - Environment variables for local testing

---

## 🚀 Quick Start

### Step 1: Import into Postman

1. Open **Postman** desktop app or web version
2. Click **Import** button (top left)
3. Drag and drop both files:
   - `Learning-Management-System.postman_collection.json`
   - `LMS-Local-Environment.postman_environment.json`
4. Click **Import**

### Step 2: Select Environment

1. Click the environment dropdown (top right)
2. Select **"Learning Management System - Local"**
3. You're ready to test!

---

## 📋 Collection Structure

The collection contains **80+ API requests** organized by service:

### 1️⃣ User Service (Port 8081)
- **Authentication**
  - Register Content Creator
  - Register Regular User
  - Register Admin
  - Login (auto-saves JWT token)
  - Get User by ID
- **Admin Operations**
  - Get All Users
  - Block User
  - Unblock User
  - Add Role to User
- **User Operations**
  - Promote User to Learner

### 2️⃣ Payment Service (Port 8082) - CRITICAL
- Initiate Payment
- Process Payment
- Get Payment by Order ID
- Get User Payment History
- Health Check

### 3️⃣ Content Service (Port 8083)
- **Courses**
  - Create Course
  - Update Course
  - Publish Course
  - Get Course by ID
  - Get All Published Courses
  - Get Creator's Courses
- **Modules**
  - Add Module to Course
  - Get Course Modules
- **Lessons**
  - Add Video Lesson
  - Add Article Lesson
  - Get Module Lessons
- **Packages**
  - Create Package
  - Update Package Price
  - Apply Package Discount
  - Get All Packages
  - Get Package by ID

### 4️⃣ Course Access Service (Port 8084)
- Enroll User in Course
- Check User Access
- Get User Enrollments
- Update Lesson Progress
- Mark Lesson as Completed
- Get Course Progress

### 5️⃣ Reporting Service (Port 8085)
- Get Admin Dashboard
- Get User Statistics
- Get Revenue Statistics
- Get Course Statistics
- Get Content Creator Report
- Get Learner Report

### 🔄 Complete Workflows
- **Content Creator Workflow** (6 steps)
  - Register → Login → Create Course → Add Module → Add Lesson → Publish
- **User Purchase Workflow** (8 steps)
  - Browse → Register → Login → Initiate Payment → Process → Enroll → Check Access → Update Progress

---

## 🎯 How to Use

### Method 1: Run Individual Requests

1. Navigate to any folder in the collection
2. Click on a request
3. Click **Send**
4. View response in the bottom panel

### Method 2: Run Complete Workflows

1. Navigate to **"Complete Workflows"** folder
2. Select **"1. Content Creator Workflow"** or **"2. User Purchase Workflow"**
3. Right-click → **Run Folder**
4. Watch all requests execute in sequence
5. Variables are automatically saved between requests

### Method 3: Run Entire Collection

1. Click the **"..."** menu next to collection name
2. Select **Run Collection**
3. Click **Run Learning Management System**
4. All 80+ requests will execute

---

## 🔐 Authentication

### Automatic Token Management

The collection automatically handles JWT tokens:

1. **Login** request has a test script that saves the JWT token
2. All subsequent requests automatically use the token
3. Token is stored in environment variable `{{jwt_token}}`

### Manual Token Management

If needed, you can manually set the token:

1. Run the **Login** request
2. Copy the token from response
3. Go to Environment (top right)
4. Paste token into `jwt_token` variable

---

## 📝 Variables

The collection uses these variables (auto-populated):

| Variable | Description | Auto-Set By |
|----------|-------------|-------------|
| `jwt_token` | JWT authentication token | Login request |
| `user_id` | Current user ID | Register/Login |
| `course_id` | Created course ID | Create Course |
| `module_id` | Created module ID | Add Module |
| `lesson_id` | Created lesson ID | Add Lesson |
| `order_id` | Payment order ID | Initiate Payment |
| `package_id` | Created package ID | Create Package |

You can view/edit variables:
- Click **Environments** (left sidebar)
- Select **"Learning Management System - Local"**
- View/edit values

---

## 🧪 Testing Scenarios

### Scenario 1: Create and Publish a Course

**Folder:** `Complete Workflows > 1. Content Creator Workflow`

Run all 6 requests in sequence:
1. Register as Content Creator
2. Login
3. Create Course
4. Add Module
5. Add Lesson
6. Publish Course

✅ **Result:** Complete course created and published!

### Scenario 2: Purchase and Access Course

**Folder:** `Complete Workflows > 2. User Purchase Workflow`

Run all 8 requests in sequence:
1. Browse Courses (no auth)
2. Register as User
3. Login
4. Initiate Payment
5. Process Payment
6. Enroll in Course
7. Check Access
8. Update Progress

✅ **Result:** User purchased and can access course!

### Scenario 3: Admin Management

1. Register as Admin
2. Login
3. Run requests in `User Service > Admin Operations`

✅ **Result:** View all users, block/unblock, manage roles!

---

## 🎨 Collection Features

### ✅ Test Scripts
- Automatic token extraction from login
- Auto-save IDs for subsequent requests
- Response validation

### ✅ Pre-request Scripts
- Dynamic data generation (timestamps)
- Variable substitution

### ✅ Environment Variables
- Easy switching between environments
- Centralized configuration
- Shared across all requests

### ✅ Folder Organization
- Grouped by service
- Logical workflow sequences
- Easy to navigate

---

## 🔄 Running Tests in Sequence

### Run a Folder
1. Right-click on any folder
2. Select **Run Folder**
3. Configure options (optional):
   - Delay between requests
   - Number of iterations
   - Data file (for data-driven testing)
4. Click **Run**

### Run with Collection Runner
1. Click **Runner** (bottom right)
2. Drag collection/folder to Runner
3. Select environment
4. Configure iterations and delay
5. Click **Run Learning Management System**

---

## 📊 Viewing Results

### Response Body
- Click on any request
- View formatted JSON response
- Use **Pretty**, **Raw**, or **Preview** tabs

### Response Headers
- Click **Headers** tab
- View all response headers
- Check authorization headers

### Test Results
- After running, view **Test Results** tab
- Green checks = passed tests
- Red X = failed tests

---

## 🐛 Troubleshooting

### Problem: "Error: getaddrinfo ENOTFOUND localhost"
**Solution:** Make sure all microservices are running
```powershell
.\check-services.ps1
```

### Problem: "401 Unauthorized"
**Solution:** 
1. Run the Login request first
2. Check if `jwt_token` variable is set
3. Token may have expired (24 hours) - login again

### Problem: "404 Not Found"
**Solution:**
1. Check if the service is running on the correct port
2. Verify the endpoint URL
3. Check if resource exists (e.g., course ID)

### Problem: Variables not updating
**Solution:**
1. Check environment is selected (top right)
2. Look at Test Scripts tab - scripts should set variables
3. Manually set variables if needed

---

## 🚀 Advanced Usage

### Export Test Results

1. Run collection with Collection Runner
2. Click **Export Results** button
3. Save as JSON for reporting

### Generate API Documentation

1. Click **"..."** next to collection name
2. Select **View Documentation**
3. Click **Publish Documentation** to create public docs

### Share Collection

1. Click **Share** button (top right of collection)
2. Get shareable link
3. Or export and share JSON file

### Import into CI/CD

Use Newman (CLI) to run collection in CI/CD:

```bash
# Install Newman
npm install -g newman

# Run collection
newman run Learning-Management-System.postman_collection.json \
  -e LMS-Local-Environment.postman_environment.json \
  --reporters cli,json
```

---

## 📚 Sample Requests

### Example 1: Register and Login

```javascript
// 1. Register
POST http://localhost:8081/api/auth/register
{
  "username": "test_user",
  "email": "test@example.com",
  "password": "Test@123",
  "firstName": "Test",
  "lastName": "User",
  "roles": ["ROLE_USER"]
}

// 2. Login
POST http://localhost:8081/api/auth/login
{
  "username": "test_user",
  "password": "Test@123"
}
// Token auto-saved to {{jwt_token}}
```

### Example 2: Create and Publish Course

```javascript
// 1. Create Course (requires auth)
POST http://localhost:8083/api/courses
Authorization: Bearer {{jwt_token}}
{
  "title": "My Course",
  "description": "Course description",
  "creatorId": {{user_id}},
  "creatorName": "Creator Name",
  "level": "BEGINNER",
  "price": 49.99
}
// Course ID auto-saved to {{course_id}}

// 2. Publish Course
POST http://localhost:8083/api/courses/{{course_id}}/publish
Authorization: Bearer {{jwt_token}}
```

### Example 3: Process Payment

```javascript
// 1. Initiate Payment
POST http://localhost:8082/api/payments/initiate
Authorization: Bearer {{jwt_token}}
{
  "userId": {{user_id}},
  "courseId": {{course_id}},
  "amount": 49.99,
  "paymentMethod": "CREDIT_CARD"
}
// Order ID auto-saved to {{order_id}}

// 2. Process Payment
POST http://localhost:8082/api/payments/process/{{order_id}}?transactionId=TXN-12345
Authorization: Bearer {{jwt_token}}
```

---

## 🎓 Tips for Best Results

### 1. Start with Workflows
Run the complete workflows first to understand the flow

### 2. Use Variables
Let the collection manage variables automatically

### 3. Check Test Results
Look at test results to verify success

### 4. Run in Sequence
Some requests depend on previous requests (e.g., need course_id)

### 5. Monitor Services
Keep an eye on service logs while testing

### 6. Use Folders
Organize your tests by creating folders for custom scenarios

### 7. Save Responses
Save important responses as Examples for documentation

---

## 📈 Collection Statistics

- **Total Requests:** 80+
- **Services Covered:** 5
- **Endpoints Covered:** 40+
- **Complete Workflows:** 2
- **User Roles Tested:** 4
- **Auto Variables:** 7

---

## 🔗 Related Documentation

- **README.md** - Complete system documentation
- **API-GUIDE.md** - Detailed API testing guide
- **CREATED-USERS.md** - Pre-created test users
- **SUCCESS.md** - Services status and quick start

---

## ✅ Pre-configured Features

✅ Bearer token authentication  
✅ Automatic variable extraction  
✅ Test scripts for validation  
✅ Request examples  
✅ Organized folder structure  
✅ Environment variables  
✅ Dynamic data generation  
✅ Complete workflows  

---

## 🎊 You're All Set!

Your Postman collection is ready to test all microservices!

**Next Steps:**
1. Import both files into Postman
2. Select the environment
3. Run the "Complete Workflows" folder
4. Start testing individual APIs

**Happy Testing!** 🚀

---

*Last Updated: January 27, 2026*  
*Collection Version: 1.0.0*  
*Microservices: 5 Services on Ports 8081-8085*
