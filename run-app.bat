@echo off
echo Starting DocumentManager Application...

REM Check if build exists
if not exist "target\classes" (
    echo Build not found. Running build first...
    call build.bat
)

echo.
echo Running Spring Boot Application...
java -cp "target\classes;target\lib\*" com.example.documentmanager.DocumentManagerApplication

pause
