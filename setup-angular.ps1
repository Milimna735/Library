# Angular Setup Script for Employee Management System
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Angular Setup Script for Employee Management System" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check Node.js installation
Write-Host "Checking Node.js installation..." -ForegroundColor Yellow
try {
    $nodeVersion = node --version
    Write-Host "Node.js version: $nodeVersion" -ForegroundColor Green
} catch {
    Write-Host "ERROR: Node.js is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Node.js LTS from https://nodejs.org" -ForegroundColor Red
    Write-Host "Make sure to check 'Add to PATH' during installation" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Check npm installation
Write-Host ""
Write-Host "Checking npm installation..." -ForegroundColor Yellow
try {
    $npmVersion = npm --version
    Write-Host "npm version: $npmVersion" -ForegroundColor Green
} catch {
    Write-Host "ERROR: npm is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please reinstall Node.js LTS from https://nodejs.org" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

# Install Angular CLI
Write-Host ""
Write-Host "Installing Angular CLI globally..." -ForegroundColor Yellow
npm install -g @angular/cli

# Create Angular application
Write-Host ""
Write-Host "Creating Angular application..." -ForegroundColor Yellow
ng new frontend --routing --style=css --skip-git --directory=frontend

# Navigate to Angular app directory
Write-Host ""
Write-Host "Navigating to Angular app directory..." -ForegroundColor Yellow
Set-Location frontend

# Install dependencies
Write-Host ""
Write-Host "Installing dependencies..." -ForegroundColor Yellow
npm install

# Install additional packages
Write-Host ""
Write-Host "Installing additional packages for HTTP client..." -ForegroundColor Yellow
npm install @angular/common@^17.0.0

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Setup Complete!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "To start the Angular development server:" -ForegroundColor Yellow
Write-Host "  cd frontend" -ForegroundColor White
Write-Host "  ng serve" -ForegroundColor White
Write-Host ""
Write-Host "The Angular app will be available at: http://localhost:4200" -ForegroundColor Green
Write-Host "Your Spring Boot API should run on: http://localhost:8080" -ForegroundColor Green
Write-Host ""
Write-Host "Next steps:" -ForegroundColor Yellow
Write-Host "1. Copy the provided Angular files to the appropriate directories" -ForegroundColor White
Write-Host "2. Configure your Spring Boot application with CORS" -ForegroundColor White
Write-Host "3. Start both servers and test the integration" -ForegroundColor White
Write-Host ""
Read-Host "Press Enter to continue"






