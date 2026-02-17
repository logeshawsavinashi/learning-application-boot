# Start Payment Service
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Starting Payment Service on Port 8082 - CRITICAL" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

cd "$PSScriptRoot\payment-service"
& "$env:MAVEN_HOME\bin\mvn.cmd" spring-boot:run
