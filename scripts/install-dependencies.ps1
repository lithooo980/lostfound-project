$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
$frontend = Join-Path $root "lostfound-frontend\lostfound-frontend"
$backend = Join-Path $root "LostFoundProject\LostFoundProject\lostFoundApplication"
$mavenHome = Join-Path $backend ".maven-home"
$mavenRepo = Join-Path $backend ".m2\repository"

Write-Host "Installing frontend dependencies..."
Push-Location $frontend
npm install
Pop-Location

Write-Host "Downloading backend Maven dependencies..."
Push-Location $backend
$env:MAVEN_USER_HOME = $mavenHome
.\mvnw.cmd "-Dmaven.repo.local=$mavenRepo" dependency:go-offline
Pop-Location

Write-Host "Dependency installation complete."
