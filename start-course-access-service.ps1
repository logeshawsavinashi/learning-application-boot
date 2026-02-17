# Start Course Access Service
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Starting Course Access Service on Port 8084" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

cd "$PSScriptRoot\course-access-service"
& "$env:MAVEN_HOME\bin\mvn.cmd" spring-boot:run
