# Generate Consolidated Word Document using Pandoc (Alternative Method)

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Generating Word Document with Pandoc" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if Pandoc is installed
$pandocInstalled = Get-Command pandoc -ErrorAction SilentlyContinue

if (-not $pandocInstalled) {
    Write-Host "Pandoc not found. Attempting to install..." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Please install Pandoc from: https://pandoc.org/installing.html" -ForegroundColor Yellow
    Write-Host "Or run: choco install pandoc (if you have Chocolatey)" -ForegroundColor Yellow
    Write-Host "Or run: winget install --id JohnMacFarlane.Pandoc" -ForegroundColor Yellow
    Write-Host ""

    # Try winget install
    $winget = Get-Command winget -ErrorAction SilentlyContinue
    if ($winget) {
        Write-Host "Attempting to install with winget..." -ForegroundColor Yellow
        winget install --id JohnMacFarlane.Pandoc --silent --accept-source-agreements --accept-package-agreements

        # Refresh PATH
        $env:Path = [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")
        $pandocInstalled = Get-Command pandoc -ErrorAction SilentlyContinue
    }
}

if (-not $pandocInstalled) {
    Write-Host "✗ Pandoc is not installed. Please install it first." -ForegroundColor Red
    Write-Host "  Falling back to creating a consolidated markdown file instead..." -ForegroundColor Yellow

    # Create consolidated markdown
    $outputMd = "C:\Users\KaLo599\github\projects\microservices\Learning-Management-System-Complete-Documentation.md"
    $basePath = "C:\Users\KaLo599\github\projects\microservices"

    $markdownOrder = @(
        "README.md",
        "ARCHITECTURE.md",
        "API-GUIDE.md",
        "CREATED-USERS.md",
        "SUCCESS.md",
        "SERVICES-RUNNING.md",
        "SUMMARY.md",
        "IMPLEMENTATION-COMPLETE.md",
        "BUILD-STATUS.md",
        "postman\README.md",
        "postman\IMPORT-GUIDE.md"
    )

    $content = "# Learning Management System - Complete Documentation`n`n"
    $content += "**Project:** Learning Management System`n"
    $content += "**Architecture:** Microservices (5 Services)`n"
    $content += "**Technology:** Spring Boot, Java 11, H2 Database`n"
    $content += "**Date:** January 27, 2026`n"
    $content += "**Version:** 1.0.0`n`n"
    $content += "---`n`n"

    foreach ($mdFile in $markdownOrder) {
        $fullPath = Join-Path $basePath $mdFile
        if (Test-Path $fullPath) {
            Write-Host "Adding: $mdFile" -ForegroundColor Yellow
            $content += "`n`n---`n`n"
            $content += "# Section: $mdFile`n`n"
            $content += Get-Content $fullPath -Raw
            $content += "`n`n"
        }
    }

    $content | Out-File -FilePath $outputMd -Encoding UTF8
    Write-Host "✓ Consolidated Markdown created: $outputMd" -ForegroundColor Green
    Write-Host ""
    Write-Host "You can convert this to Word using:" -ForegroundColor Yellow
    Write-Host "  1. Open in Word and Save As .docx" -ForegroundColor White
    Write-Host "  2. Use an online converter" -ForegroundColor White
    Write-Host "  3. Install Pandoc and run this script again" -ForegroundColor White

    Start-Process notepad.exe $outputMd
    exit 0
}

# Pandoc is available, proceed with conversion
Write-Host "✓ Pandoc found" -ForegroundColor Green
Write-Host ""

$basePath = "C:\Users\KaLo599\github\projects\microservices"
$tempMd = "$basePath\temp-consolidated.md"
$outputDocx = "$basePath\Learning-Management-System-Complete-Documentation.docx"

# Create consolidated markdown
Write-Host "Creating consolidated markdown..." -ForegroundColor Yellow

$markdownOrder = @(
    "README.md",
    "ARCHITECTURE.md",
    "API-GUIDE.md",
    "CREATED-USERS.md",
    "SUCCESS.md",
    "SERVICES-RUNNING.md",
    "SUMMARY.md",
    "IMPLEMENTATION-COMPLETE.md",
    "BUILD-STATUS.md",
    "postman\README.md",
    "postman\IMPORT-GUIDE.md"
)

$content = "---`n"
$content += "title: 'Learning Management System - Complete Documentation'`n"
$content += "subtitle: 'Microservices Architecture'`n"
$content += "author: 'Generated Documentation'`n"
$content += "date: 'January 27, 2026'`n"
$content += "toc: true`n"
$content += "toc-depth: 3`n"
$content += "numbersections: true`n"
$content += "geometry: margin=1in`n"
$content += "fontsize: 11pt`n"
$content += "---`n`n"

$content += "# Overview`n`n"
$content += "**Project:** Learning Management System`n"
$content += "**Architecture:** Microservices (5 Services)`n"
$content += "**Technology:** Spring Boot, Java 11, H2 Database`n"
$content += "**Ports:** 8081-8085`n"
$content += "**Version:** 1.0.0`n`n"

foreach ($mdFile in $markdownOrder) {
    $fullPath = Join-Path $basePath $mdFile
    if (Test-Path $fullPath) {
        Write-Host "  Processing: $mdFile" -ForegroundColor Gray

        $sectionName = [System.IO.Path]::GetFileNameWithoutExtension($mdFile)
        if ($mdFile -like "postman\*") {
            $sectionName = "Postman - " + $sectionName
        }

        $content += "`n`n\\newpage`n`n"
        $content += "# $sectionName`n`n"

        # Read and process markdown content to adjust heading levels
        $mdContent = Get-Content $fullPath -Raw

        # Adjust heading levels (shift all headings down by 1 level)
        # So # becomes ##, ## becomes ###, etc.
        # This makes the section name the top-level heading
        $mdContent = $mdContent -replace '^# ', '## '
        $mdContent = $mdContent -replace '`n# ', "`n## "
        $mdContent = $mdContent -replace '^## ', '### '
        $mdContent = $mdContent -replace '`n## ', "`n### "
        $mdContent = $mdContent -replace '^### ', '#### '
        $mdContent = $mdContent -replace '`n### ', "`n#### "
        $mdContent = $mdContent -replace '^#### ', '##### '
        $mdContent = $mdContent -replace '`n#### ', "`n##### "

        $content += $mdContent
        $content += "`n`n"
    }
}

# Add Postman Collection Info
$content += "`n`n\\newpage`n`n"
$content += "# Postman Collection Files`n`n"
$content += "## Collection JSON`n`n"
$content += "The Postman collection contains 80+ pre-configured API requests.`n`n"
$content += "**File:** ``Learning-Management-System.postman_collection.json```n`n"
$content += "**Features:**`n"
$content += "- Automatic JWT token management`n"
$content += "- Pre-configured authentication`n"
$content += "- Environment variables`n"
$content += "- Complete workflows`n"
$content += "- Test scripts`n`n"

# Save consolidated markdown
$content | Out-File -FilePath $tempMd -Encoding UTF8
Write-Host "✓ Consolidated markdown created" -ForegroundColor Green

# Convert to Word using Pandoc
Write-Host "Converting to Word document..." -ForegroundColor Yellow

$pandocArgs = @(
    $tempMd,
    "-o", $outputDocx,
    "--toc",
    "--toc-depth=4",
    "--number-sections",
    "--highlight-style=tango",
    "-V", "geometry:margin=1in",
    "-V", "fontsize=11pt",
    "--standalone"
)

try {
    & pandoc @pandocArgs

    if (Test-Path $outputDocx) {
        Write-Host "✓ Word document created successfully!" -ForegroundColor Green

        # Clean up temp file
        Remove-Item $tempMd -Force

        # Get file size
        $fileSize = (Get-Item $outputDocx).Length / 1KB

        Write-Host ""
        Write-Host "========================================" -ForegroundColor Cyan
        Write-Host "✓ Document Generated Successfully!" -ForegroundColor Green
        Write-Host "========================================" -ForegroundColor Cyan
        Write-Host ""
        Write-Host "Location: $outputDocx" -ForegroundColor White
        Write-Host "Size: $([math]::Round($fileSize, 2)) KB" -ForegroundColor White
        Write-Host ""
        Write-Host "Document contains:" -ForegroundColor Yellow
        Write-Host "  • Complete system documentation" -ForegroundColor White
        Write-Host "  • Architecture details" -ForegroundColor White
        Write-Host "  • API testing guide" -ForegroundColor White
        Write-Host "  • Postman collection documentation" -ForegroundColor White
        Write-Host "  • User guides and workflows" -ForegroundColor White
        Write-Host "  • Implementation details" -ForegroundColor White
        Write-Host "  • 11 sections, auto-generated TOC" -ForegroundColor White
        Write-Host ""
        Write-Host "Opening document..." -ForegroundColor Yellow
        Start-Process $outputDocx
    }
} catch {
    Write-Host "✗ Error during conversion: $($_.Exception.Message)" -ForegroundColor Red
    Write-Host "Consolidated markdown is available at: $tempMd" -ForegroundColor Yellow
}
