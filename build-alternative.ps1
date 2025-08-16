# PowerShell Alternative Build Script for DocumentManager
# This script attempts to build and run the Spring Boot application

Write-Host "DocumentManager Alternative Build Script" -ForegroundColor Green
Write-Host "=======================================" -ForegroundColor Green

# Check if Maven wrapper exists
if (Test-Path "mvnw.cmd") {
    Write-Host "Found Maven wrapper, using it..." -ForegroundColor Yellow
    .\mvnw.cmd clean install
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Build successful! Starting application..." -ForegroundColor Green
        .\mvnw.cmd spring-boot:run
    }
    exit
}

# Check if Gradle wrapper exists
if (Test-Path "gradlew.bat") {
    Write-Host "Found Gradle wrapper, using it..." -ForegroundColor Yellow
    .\gradlew.bat build
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Build successful! Starting application..." -ForegroundColor Green
        .\gradlew.bat bootRun
    }
    exit
}

# Alternative: Try to use VS Code Java extension capabilities
Write-Host "Attempting to use VS Code Java Extension..." -ForegroundColor Yellow

# Create a simple classpath for compilation
$sourceDir = "src\main\java"
$resourceDir = "src\main\resources"
$targetDir = "target\classes"

# Create target directory
if (!(Test-Path $targetDir)) {
    New-Item -ItemType Directory -Path $targetDir -Force | Out-Null
}

Write-Host "For now, please use one of these alternatives:" -ForegroundColor Cyan
Write-Host ""
Write-Host "1. Install Maven manually:" -ForegroundColor White
Write-Host "   - Download from: https://maven.apache.org/download.cgi" -ForegroundColor Gray
Write-Host "   - Extract to C:\apache-maven-3.9.5" -ForegroundColor Gray
Write-Host "   - Add C:\apache-maven-3.9.5\bin to PATH" -ForegroundColor Gray
Write-Host ""
Write-Host "2. Use VS Code Command Palette (Ctrl+Shift+P):" -ForegroundColor White
Write-Host "   - Type: 'Java: Reload Projects'" -ForegroundColor Gray
Write-Host "   - Type: 'Spring Boot: Run'" -ForegroundColor Gray
Write-Host ""
Write-Host "3. Use Spring Initializr to create a new project:" -ForegroundColor White
Write-Host "   - Go to: https://start.spring.io/" -ForegroundColor Gray
Write-Host "   - Generate and import project" -ForegroundColor Gray
Write-Host ""
Write-Host "4. Install Chocolatey and use it to install Maven:" -ForegroundColor White
Write-Host "   - Install Chocolatey: https://chocolatey.org/install" -ForegroundColor Gray
Write-Host "   - Run: choco install maven" -ForegroundColor Gray

Write-Host ""
Write-Host "Project is ready to build once Maven is available!" -ForegroundColor Green
