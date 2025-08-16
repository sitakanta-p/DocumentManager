@echo off
echo Building DocumentManager Project without Maven...

REM Create target directories
if not exist "target\classes" mkdir target\classes
if not exist "target\lib" mkdir target\lib

echo.
echo Step 1: Downloading required JAR files...

REM Create a simple PowerShell script to download dependencies
powershell -Command "& {
    $client = New-Object System.Net.WebClient
    $baseUrl = 'https://repo1.maven.org/maven2'
    
    Write-Host 'Downloading Spring Boot Starter Web...'
    $client.DownloadFile('$baseUrl/org/springframework/boot/spring-boot-starter-web/3.1.2/spring-boot-starter-web-3.1.2.jar', 'target\lib\spring-boot-starter-web-3.1.2.jar')
    
    Write-Host 'Downloading Spring Boot Starter Data JPA...'
    $client.DownloadFile('$baseUrl/org/springframework/boot/spring-boot-starter-data-jpa/3.1.2/spring-boot-starter-data-jpa-3.1.2.jar', 'target\lib\spring-boot-starter-data-jpa-3.1.2.jar')
    
    Write-Host 'Downloading H2 Database...'
    $client.DownloadFile('$baseUrl/com/h2database/h2/2.2.220/h2-2.2.220.jar', 'target\lib\h2-2.2.220.jar')
    
    Write-Host 'Dependencies downloaded!'
}"

echo.
echo Step 2: Compiling Java sources...
javac -cp "target\lib\*" -d target\classes -sourcepath src\main\java src\main\java\com\example\documentmanager\*.java src\main\java\com\example\documentmanager\**\*.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Step 3: Copying resources...
xcopy src\main\resources target\classes /E /I /Y

echo.
echo Build completed successfully!
echo To run the application, use: run-app.bat
pause
