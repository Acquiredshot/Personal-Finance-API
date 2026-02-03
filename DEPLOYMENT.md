# CI/CD Checklist

## Pre-Production Checklist

### Security
- [ ] Change default JWT secret in production
- [ ] Configure OAuth2 credentials for production
- [ ] Set up HTTPS/TLS certificates
- [ ] Enable CSRF protection if needed
- [ ] Review CORS allowed origins
- [ ] Set strong database password
- [ ] Enable database SSL connection
- [ ] Review and limit exposed actuator endpoints

### Database
- [ ] Configure production database
- [ ] Set up database backups
- [ ] Review and optimize database indexes
- [ ] Configure connection pooling
- [ ] Set up database monitoring

### Configuration
- [ ] Set environment-specific properties
- [ ] Configure logging levels
- [ ] Set up external configuration (Spring Cloud Config or similar)
- [ ] Configure file upload limits
- [ ] Set appropriate timeouts

### Monitoring & Observability
- [ ] Set up application monitoring (Prometheus, Grafana)
- [ ] Configure log aggregation (ELK, Splunk)
- [ ] Set up health checks
- [ ] Configure alerts
- [ ] Add custom metrics

### Performance
- [ ] Enable caching where appropriate
- [ ] Configure connection pools
- [ ] Set up CDN for static resources
- [ ] Review and optimize queries
- [ ] Configure rate limiting

### Testing
- [ ] Run all unit tests
- [ ] Run integration tests
- [ ] Perform load testing
- [ ] Security scanning
- [ ] Dependency vulnerability scanning

### Documentation
- [ ] Update API documentation
- [ ] Document deployment process
- [ ] Create runbooks for common issues
- [ ] Document environment variables
- [ ] Update README with production details

### Deployment
- [ ] Set up CI/CD pipeline (GitHub Actions, Jenkins, etc.)
- [ ] Configure blue-green or canary deployment
- [ ] Set up rollback procedures
- [ ] Configure auto-scaling
- [ ] Set up load balancer

## Environment Variables for Production

```bash
# Database
SPRING_DATASOURCE_URL=jdbc:postgresql://prod-db:5432/financedb
SPRING_DATASOURCE_USERNAME=prod_user
SPRING_DATASOURCE_PASSWORD=<strong-password>

# JWT
JWT_SECRET=<generate-strong-secret>
JWT_EXPIRATION=3600000
JWT_REFRESH_EXPIRATION=604800000

# OAuth2
GOOGLE_CLIENT_ID=<production-client-id>
GOOGLE_CLIENT_SECRET=<production-secret>
GITHUB_CLIENT_ID=<production-client-id>
GITHUB_CLIENT_SECRET=<production-secret>

# CORS
ALLOWED_ORIGINS=https://yourdomain.com

# Logging
LOGGING_LEVEL_ROOT=INFO
LOGGING_LEVEL_COM_FINANCE=INFO
```

## Deployment Commands

```bash
# Build production JAR
mvn clean package -DskipTests -Pprod

# Run with production profile
java -jar target/personal-finance-api-1.0.0.jar --spring.profiles.active=prod

# Docker build
docker build -t personal-finance-api:1.0.0 .

# Docker run
docker run -d \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host:5432/db \
  personal-finance-api:1.0.0
```
