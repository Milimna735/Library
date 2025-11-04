@echo off
echo ========================================
echo Angular Setup Script for Employee Management System
echo ========================================
echo.

echo Checking Node.js installation...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Node.js is not installed or not in PATH
    echo Please install Node.js LTS from https://nodejs.org
    echo Make sure to check "Add to PATH" during installation
    pause
    exit /b 1
)

echo Node.js version:
node --version

echo.
echo Checking npm installation...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: npm is not installed or not in PATH
    echo Please reinstall Node.js LTS from https://nodejs.org
    pause
    exit /b 1
)

echo npm version:
npm --version

echo.
echo Installing Angular CLI globally...
npm install -g @angular/cli

echo.
echo Creating Angular application...
ng new frontend --routing --style=css --skip-git --directory=frontend

echo.
echo Navigating to Angular app directory...
cd frontend

echo.
echo Installing dependencies...
npm install

echo.
echo Installing additional packages for HTTP client...
npm install @angular/common@^17.0.0

echo.
echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo To start the Angular development server:
echo   cd frontend
echo   ng serve
echo.
echo The Angular app will be available at: http://localhost:4200
echo Your Spring Boot API should run on: http://localhost:8080
echo.
echo Next steps:
echo 1. Copy the provided Angular files to the appropriate directories
echo 2. Configure your Spring Boot application with CORS
echo 3. Start both servers and test the integration
echo.
pause






