# Contributing to Personal Finance API

Thank you for considering contributing to the Personal Finance API! 

## How to Contribute

### Reporting Bugs

1. Check if the bug has already been reported in Issues
2. If not, create a new issue with:
   - Clear title and description
   - Steps to reproduce
   - Expected vs actual behavior
   - Environment details (OS, Java version, etc.)

### Suggesting Features

1. Check existing issues for similar suggestions
2. Create a new issue with:
   - Clear description of the feature
   - Use cases and benefits
   - Possible implementation approach

### Pull Requests

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Make your changes
4. Write/update tests
5. Ensure all tests pass (`mvn test`)
6. Commit with clear messages (`git commit -m 'Add amazing feature'`)
7. Push to your branch (`git push origin feature/amazing-feature`)
8. Open a Pull Request

### Code Style

- Follow Java naming conventions
- Use meaningful variable and method names
- Add JavaDoc for public methods
- Keep methods small and focused
- Write unit tests for new features
- Maintain test coverage above 80%

### Testing

```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=ExpenseServiceTest

# Generate coverage report
mvn jacoco:report
```

### Commit Messages

- Use present tense ("Add feature" not "Added feature")
- Use imperative mood ("Move cursor to..." not "Moves cursor to...")
- Limit first line to 72 characters
- Reference issues and PRs liberally

Example:
```
Add PDF report generation feature

- Implement PdfReportService
- Add controller endpoint
- Include unit tests
- Update documentation

Closes #123
```

## Development Setup

1. Install Java 21
2. Install PostgreSQL
3. Clone the repository
4. Run `mvn clean install`
5. Start the application with `mvn spring-boot:run`

## Questions?

Feel free to open an issue for any questions or concerns!
