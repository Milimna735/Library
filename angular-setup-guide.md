# Angular Setup Guide for Employee Management System

## Prerequisites
- Node.js LTS (v18 or higher) - Download from https://nodejs.org
- npm (comes with Node.js)

## Installation Steps

### 1. Install Node.js LTS
- Download from: https://nodejs.org/en/download
- Run the installer
- Restart your terminal/PowerShell
- Verify: `node --version` and `npm --version`

### 2. Install Angular CLI
```bash
npm install -g @angular/cli
```

### 3. Create Angular Application
```bash
# Navigate to your project root
cd C:\Users\aaron\Downloads\empl

# Create Angular app in a new directory
ng new frontend --routing --style=css --skip-git

# Navigate to the Angular app
cd frontend

# Install additional dependencies
npm install
```

### 4. Configure CORS in Spring Boot
Add CORS configuration to allow Angular frontend to communicate with Spring Boot backend.

### 5. Create Angular Services
Create services to communicate with your Spring Boot APIs:
- BookService for book management
- EmployeeService for employee management

### 6. Create Angular Components
- Book list component
- Book form component
- Employee management components

### 7. Update Maven Configuration
Configure Maven to build and serve the Angular application.

## Project Structure After Setup
```
empl/
├── empldata/          (Spring Boot - Data layer)
├── emplbiz/           (Spring Boot - Business layer)
├── sbemplms/          (Spring Boot - Web layer)
├── emplms/            (JavaFX application)
├── frontend/          (Angular application)
└── pom.xml
```

## Next Steps
1. Install Node.js LTS
2. Run the Angular CLI installation command
3. Create the Angular application
4. Configure CORS in Spring Boot
5. Create Angular services and components


