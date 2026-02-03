# Personal Finance API - Quick Start Guide

## 🚀 Quick Start (3 Steps)

### Option 1: Docker Compose (Recommended)

```bash
# 1. Start the application
docker-compose up -d

# 2. Wait for services to be ready (about 30 seconds)
docker-compose logs -f app

# 3. Access the API
# Swagger UI: http://localhost:8080/swagger-ui.html
# API: http://localhost:8080/api/v1
```

### Option 2: Local Development

```bash
# 1. Ensure PostgreSQL is running
# 2. Create database
createdb financedb

# 3. Run the application
mvn spring-boot:run
```

## 📝 Testing the API

### 1. Register a New User

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123"
  }'
```

### 2. Login

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

Copy the `accessToken` from the response.

### 3. Create an Expense

```bash
curl -X POST http://localhost:8080/api/v1/expenses \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN" \
  -d '{
    "description": "Lunch at Italian restaurant",
    "amount": 45.50,
    "date": "2026-02-02",
    "paymentMethod": "CREDIT_CARD",
    "notes": "Team lunch"
  }'
```

### 4. Get All Expenses

```bash
curl -X GET "http://localhost:8080/api/v1/expenses?page=0&size=10" \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN"
```

### 5. Generate Monthly Report

```bash
# JSON Report
curl -X GET "http://localhost:8080/api/v1/reports/monthly?month=2026-02" \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN"

# PDF Report
curl -X GET "http://localhost:8080/api/v1/reports/monthly/pdf?month=2026-02" \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN" \
  --output report.pdf

# Excel Report
curl -X GET "http://localhost:8080/api/v1/reports/monthly/excel?month=2026-02" \
  -H "Authorization: Bearer YOUR_ACCESS_TOKEN" \
  --output report.xlsx
```

## 🎯 Using Demo Account

A demo account is pre-seeded:

**Email:** demo@example.com  
**Password:** password123

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "demo@example.com",
    "password": "password123"
  }'
```

## 📊 Key Features to Test

1. **Auto-Categorization**: Create an expense with "restaurant" in the description - it will auto-categorize as "Food & Dining"

2. **Date Range Query**: Get expenses for a specific period
   ```bash
   curl -X GET "http://localhost:8080/api/v1/expenses/date-range?startDate=2026-02-01&endDate=2026-02-28" \
     -H "Authorization: Bearer YOUR_ACCESS_TOKEN"
   ```

3. **Category Management**: Create custom categories with rules

4. **Budget Tracking**: Set budgets and track spending

## 🔧 Troubleshooting

### Database Connection Issues
```bash
# Check if PostgreSQL is running
docker-compose ps

# View logs
docker-compose logs postgres
```

### Application Not Starting
```bash
# Check application logs
docker-compose logs app

# Restart services
docker-compose restart
```

### Port Already in Use
```bash
# Change the port in docker-compose.yml
ports:
  - "8081:8080"  # Use 8081 instead of 8080
```

## 📱 Swagger UI

Access interactive API documentation:
http://localhost:8080/swagger-ui.html

Use the "Authorize" button to add your JWT token.

## 🛑 Stopping the Application

```bash
# Stop services
docker-compose down

# Stop and remove volumes (clean slate)
docker-compose down -v
```

## 📈 What Makes This Project Special?

✅ **Production-Ready**: Full Spring Security with JWT & OAuth2  
✅ **Clean Architecture**: Service layer, DTOs, proper exception handling  
✅ **Smart Features**: Rule engine for auto-categorization  
✅ **Business Value**: PDF/Excel report generation  
✅ **Documentation**: OpenAPI/Swagger integration  
✅ **Database Management**: Flyway migrations  
✅ **Testing**: Unit tests included  
✅ **Deployment Ready**: Docker & Docker Compose  

This isn't just CRUD - it's a complete, production-ready financial management system! 🚀
