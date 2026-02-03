# Security Policy

## ⚠️ IMPORTANT: Configuration Before Deployment

This repository contains example configuration files with **placeholder values** that MUST be changed before deploying to production.

### Required Security Steps Before Deployment

#### 1. Generate a Secure JWT Secret

**Never use the default JWT secret in production!**

Generate a new secret key:

```bash
# Using OpenSSL
openssl rand -base64 64

# Using Node.js
node -e "console.log(require('crypto').randomBytes(64).toString('base64'))"

# Using Python
python -c "import secrets; print(secrets.token_urlsafe(64))"
```

Then set it as an environment variable:

```bash
export JWT_SECRET="your-generated-secret-here"
```

#### 2. Configure OAuth2 Credentials

Replace placeholder OAuth2 credentials in `application.yml`:

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: ${GOOGLE_CLIENT_ID}
            client-secret: ${GOOGLE_CLIENT_SECRET}
          github:
            client-id: ${GITHUB_CLIENT_ID}
            client-secret: ${GITHUB_CLIENT_SECRET}
```

**Never commit real OAuth credentials to Git!**

Get your credentials from:
- Google: https://console.cloud.google.com/apis/credentials
- GitHub: https://github.com/settings/developers

#### 3. Secure Database Credentials

Change the default PostgreSQL password from `postgres` to a strong password:

```bash
export SPRING_DATASOURCE_PASSWORD="your-strong-password-here"
```

#### 4. Environment Variables for Production

Create a `.env` file (already in .gitignore) with:

```bash
# JWT Configuration
JWT_SECRET=your-generated-jwt-secret-minimum-64-characters

# Database Configuration
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/financedb
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=your-strong-database-password

# OAuth2 - Google
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret

# OAuth2 - GitHub
GITHUB_CLIENT_ID=your-github-client-id
GITHUB_CLIENT_SECRET=your-github-client-secret
```

### Security Best Practices

✅ **DO:**
- Use environment variables for all secrets
- Generate unique JWT secrets (minimum 512 bits)
- Use strong database passwords (minimum 20 characters)
- Enable HTTPS in production
- Regularly update dependencies
- Use prepared statements (already implemented with JPA)
- Implement rate limiting (see TODO in code)
- Enable CORS only for trusted domains
- Keep OAuth2 redirect URIs restricted

❌ **DON'T:**
- Commit secrets to Git
- Use default passwords
- Use the same JWT secret across environments
- Expose H2 console in production
- Disable CSRF protection
- Use HTTP in production

### Development vs Production

#### Development (H2 Database)
```bash
export SPRING_PROFILES_ACTIVE=dev
./mvnw spring-boot:run
```
- Uses H2 in-memory database
- No PostgreSQL required
- Auto-creates tables
- JWT secret is okay for local testing

#### Production (PostgreSQL)
```bash
export SPRING_PROFILES_ACTIVE=prod
export JWT_SECRET="your-production-secret"
export SPRING_DATASOURCE_PASSWORD="your-production-password"
java -jar target/personal-finance-api-1.0.0.jar
```
- Requires PostgreSQL
- Must use environment variables
- Enable HTTPS
- Use strong secrets

### Reporting Security Vulnerabilities

If you discover a security vulnerability, please email the maintainers directly instead of opening a public issue.

### Dependencies Security

This project uses:
- **Spring Security 6** - Industry-standard security framework
- **BCrypt** - Secure password hashing
- **JJWT** - Secure JWT implementation
- **PostgreSQL** - Secure database with parameterized queries

⚠️ **iText7 License Notice**: iText7 is licensed under AGPL 3.0. See LICENSE file for details.

### Regular Security Audits

Run security checks:

```bash
# Check for vulnerable dependencies
./mvnw dependency-check:check

# OWASP dependency checker (requires plugin)
./mvnw org.owasp:dependency-check-maven:check
```

### Additional Security Headers

The application includes:
- JWT authentication
- CORS configuration
- CSRF protection
- XSS protection
- Content Security Policy headers

For production deployment, consider adding:
- Rate limiting (e.g., Bucket4j)
- API Gateway (e.g., Spring Cloud Gateway)
- WAF (Web Application Firewall)
- DDoS protection

### License Compliance

See [LICENSE](LICENSE) file for full licensing information, including third-party dependencies.
