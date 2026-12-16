# QueueDesk — Smart Appointment & Queue Management System

A Java 21 / Spring Boot / React / MySQL portfolio starter. Customers register, book half-hour slots, cancel or check in on the appointment date. Staff serve waiting customers and complete visits. Admins add services. JWT bearer authentication and BCrypt password hashing protect the API. Queue updates use five-second polling, not SSE.

## Windows setup
Extract to a NEW folder. Do not overwrite your existing project. Requires Java 21, Maven 3.9+, Node 22+, MySQL 8 and Git. If Maven is not installed, copy `mvnw.cmd`, `mvnw` and the entire `.mvn` directory from your existing Spring Initializr project into this folder, then substitute ` .\mvnw.cmd` for `mvn` below.

Create a fresh database in MySQL Workbench:
```sql
CREATE DATABASE IF NOT EXISTS queuedesk_db;
```
In PowerShell at the extracted project root:
```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/queuedesk_db'
$env:DB_USER='root'
$env:DB_PASSWORD=Read-Host 'MySQL password'
$env:JWT_SECRET=[guid]::NewGuid().ToString()+[guid]::NewGuid().ToString()
$env:ADMIN_PASSWORD=Read-Host 'Choose admin password (8+ characters)'
$env:STAFF_PASSWORD=Read-Host 'Choose staff password (8+ characters)'
mvn clean test
mvn spring-boot:run
```
Use strong distinct passwords. Seed accounts are admin@example.com and staff@example.com; passwords are set only when accounts are first created. Do not commit secrets. Restarting with a new JWT secret invalidates old tokens.

Open a second PowerShell terminal in the root:
```powershell
cd frontend
npm.cmd install
npm.cmd run dev
```
Open the localhost URL printed by Vite. Register a customer, book a future half-hour slot today, check in, then sign in as staff to serve and complete it. Sign in as admin to add a service. Verify that customers cannot access staff/admin endpoints. Run `npm.cmd run build` to verify the frontend build.

## GitHub
After verification, create an empty GitHub repository and run from the root:
```powershell
git init
git add .
git diff --cached --stat
git commit -m "Initial QueueDesk implementation"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/smart-appointment-queue.git
git push -u origin main
```
Inspect staged files for secrets before committing. Add actual screenshots and verified features to this README.

## Limitations
This is an unverified starter, not production-ready. Only a context smoke test is supplied; add API, authorization and concurrency tests. Cancelled slots remain reserved by the unique constraint; queue ordering is displayed but staff can choose any waiting appointment. No SSE, walk-in booking, deployment, Flyway migrations or advanced scheduling yet. Uses Hibernate schema update for local development. Frontend uses Vite's development proxy; production hosting requires reverse proxy configuration. Review and test before claiming features on your resume.
