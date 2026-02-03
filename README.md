# Personal Finance API

⚠️ **IMPORTANT**: This is a work-in-progress educational/portfolio project. See [SECURITY.md](SECURITY.md) and [LICENSE](LICENSE) before using in production.

A comprehensive RESTful API for personal finance management with OAuth2 authentication, expense tracking, automatic categorization using a rule engine, and monthly report generation in PDF/Excel formats.

## 🚨 Important Notices

### Security Notice
**Do not use default configuration values in production!** This repository contains placeholder secrets for development only. See [SECURITY.md](SECURITY.md) for required security steps.

### License Notice (iText7)
This project uses **iText7** (AGPL 3.0 license) for PDF generation. AGPL is a copyleft license that requires:
- ✅ **Open source projects**: Free to use
- ✅ **Educational/personal projects**: Free to use  
- ⚠️ **Commercial closed-source**: Requires commercial license or library replacement

**Options:**
1. Keep iText7 (AGPL) - Your app must be open source under AGPL
2. Replace with **Apache PDFBox** (Apache 2.0) - Permissive license
3. Purchase commercial iText license

See [LICENSE](LICENSE) file for details and alternatives.

## 🚀 Features

- **JWT & OAuth2 Authentication**: Secure authentication with JWT tokens and OAuth2 support (Google, GitHub)
- **Expense Tracking**: Create, read, update, and delete expenses with detailed information
- **Smart Categorization**: Rule-based engine for automatic expense categorization
- **Category Management**: Create custom categories with colors and icons
- **Budget Tracking**: Set and monitor budgets by category
- **Monthly Reports**: Generate comprehensive reports in JSON, PDF, and Excel formats
- **OpenAPI Documentation**: Interactive API documentation with Swagger UI
- **Database Migrations**: Managed with Flyway for version control
- **Spring Security**: Full security implementation with method-level authorization

## 🛠️ Tech Stack

- **Java 21**
- **Spring Boot 3.2.2**
- **Spring Security 6** (JWT & OAuth2)
- **Spring Data JPA** with Hibernate
- **PostgreSQL** database
- **Flyway** for database migrations
- **iText7** for PDF generation
- **Apache POI** for Excel generation
- **Swagger/OpenAPI 3** for API documentation
- **Lombok** for reducing boilerplate
- **MapStruct** for DTO mapping
- **Maven** for dependency management

## 📋 Prerequisites

- Java 21 or higher
- PostgreSQL 14 or higher
- Maven 3.8 or higher
- (Optional) Docker & Docker Compose

## 🏃 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd personal-finance-api
```

### 2. Configure PostgreSQL Database

Create a PostgreSQL database:

```sql
CREATE DATABASE financedb;
```

Update `src/main/resources/application.yml` with your database credentials:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/financedb
    username: your_username
    password: your_password
```

### 3. Configure OAuth2 (Optional)

For OAuth2 authentication, set up OAuth2 clients and update the configuration:

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: YOUR_GOOGLE_CLIENT_ID
            client-secret: YOUR_GOOGLE_CLIENT_SECRET
          github:
            client-id: YOUR_GITHUB_CLIENT_ID
            client-secret: YOUR_GITHUB_CLIENT_SECRET
```

### 4. Run with Maven

```bash
mvn clean install
mvn spring-boot:run
```

### 5. Run with Docker Compose (Alternative)

```bash
docker-compose up -d
```

The API will be available at `http://localhost:8080`

## 📚 API Documentation

Once the application is running, access the Swagger UI at:

```
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON documentation:

```
http://localhost:8080/api-docs
```

## 🔐 Authentication

### Register a New User

```bash
POST /api/v1/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

### Login

```bash
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}
```

Response includes `accessToken` which should be included in subsequent requests:

```
Authorization: Bearer <accessToken>
```

## 📊 API Endpoints

### Authentication
- `POST /api/v1/auth/register` - Register new user
- `POST /api/v1/auth/login` - Login user

