# Lost and Found Project

This project has a Spring Boot backend, a React frontend, and an Oracle database.

## Requirements

- Java 17 or newer
- Node.js and npm
- Oracle Database running locally
- Internet access for the first dependency install

## Install Dependencies

From the project root:

```powershell
cd "E:\bob project"
.\scripts\install-dependencies.ps1
```

This installs frontend dependencies with `npm install` and downloads backend Maven dependencies into local project folders.

If PowerShell blocks the script, run:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\install-dependencies.ps1
```

## Run Backend

Open a PowerShell terminal and run:

```powershell
cd "E:\bob project\LostFoundProject\LostFoundProject\lostFoundApplication"

$env:DB_URL="jdbc:oracle:thin:@localhost:1521/FREEPDB1"
$env:DB_USERNAME="system"
$env:DB_PASSWORD="your_oracle_password"
$env:MAVEN_USER_HOME="E:\bob project\LostFoundProject\LostFoundProject\lostFoundApplication\.maven-home"

.\mvnw.cmd "-Dmaven.repo.local=E:\bob project\LostFoundProject\LostFoundProject\lostFoundApplication\.m2\repository" spring-boot:run
```

Keep this terminal open. The backend runs on:

```text
http://localhost:9595
```

## Run Frontend

Open a second PowerShell terminal and run:

```powershell
cd "E:\bob project\lostfound-frontend\lostfound-frontend"
npm start
```

The frontend runs on:

```text
http://localhost:3535
```

## Oracle Service Names

If `FREEPDB1` does not work, try one of these backend URLs:

```powershell
$env:DB_URL="jdbc:oracle:thin:@localhost:1521/XEPDB1"
```

```powershell
$env:DB_URL="jdbc:oracle:thin:@localhost:1521/XE"
```

## Git Notes

Do not commit real database passwords. Keep passwords in terminal environment variables only.
