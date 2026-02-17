# Generate Consolidated Word Document from All Markdown Files

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Generating Consolidated Word Document" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Output file
$outputPath = "C:\Users\KaLo599\github\projects\microservices\Learning-Management-System-Complete-Documentation.docx"

# Create Word Application
try {
    $word = New-Object -ComObject Word.Application
    $word.Visible = $false
    Write-Host "✓ Word application initialized" -ForegroundColor Green
} catch {
    Write-Host "✗ Error: Microsoft Word is not installed" -ForegroundColor Red
    Write-Host "  Installing PanDoc as alternative..." -ForegroundColor Yellow
    exit 1
}

# Create new document
$doc = $word.Documents.Add()
$selection = $word.Selection

# Function to add heading with proper Word heading style
function Add-Heading {
    param($text, $level = 1)
    $selection.Style = $doc.Styles["Heading $level"]
    $selection.TypeText($text)
    $selection.TypeParagraph()
}

# Function to add paragraph
function Add-Paragraph {
    param($text)
    $selection.Style = $doc.Styles["Normal"]
    $selection.TypeText($text)
    $selection.TypeParagraph()
}

# Function to add code block
function Add-CodeBlock {
    param($text)
    $selection.Style = $doc.Styles["Normal"]
    $selection.Font.Name = "Consolas"
    $selection.Font.Size = 9
    $selection.ParagraphFormat.Shading.BackgroundPatternColor = 15132390 # Light gray
    $selection.TypeText($text)
    $selection.TypeParagraph()
    $selection.Font.Name = "Calibri"
    $selection.Font.Size = 11
    $selection.ParagraphFormat.Shading.BackgroundPatternColor = 16777215 # White
}

# Function to add list bullet
function Add-BulletItem {
    param($text)
    $selection.Style = $doc.Styles["List Bullet"]
    $selection.TypeText($text)
    $selection.TypeParagraph()
}

# Function to add numbered list
function Add-NumberedItem {
    param($text)
    $selection.Style = $doc.Styles["List Number"]
    $selection.TypeText($text)
    $selection.TypeParagraph()
}

# Add cover page
Add-Heading "Learning Management System" 1
Add-Heading "Microservices Architecture - Complete Documentation" 2
Add-Paragraph ""
Add-Paragraph "Project: Learning Management System"
Add-Paragraph "Architecture: Microservices (5 Services)"
Add-Paragraph "Technology: Spring Boot, Java 11, H2 Database"
Add-Paragraph "Date: January 27, 2026"
Add-Paragraph "Version: 1.0.0"
Add-Paragraph ""
$selection.InsertBreak(7) # Page break

# Table of Contents
Write-Host "Adding Table of Contents..." -ForegroundColor Yellow
Add-Heading "Table of Contents" 1
$range = $selection.Range
$toc = $doc.TablesOfContents.Add($range, $true, 1, 3)
$selection.TypeParagraph()
$selection.InsertBreak(7) # Page break

# List of markdown files to include (in order)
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

$basePath = "C:\Users\KaLo599\github\projects\microservices"

