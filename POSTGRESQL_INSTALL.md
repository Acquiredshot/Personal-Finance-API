# PostgreSQL Installation Guide for Windows

## Quick Install Steps

### Option 1: Download PostgreSQL Installer (Recommended)

1. **Download PostgreSQL 16**
   - Visit: https://www.postgresql.org/download/windows/
   - Click "Download the installer" from EnterpriseDB
   - Or direct link: https://www.enterprisedb.com/downloads/postgres-postgresql-downloads
   - Choose PostgreSQL 16.x for Windows x86-64

2. **Run the Installer**
   - Double-click the downloaded .exe file
   - Click "Next" through the setup wizard

3. **Installation Settings**
   - Installation Directory: Keep default `C:\Program Files\PostgreSQL\16`
   - Components: Select all (PostgreSQL Server, pgAdmin 4, Stack Builder, Command Line Tools)
   - Data Directory: Keep default `C:\Program Files\PostgreSQL\16\data`
   - **Password**: Set a password (remember this!) - suggestion: `postgres`
   - **Port**: Keep default `5432`
   - Locale: Default locale

4. **Complete Installation**
   - Click "Next" and "Finish"
   - Uncheck "Stack Builder" at the end (not needed)

### Option 2: Using Chocolatey (If you have it installed)

```powershell
choco install postgresql16 -y
```

### Option 3: Using Winget (Windows 11)

```powershell
winget install PostgreSQL.PostgreSQL
```

## After Installation

### 1. Verify Installation

```powershell
# Check if PostgreSQL is running
Get-Service -Name postgresql*

# If not running, start it
Start-Service postgresql-x64-16

# Test connection (password: what you set during installation)
psql -U postgres -h localhost
```

### 2. Create the Finance Database

Open PowerShell or Command Prompt:

```powershell
# Connect to PostgreSQL
psql -U postgres -h localhost

# Enter your password when prompted

# Create database
CREATE DATABASE financedb;

# Verify
\l

# Exit
\q
```

### 3. Alternative - Using pgAdmin 4

1. Open pgAdmin 4 (installed with PostgreSQL)
2. Connect to local server (password: what you set)
3. Right-click "Databases" → Create → Database
4. Name: `financedb`
5. Click Save

## Update Application Configuration

After installing PostgreSQL, update the `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/financedb
    username: postgres
    password: YOUR_PASSWORD_HERE  # Change this!
```

## Troubleshooting

### PostgreSQL not running?

```powershell
# Check services
Get-Service postgresql*

# Start service
Start-Service postgresql-x64-16

# Set to auto-start
Set-Service -Name postgresql-x64-16 -StartupType Automatic
```

### Can't connect?

1. Check if port 5432 is open:
   ```powershell
   Test-NetConnection -ComputerName localhost -Port 5432
   ```

2. Check PostgreSQL is listening:
   ```powershell
   netstat -an | findstr 5432
   ```

### Firewall blocking?

```powershell
# Add firewall rule
New-NetFirewallRule -DisplayName "PostgreSQL" -Direction Inbound -LocalPort 5432 -Protocol TCP -Action Allow
```

## Quick Start Command

After PostgreSQL is installed and database is created:

```powershell
# Set JAVA_HOME and run the application
$env:JAVA_HOME = "E:\Eclipse IDE"
cd 'C:\Users\Cortez\Personal Finance API'
.\mvnw.cmd spring-boot:run
```

## Default Credentials

- **Username**: postgres
- **Password**: [what you set during installation]
- **Host**: localhost
- **Port**: 5432
- **Database**: financedb (create this after installation)
