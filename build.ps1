# Build and Run All Microservices

Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Learning Management System Builder" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host ""

# Build parent project
Write-Host "Building parent project..." -ForegroundColor Yellow
& "$env:MAVEN_HOME\bin\mvn.cmd" clean install -DskipTests

if ($LASTEXITCODE -ne 0) {
    Write-Host "Build failed!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Build successful!" -ForegroundColor Green
Write-Host ""
Write-Host "To run individual services, use:" -ForegroundColor Cyan
Write-Host ""
Write-Host "User Service (Port 8081):" -ForegroundColor White
Write-Host "  cd user-service && mvn spring-boot:run" -ForegroundColor Gray
Write-Host ""
Write-Host "Payment Service (Port 8082) - CRITICAL:" -ForegroundColor White
Write-Host "  cd payment-service && mvn spring-boot:run" -ForegroundColor Gray
Write-Host ""
Write-Host "Content Service (Port 8083):" -ForegroundColor White
Write-Host "  cd content-service && mvn spring-boot:run" -ForegroundColor Gray
Write-Host ""
Write-Host "Course Access Service (Port 8084):" -ForegroundColor White
Write-Host "  cd course-access-service && mvn spring-boot:run" -ForegroundColor Gray
Write-Host ""
Write-Host "Reporting Service (Port 8085):" -ForegroundColor White
Write-Host "  cd reporting-service && mvn spring-boot:run" -ForegroundColor Gray
Write-Host ""
Write-Host "Or use the run-all-services.ps1 script to start all services at once" -ForegroundColor Yellow