### Expenses
- `POST /api/v1/expenses` - Create expense
- `GET /api/v1/expenses` - Get all expenses (paginated)
- `GET /api/v1/expenses/{id}` - Get expense by ID
- `GET /api/v1/expenses/date-range` - Get expenses by date range
- `PUT /api/v1/expenses/{id}` - Update expense
- `DELETE /api/v1/expenses/{id}` - Delete expense

### Categories
- `POST /api/v1/categories` - Create category
- `GET /api/v1/categories` - Get all categories
- `GET /api/v1/categories/{id}` - Get category by ID
- `PUT /api/v1/categories/{id}` - Update category
- `DELETE /api/v1/categories/{id}` - Delete category

### Reports
- `GET /api/v1/reports/monthly?month=2026-02` - Get monthly report (JSON)
- `GET /api/v1/reports/monthly/pdf?month=2026-02` - Download PDF report
- `GET /api/v1/reports/monthly/excel?month=2026-02` - Download Excel report

## 💡 Rule Engine

The application includes a rule engine for automatic expense categorization. Rules can be defined based on:

- `DESCRIPTION_CONTAINS` - Check if description contains a keyword
- `DESCRIPTION_MATCHES` - Match description against regex pattern
- `AMOUNT_GREATER_THAN` - Check if amount is greater than threshold
- `AMOUNT_LESS_THAN` - Check if amount is less than threshold
- `AMOUNT_EQUALS` - Check if amount equals specific value

Rules are evaluated in priority order (higher priority first).

## 🗄️ Database Schema

The application uses Flyway for database migrations. Schema includes:

- `users` - User accounts
- `categories` - Expense categories
- `expenses` - Expense records
- `category_rules` - Categorization rules
- `budgets` - Budget tracking

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

## 📦 Building for Production

Build the production JAR:

```bash
mvn clean package -DskipTests
```

Run the JAR:

```bash
java -jar target/personal-finance-api-1.0.0.jar
```

## 🌟 Demo Credentials

A demo user is seeded in the database:

- **Email**: demo@example.com
- **Password**: password123

## 🔒 Security Features

- Password encryption with BCrypt
- JWT token-based authentication
- OAuth2 social login support
- CORS configuration
- Method-level security
- Request validation
- Global exception handling

## 📝 Environment Variables

Key environment variables you can override:

```bash
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/financedb
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
JWT_SECRET=your-secret-key
JWT_ISSUER_URI=http://localhost:8080
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret
GITHUB_CLIENT_ID=your-github-client-id
GITHUB_CLIENT_SECRET=your-github-client-secret
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

See [CONTRIBUTING.md](CONTRIBUTING.md) for detailed guidelines.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

**IMPORTANT**: This project includes iText7 which is licensed under AGPL 3.0. See the LICENSE file for important information about commercial use and alternatives.

## 🔒 Security

Please read [SECURITY.md](SECURITY.md) before deploying this application. It contains critical security information about:
- Changing default JWT secrets
- Securing OAuth2 credentials  
- Database password requirements
- Production deployment best practices

## ⚖️ Legal Compliance

### Third-Party Dependencies
This project uses the following open-source libraries:
- **Spring Boot** - Apache 2.0
- **Spring Security** - Apache 2.0
- **PostgreSQL Driver** - BSD
- **JJWT** - Apache 2.0
- **iText7** - AGPL 3.0 ⚠️ (see LICENSE for details)
- **Apache POI** - Apache 2.0
- **H2 Database** - MPL 2.0 / EPL
- **Lombok** - MIT
- **MapStruct** - Apache 2.0

### Disclaimer
This software is provided "as is" without warranty of any kind. The authors are not responsible for any damages or liabilities arising from its use. This is an educational/portfolio project not intended for production use without proper security hardening.

## 👨‍💻 Author

Built with ❤️ as a Real-World Project Showcase

## 🐛 Issues

Report bugs and issues on the GitHub issue tracker. For security vulnerabilities, please email privately instead of opening a public issue.
