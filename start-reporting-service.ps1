# Start Reporting Service
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Starting Reporting Service on Port 8085" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

cd "$PSScriptRoot\reporting-service"
& "$env:MAVEN_HOME\bin\mvn.cmd" spring-boot:run
