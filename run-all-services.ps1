# Run All Microservices in Background

Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Starting All Microservices..." -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host ""

# Function to start a service
function Start-Service {
    param (
        [string]$ServiceName,
        [string]$ServicePath,
        [int]$Port
    )

    Write-Host "Starting $ServiceName on port $Port..." -ForegroundColor Yellow

    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$ServicePath'; & '$env:MAVEN_HOME\bin\mvn.cmd' spring-boot:run" -WindowStyle Normal

    Start-Sleep -Seconds 2
}

# Start all services
Start-Service "User Service" "$PSScriptRoot\user-service" 8081
Start-Service "Payment Service (CRITICAL)" "$PSScriptRoot\payment-service" 8082
Start-Service "Content Service" "$PSScriptRoot\content-service" 8083
Start-Service "Course Access Service" "$PSScriptRoot\course-access-service" 8084
Start-Service "Reporting Service" "$PSScriptRoot\reporting-service" 8085

Write-Host ""
Write-Host "=====================================" -ForegroundColor Green
Write-Host "All services are starting..." -ForegroundColor Green
Write-Host "=====================================" -ForegroundColor Green
Write-Host ""
Write-Host "Wait 30-60 seconds for all services to be fully up and running." -ForegroundColor Yellow
Write-Host ""
Write-Host "Service URLs:" -ForegroundColor Cyan
Write-Host "  User Service:         http://localhost:8081" -ForegroundColor White
Write-Host "  Payment Service:      http://localhost:8082" -ForegroundColor White
Write-Host "  Content Service:      http://localhost:8083" -ForegroundColor White
Write-Host "  Course Access:        http://localhost:8084" -ForegroundColor White
Write-Host "  Reporting Service:    http://localhost:8085" -ForegroundColor White
Write-Host ""
Write-Host "H2 Console:" -ForegroundColor Cyan
Write-Host "  User DB:      http://localhost:8081/h2-console" -ForegroundColor White
Write-Host "  Payment DB:   http://localhost:8082/h2-console" -ForegroundColor White
Write-Host "  Content DB:   http://localhost:8083/h2-console" -ForegroundColor White
Write-Host "  Access DB:    http://localhost:8084/h2-console" -ForegroundColor White
Write-Host ""
Write-Host "Press Ctrl+C in each service window to stop" -ForegroundColor Yellow
