# QueueDesk — Smart Appointment & Queue Management System

## Overview

QueueDesk is a full-stack application for managing scheduled appointments and customer queues. It connects customers, service staff and administrators through role-specific workflows.

## Features

- Customer registration, half-hour appointment booking and cancellation
- Check-in on the appointment date
- Staff queue management and visit completion
- Administrative service management
- JWT bearer authentication and BCrypt password hashing
- Queue refresh every five seconds

## Technology Stack

Java 21, Spring Boot, React, Vite, MySQL, JWT, BCrypt, Maven.

## Local Setup (Windows)

Prerequisites: Java 21, MySQL 8, Node.js 22+, Maven 3.9+ (or Maven Wrapper), Git.

Create the database in MySQL:

```sql
CREATE DATABASE IF NOT EXISTS queuedesk_db;
```

From the repository root, configure the environment and start the backend in PowerShell:

```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/queuedesk_db'
$env:DB_USER='root'
$env:DB_PASSWORD=[System.Net.NetworkCredential]::new('',(Read-Host 'MySQL password' -AsSecureString)).Password
$env:JWT_SECRET=[guid]::NewGuid().ToString()+[guid]::NewGuid().ToString()
$env:ADMIN_PASSWORD=Read-Host 'Choose admin password (8+ characters)'
$env:STAFF_PASSWORD=Read-Host 'Choose staff password (8+ characters)'
mvn clean test
mvn spring-boot:run
```

Use installed Maven (`mvn`) if the Maven Wrapper is unavailable, or `.\mvnw.cmd` in place of `mvn` if the wrapper is present.

Demo accounts: `admin@example.com` and `staff@example.com`. Passwords are assigned when the accounts are first created. Use strong, distinct passwords and never commit credentials or JWT secrets. Changing the JWT secret invalidates existing tokens.

In a separate terminal, start the frontend:

```powershell
cd frontend
npm.cmd install
npm.cmd run dev
```

Open the local URL printed by Vite.

## Testing

Run backend tests from the repository root:

```powershell
mvn clean test
```

Build the frontend from the `frontend` directory:

```powershell
npm.cmd run build
```

### Manual verification

Register a customer, book a future slot for today and check in. Sign in as staff to serve and complete the visit. Sign in as admin to add a service. Verify that customers cannot access staff or admin endpoints.

## Current Limitations

Cancelled slots remain reserved by the database unique constraint. Staff can select any waiting appointment. Queue updates use polling rather than SSE. Walk-in booking, advanced scheduling, deployment and Flyway migrations are not implemented. Hibernate schema update and the Vite development proxy are intended for local development. The supplied backend test is a context smoke test; API, authorization and concurrency coverage remain future work.

## Author

Gopal Krishna Garnaik — [GitHub](https://github.com/gkgarnaik)
