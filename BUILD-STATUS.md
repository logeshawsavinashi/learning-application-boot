# Microservices Build and Run Status

## Build Status
The microservices are currently being built. This may take 1-2 minutes.

## Fixed Issues
✅ Fixed Module class ambiguity error (Java 11 conflict with java.lang.Module)
✅ Updated all scripts to use Maven from MAVEN_HOME environment variable

## Next Steps

### To Run All Services Automatically:
```powershell
.\run-all-services.ps1
```

### To Run Services Individually:
```powershell
.\start-user-service.ps1
.\start-payment-service.ps1
.\start-content-service.ps1
.\start-course-access-service.ps1
.\start-reporting-service.ps1
```

## Service Ports
- User Service: 8081
- Payment Service: 8082 (CRITICAL)
- Content Service: 8083
- Course Access Service: 8084
- Reporting Service: 8085

## H2 Database Consoles
- http://localhost:8081/h2-console (User DB)
- http://localhost:8082/h2-console (Payment DB)
- http://localhost:8083/h2-console (Content DB)
- http://localhost:8084/h2-console (Access DB)

JDBC URL: jdbc:h2:mem:{servicename}db
Username: sa
Password: (empty)
