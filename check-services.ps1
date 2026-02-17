# Check Microservices Status

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Checking Microservices Status..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

function Test-Service {
    param (
        [string]$Name,
        [int]$Port,
        [string]$Endpoint = "/actuator/health"
    )

    $url = "http://localhost:$Port$Endpoint"

    try {
        $response = Invoke-WebRequest -Uri $url -Method GET -TimeoutSec 3 -UseBasicParsing -ErrorAction Stop
        if ($response.StatusCode -eq 200) {
            Write-Host "✅ $Name (Port $Port): " -NoNewline -ForegroundColor Green
            Write-Host "RUNNING" -ForegroundColor Green
            return $true
        }
    } catch {
        Write-Host "❌ $Name (Port $Port): " -NoNewline -ForegroundColor Red
        Write-Host "NOT RESPONDING" -ForegroundColor Red
        return $false
    }
}

# Test H2 Console endpoints (more reliable for checking if service is up)
function Test-H2Console {
    param (
        [string]$Name,
        [int]$Port
    )

    $url = "http://localhost:$Port/h2-console"

    try {
        $response = Invoke-WebRequest -Uri $url -Method GET -TimeoutSec 3 -UseBasicParsing -ErrorAction Stop
        if ($response.StatusCode -eq 200) {
            Write-Host "✅ $Name (Port $Port): " -NoNewline -ForegroundColor Green
            Write-Host "RUNNING" -ForegroundColor Green
            return $true
        }
    } catch {
        Write-Host "❌ $Name (Port $Port): " -NoNewline -ForegroundColor Red
        Write-Host "NOT RESPONDING" -ForegroundColor Red
        return $false
    }
}

Write-Host "Testing services (this may take a moment)..." -ForegroundColor Yellow
Write-Host ""

$userServiceStatus = Test-H2Console "User Service" 8081
$paymentServiceStatus = Test-H2Console "Payment Service" 8082
$contentServiceStatus = Test-H2Console "Content Service" 8083
$accessServiceStatus = Test-H2Console "Course Access Service" 8084

# Reporting service doesn't have H2 console, so just check if port is listening
Write-Host "Checking Reporting Service..." -ForegroundColor Yellow
try {
    $tcpClient = New-Object System.Net.Sockets.TcpClient
    $tcpClient.Connect("localhost", 8085)
    $tcpClient.Close()
    Write-Host "✅ Reporting Service (Port 8085): " -NoNewline -ForegroundColor Green
    Write-Host "RUNNING" -ForegroundColor Green
    $reportingServiceStatus = $true
} catch {
    Write-Host "❌ Reporting Service (Port 8085): " -NoNewline -ForegroundColor Red
    Write-Host "NOT RESPONDING" -ForegroundColor Red
    $reportingServiceStatus = $false
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan

$totalServices = 5
$runningServices = @($userServiceStatus, $paymentServiceStatus, $contentServiceStatus, $accessServiceStatus, $reportingServiceStatus) | Where-Object { $_ -eq $true } | Measure-Object | Select-Object -ExpandProperty Count

Write-Host "Services Running: $runningServices / $totalServices" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

if ($runningServices -eq $totalServices) {
    Write-Host "🎉 All services are UP and RUNNING!" -ForegroundColor Green
    Write-Host ""
    Write-Host "API Endpoints:" -ForegroundColor Yellow
    Write-Host "  User Service:         http://localhost:8081/api/auth/" -ForegroundColor White
    Write-Host "  Payment Service:      http://localhost:8082/api/payments/" -ForegroundColor White
    Write-Host "  Content Service:      http://localhost:8083/api/courses/" -ForegroundColor White
    Write-Host "  Course Access:        http://localhost:8084/api/access/" -ForegroundColor White
    Write-Host "  Reporting Service:    http://localhost:8085/api/reports/" -ForegroundColor White
    Write-Host ""
    Write-Host "H2 Consoles:" -ForegroundColor Yellow
    Write-Host "  User DB:      http://localhost:8081/h2-console" -ForegroundColor White
    Write-Host "  Payment DB:   http://localhost:8082/h2-console" -ForegroundColor White
    Write-Host "  Content DB:   http://localhost:8083/h2-console" -ForegroundColor White
    Write-Host "  Access DB:    http://localhost:8084/h2-console" -ForegroundColor White
    Write-Host ""
    Write-Host "See API-GUIDE.md for testing examples!" -ForegroundColor Cyan
} elseif ($runningServices -gt 0) {
    Write-Host "⚠️  Some services are still starting..." -ForegroundColor Yellow
    Write-Host "Please wait a few more seconds and run this script again." -ForegroundColor Yellow
} else {
    Write-Host "❌ No services are responding." -ForegroundColor Red
    Write-Host "Please check if the services were started correctly." -ForegroundColor Red
    Write-Host "Run: .\run-all-services.ps1" -ForegroundColor Yellow
}
