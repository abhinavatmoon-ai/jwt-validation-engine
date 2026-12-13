# JWT Validation Service

A Spring Boot service for validating RS256 JSON Web Tokens (JWTs), publishing public signing keys through JWKS, and revoking tokens in real time.

## Project status

🚧 In development. Features and setup instructions will be updated as the project is built.

## Planned features

- Validate JWTs through a REST API
- Verify RS256 signatures using keys selected by `kid`
- Check required claims, issuer, audience, and token time limits
- Apply configurable clock skew
- Reject revoked tokens using Redis
- Publish public keys at `/.well-known/jwks.json`
- Protect internal endpoints with an API key
- Return consistent validation responses and error codes

## Technology

- Java 21
- Spring Boot 3.4+
- JJWT 0.12.6+
- Redis
- Maven

## Prerequisites

- JDK 21
- Maven
- Redis, for revocation checks

## Getting started

1. Clone the repository.
2. Configure the required environment variables.
3. Start Redis.
4. Run the application:

   ```bash
   ./mvnw spring-boot:run
