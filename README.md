# User Registration API

Spring Boot API that validates registration data and returns JSON error messages.

## Run
`.\mvnw.cmd spring-boot:run`

## Endpoint
`POST /users`

```json
{ "email": "test@example.com", "password": "secret123" }
```

| Status | When |
|---|---|
| 201 | Valid data |
| 400 | Invalid email, password not 8-64 characters, missing fields or bad JSON |

This is a validation demo: users are not saved.
