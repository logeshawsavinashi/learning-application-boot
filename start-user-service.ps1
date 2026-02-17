# Start User Service
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Starting User Service on Port 8081" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

cd "$PSScriptRoot\user-service"
& "$env:MAVEN_HOME\bin\mvn.cmd" spring-boot:run