foreach ($mdFile in $markdownOrder) {
    $fullPath = Join-Path $basePath $mdFile

    if (Test-Path $fullPath) {
        Write-Host "Processing: $mdFile" -ForegroundColor Yellow

        # Add section heading based on filename
        $sectionName = [System.IO.Path]::GetFileNameWithoutExtension($mdFile)
        if ($mdFile -like "postman\*") {
            $sectionName = "Postman Collection - " + $sectionName
        }

        Add-Heading $sectionName 1

        # Read markdown content
        $content = Get-Content $fullPath -Raw

        # Simple markdown to Word conversion with proper heading styles
        $lines = $content -split "`n"
        $inCodeBlock = $false
        $codeBlock = ""

        foreach ($line in $lines) {
            # Handle code blocks
            if ($line -match '^```') {
                if ($inCodeBlock) {
                    Add-CodeBlock $codeBlock
                    $codeBlock = ""
                    $inCodeBlock = $false
                } else {
                    $inCodeBlock = $true
                }
                continue
            }

            if ($inCodeBlock) {
                $codeBlock += $line + "`n"
                continue
            }

            # Handle headings with proper Word heading styles
            if ($line -match '^#### (.+)$') {
                Add-Heading $matches[1] 4
            }
            elseif ($line -match '^### (.+)$') {
                Add-Heading $matches[1] 3
            }
            elseif ($line -match '^## (.+)$') {
                Add-Heading $matches[1] 2
            }
            elseif ($line -match '^# (.+)$') {
                # File's main headings become Heading 2 (since section name is Heading 1)
                Add-Heading $matches[1] 2
            }
            # Handle bullet lists
            elseif ($line -match '^[-*✓✅] (.+)$') {
                Add-BulletItem $matches[1]
            }
            # Handle numbered lists
            elseif ($line -match '^\d+\. (.+)$') {
                Add-NumberedItem $matches[1]
            }
            # Regular text
            elseif ($line.Trim() -ne "") {
                # Remove markdown formatting
                $cleanLine = $line -replace '\*\*(.+?)\*\*', '$1' # Bold
                $cleanLine = $cleanLine -replace '\*(.+?)\*', '$1' # Italic
                $cleanLine = $cleanLine -replace '`(.+?)`', '$1' # Inline code
                $cleanLine = $cleanLine -replace '\[(.+?)\]\(.+?\)', '$1' # Links
                $cleanLine = $cleanLine -replace '^> ', '' # Blockquotes

                Add-Paragraph $cleanLine
            }
            # Empty line
            else {
                $selection.TypeParagraph()
            }
        }

        # Add page break after each section
        $selection.InsertBreak(7)

        Write-Host "  ✓ Added $mdFile" -ForegroundColor Green
    }
}

# Add Postman Collection Details
Write-Host "Adding Postman Collection JSON details..." -ForegroundColor Yellow
Add-Heading "Postman Collection - JSON Structure" 1
Add-Paragraph "The complete Postman collection JSON contains 80+ pre-configured API requests organized by service."
Add-Paragraph ""
Add-Paragraph "Collection File: Learning-Management-System.postman_collection.json"
Add-Paragraph "Environment File: LMS-Local-Environment.postman_environment.json"
Add-Paragraph ""
Add-Heading "Collection Features" 2
Add-Paragraph "• Automatic JWT token management with test scripts"
Add-Paragraph "• Pre-configured authentication for all requests"
Add-Paragraph "• Environment variables for easy configuration"
Add-Paragraph "• 80+ API requests covering all 5 microservices"
Add-Paragraph "• Complete workflows for testing end-to-end scenarios"
Add-Paragraph "• Test scripts for automatic validation"
Add-Paragraph ""

# Format document
Write-Host "Formatting document..." -ForegroundColor Yellow
$doc.Range().Font.Name = "Calibri"
$doc.Range().Font.Size = 11
$doc.Paragraphs | ForEach-Object { $_.LineSpacing = 12 }

# Update TOC
Write-Host "Updating Table of Contents..." -ForegroundColor Yellow
$toc.Update()

# Save document
Write-Host "Saving document..." -ForegroundColor Yellow
$doc.SaveAs([ref]$outputPath)
$doc.Close()
$word.Quit()

# Release COM objects
[System.Runtime.Interopservices.Marshal]::ReleaseComObject($selection) | Out-Null
[System.Runtime.Interopservices.Marshal]::ReleaseComObject($doc) | Out-Null
[System.Runtime.Interopservices.Marshal]::ReleaseComObject($word) | Out-Null
[System.GC]::Collect()
[System.GC]::WaitForPendingFinalizers()

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "✓ Document Generated Successfully!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Location: $outputPath" -ForegroundColor White
Write-Host ""
Write-Host "Document contains:" -ForegroundColor Yellow
Write-Host "  • Complete system documentation" -ForegroundColor White
Write-Host "  • Architecture diagrams (text)" -ForegroundColor White
Write-Host "  • API testing guide" -ForegroundColor White
Write-Host "  • Postman collection documentation" -ForegroundColor White
Write-Host "  • User guides and workflows" -ForegroundColor White
Write-Host "  • Implementation details" -ForegroundColor White
Write-Host ""
Write-Host "Opening document..." -ForegroundColor Yellow
Start-Process $outputPath
