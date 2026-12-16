# AlgoForge API

AlgoForge is a Spring Boot REST API for registering users and signing in with an email address and password. It stores accounts in MySQL, hashes passwords with BCrypt, and issues a JWT after successful sign-in.

## Run locally

1. Install JDK 21 and start MySQL. Create a database named `algoforge` and give your application user permission to create and update tables in it. Hibernate updates the schema on startup.
2. Create a file named `.env` in the project root and fill in the connection settings below. Generate a signing secret with `openssl rand -hex 32` and paste its output as the value of `JWT_SECRET`.

   ```properties
   DB_URL=jdbc:mysql://localhost:3306/algoforge
   DB_USERNAME=your_mysql_user
   DB_PASSWORD=your_mysql_password
   JWT_SECRET=replace_with_generated_secret
   ```

3. Start the API from the project root with the included Maven wrapper.

   ```sh
   ./mvnw spring-boot:run
   ```

The server listens on port 8080 by default. Explore the endpoints in [Swagger UI](http://localhost:8080/swagger-ui/index.html) or download the [OpenAPI specification](http://localhost:8080/v3/api-docs).

## Register and sign in

Register a local test account. The email and username must each be unique. Omitting `username` uses the email address as the username.

```sh
curl -i http://localhost:8080/users/register \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Ada","lastName":"Lovelace","username":"ada","email":"ada@example.com","password":"local-demo-password"}'
```

Registration returns `201 Created` with an empty body. Sign in with the same email and password to receive a token.

```sh
curl http://localhost:8080/users/signin \
  -H 'Content-Type: application/json' \
  -d '{"email":"ada@example.com","password":"local-demo-password"}'
```

A successful response contains the token in the `jwt` field.

```json
{"jwt":"<signed-token>","message":"Successful authentication!"}
```

Use the token in the `Authorization: Bearer <signed-token>` header for authenticated requests. The default token lifetime is two hours.

## Run tests

The Spring Boot context test connects to the configured database. Point `DB_URL` at a dedicated MySQL test database before running the suite, since startup can update its schema.

```sh
./mvnw test
```
