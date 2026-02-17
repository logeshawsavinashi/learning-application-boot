# Created Users in Authentication System

## ✅ Users Successfully Created

The following users have been created in the User Service (Port 8081):

### 1. Content Creator
- **Username:** `john_creator`
- **Password:** `Creator@123`
- **Email:** john.creator@example.com
- **Role:** ROLE_CONTENT_CREATOR
- **Capabilities:** Can create courses, modules, and lessons

### 2. Regular User
- **Username:** `jane_user`
- **Password:** `User@123`
- **Email:** jane.user@example.com
- **Role:** ROLE_USER
- **Capabilities:** Can browse and purchase courses

### 3. Administrator
- **Username:** `admin`
- **Password:** `Admin@123`
- **Email:** admin@example.com
- **Role:** ROLE_ADMIN
- **Capabilities:** Full system access, user management, analytics

### 4. Multi-Role User
- **Username:** `bob_multi`
- **Password:** `Multi@123`
- **Email:** bob.multi@example.com
- **Roles:** ROLE_CONTENT_CREATOR, ROLE_USER
- **Capabilities:** Can create content AND purchase courses

---

## 🔐 Login Instructions

Use these credentials to test the authentication system:

### PowerShell Login Example:
```powershell
$loginBody = @{
    username = "john_creator"
    password = "Creator@123"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8081/api/auth/login" `
  -Method POST -ContentType "application/json" -Body $loginBody

$token = $response.token
Write-Host "JWT Token: $token"
```

### cURL Login Example:
```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"john_creator","password":"Creator@123"}'
```

---

## 📊 View Users in Database

Access the H2 Console to see the created users:

1. Open: http://localhost:8081/h2-console
2. **JDBC URL:** `jdbc:h2:mem:userdb`
3. **Username:** `sa`
4. **Password:** (leave empty)
5. Run SQL: `SELECT * FROM USERS;`

---

## 🧪 Test Scenarios

### Scenario 1: Content Creator Creates Course
```powershell
# 1. Login as content creator
$login = @{ username = "john_creator"; password = "Creator@123" } | ConvertTo-Json
$auth = Invoke-RestMethod -Uri "http://localhost:8081/api/auth/login" -Method POST -ContentType "application/json" -Body $login
$token = $auth.token

# 2. Create a course
$course = @{
    title = "My First Course"
    description = "Test course"
    creatorId = $auth.id
    creatorName = "$($auth.username)"
    level = "BEGINNER"
    price = 29.99
} | ConvertTo-Json

$headers = @{ "Authorization" = "Bearer $token"; "Content-Type" = "application/json" }
Invoke-RestMethod -Uri "http://localhost:8083/api/courses" -Method POST -Headers $headers -Body $course
```

### Scenario 2: User Purchases Course
```powershell
# 1. Login as user
$login = @{ username = "jane_user"; password = "User@123" } | ConvertTo-Json
$auth = Invoke-RestMethod -Uri "http://localhost:8081/api/auth/login" -Method POST -ContentType "application/json" -Body $login
$token = $auth.token

# 2. Initiate payment
$payment = @{
    userId = $auth.id
    courseId = 1
    amount = 29.99
    paymentMethod = "CREDIT_CARD"
} | ConvertTo-Json

$headers = @{ "Authorization" = "Bearer $token"; "Content-Type" = "application/json" }
Invoke-RestMethod -Uri "http://localhost:8082/api/payments/initiate" -Method POST -Headers $headers -Body $payment
```

### Scenario 3: Admin Views All Users
```powershell
# 1. Login as admin
$login = @{ username = "admin"; password = "Admin@123" } | ConvertTo-Json
$auth = Invoke-RestMethod -Uri "http://localhost:8081/api/auth/login" -Method POST -ContentType "application/json" -Body $login
$token = $auth.token

# 2. Get all users
$headers = @{ "Authorization" = "Bearer $token" }
Invoke-RestMethod -Uri "http://localhost:8081/api/admin/users" -Method GET -Headers $headers
```

---

## 🔄 Password Reset (Future Feature)

Currently, passwords are stored securely using BCrypt encryption. To change a password, you would need to:
1. Re-register with a new account, or
2. Add a password reset feature to the User Service

---

## 🛡️ Security Notes

- ✅ All passwords are encrypted with BCrypt
- ✅ JWT tokens expire after 24 hours
- ✅ Role-based access control is enforced
- ✅ Admin endpoints require ROLE_ADMIN
- ✅ Tokens must be included in Authorization header: `Bearer {token}`

---

## 📝 Additional Users

To create more users, use the registration endpoint:

```powershell
$newUser = @{
    username = "your_username"
    email = "your@email.com"
    password = "YourPassword123"
    firstName = "Your"
    lastName = "Name"
    roles = @("ROLE_USER")  # or ROLE_CONTENT_CREATOR, ROLE_ADMIN
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8081/api/auth/register" `
  -Method POST -ContentType "application/json" -Body $newUser
```

---

## ✅ Users Ready to Use!

All users have been created successfully and are ready for testing the complete Learning Management System workflows.

**Next Steps:**
1. Test login with any of the created users
2. Create courses with the content creator account
3. Test purchase workflows with the regular user
4. Manage the system with the admin account

See **API-GUIDE.md** for more detailed testing scenarios!

---

*Created: January 27, 2026*
*Service: User Service (Port 8081)*
