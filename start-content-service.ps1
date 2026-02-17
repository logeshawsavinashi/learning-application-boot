# Start Content Service
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "Starting Content Service on Port 8083" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

cd "$PSScriptRoot\content-service"
& "$env:MAVEN_HOME\bin\mvn.cmd" spring-boot:run
