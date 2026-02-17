# Stop All Spring Boot Services

Write-Host "Stopping all Spring Boot microservices..." -ForegroundColor Yellow

# Find and kill all Java processes running Spring Boot
$springBootProcesses = Get-Process java -ErrorAction SilentlyContinue | Where-Object {
    $_.Path -like "*java*" -and
    (Get-WmiObject Win32_Process -Filter "ProcessId = $($_.Id)").CommandLine -like "*spring-boot*"
}

if ($springBootProcesses) {
    $springBootProcesses | ForEach-Object {
        Write-Host "Stopping process $($_.Id)..." -ForegroundColor Red
        Stop-Process -Id $_.Id -Force
    }
    Write-Host "All services stopped." -ForegroundColor Green
} else {
    Write-Host "No running services found." -ForegroundColor Yellow
}
