# AI Java Developer Toolkit

An open-source Spring Boot service that uses Anthropic's Claude API to review Java source code and provide actionable engineering feedback.

**Status:** Initial MVP. AI findings are advisory and must be reviewed by a developer.

## Features
- REST API for AI-assisted Java code review
- Feedback on correctness, security, performance, and maintainability
- Optional review instructions
- Request validation and structured API errors
- Web-layer tests and GitHub Actions Maven CI

## Stack
Java 17 · Spring Boot 3.4 · Maven · Anthropic Messages API · JUnit 5 · Mockito

## Prerequisites
- JDK 17+
- Maven 3.9+
- Anthropic API key with API access

## Run locally
Set credentials as environment variables (never commit real keys):
```bash
export ANTHROPIC_API_KEY="your-key"
export ANTHROPIC_MODEL="claude-sonnet-4-20250514"
mvn clean verify
mvn spring-boot:run
```
The application starts at http://localhost:8080.

## API
`POST /api/v1/code-review`

Request:
```json
{
  "sourceCode": "public class Calculator { public int divide(int a, int b) { return a / b; } }",
  "instructions": "Focus on correctness, edge cases, and maintainability."
}
```
Response:
```json
{
  "review": "Review findings...",
  "model": "claude-sonnet-4-20250514",
  "status": "completed"
}
```

Try with curl:
```bash
curl -X POST http://localhost:8080/api/v1/code-review \
  -H "Content-Type: application/json" \
  -d '{"sourceCode":"class Demo { void run() {} }","instructions":"Review this code"}'
```

## Configuration
| Variable | Purpose | Default |
|---|---|---|
| `ANTHROPIC_API_KEY` | Anthropic API key | unset |
| `ANTHROPIC_MODEL` | Model identifier | `claude-sonnet-4-20250514` |
| `SERVER_PORT` | HTTP port | `8080` |

Check Anthropic's current API documentation and model availability before running. Never commit credentials.

## Security
- Do not submit confidential or personal source code without authorization.
- AI findings are not a substitute for static analysis, security scanning, or human review.
- Add authentication, rate limiting, request-size controls, and audit logging before public deployment.

## Roadmap
- [x] Spring Boot REST API and Claude integration
- [x] Validation, error handling, basic controller tests
- [ ] Unit test generation
- [ ] Exception analysis
- [ ] Code explanation
- [ ] RAG documentation assistant
- [ ] MCP integration

## Contributing
See [CONTRIBUTING.md](CONTRIBUTING.md).

## License
MIT. See [LICENSE](LICENSE).
