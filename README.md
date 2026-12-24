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
## API Tests (Postman)

Test file: `postman/user-registration-tests.postman_collection.json`

1. Start the app: `.\mvnw.cmd spring-boot:run`
2. In Postman, import the file and click **Run**.

Or run it from a second terminal with Newman:

```
npx newman run postman/user-registration-tests.postman_collection.json
```