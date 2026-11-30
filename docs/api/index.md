# Automation API

Testrium exposes REST endpoints for automation frameworks like Selenium, RestAssured, Playwright and Cypress, and for CI pipelines such as Jenkins, GitHub Actions and GitLab CI.

The examples use `http://localhost:8080`, the backend's address when you run from source. With Docker, use the address you open Testrium on (e.g. `http://localhost`).

For more examples, see the [Automation API Guide](https://github.com/testrium/testrium/blob/master/AUTOMATION_API_GUIDE.md).

## Authentication

All API calls require a JWT token. Get one by logging in:

```bash
POST /api/auth/login
Content-Type: application/json

{
  "email": "admin@example.com",
  "password": "your-password"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "user": { "id": 1, "email": "admin@example.com", "role": "ADMIN" }
}
```

Use the token in all subsequent requests:
```
Authorization: Bearer <token>
```

---

## Fetch Test Data

Retrieve test data by name and environment — use this in your test setup to avoid hardcoding credentials or config.

```
GET /api/automation/test-data/by-name?projectId={id}&name={name}&environment={env}
```

**Parameters:**

| Parameter | Required | Description |
|---|---|---|
| `projectId` | Yes | Project ID |
| `name` | Yes | Test data name |
| `environment` | No | `DEV`, `QA`, `STAGING`, or `PROD`. If you leave it out, Testrium searches all environments. |

**Example:**
```bash
curl "http://localhost:8080/api/automation/test-data/by-name?projectId=1&name=Login+Credentials&environment=QA" \
  -H "Authorization: Bearer <token>"
```

**Response:**
```json
{
  "id": 1,
  "name": "Login Credentials",
  "description": "QA login for the checkout flow",
  "environment": "QA",
  "dataType": "KEY_VALUE",
  "data": "{\"username\":\"testuser@qa.com\",\"password\":\"Test@123\"}"
}
```

---

## Update Test Execution

Post a test result back to Testrium from your automation framework.

```
PUT /api/test-executions/{id}
Content-Type: application/json

{
  "status": "PASS",
  "actualResult": "Login successful, redirected to dashboard",
  "comments": "Executed by Selenium Grid",
  "executionTimeMinutes": 2,
  "defectReference": "BUG-123"
}
```

All fields are optional. Send only the ones you want to change.

**Status values:** `PASS` · `FAIL` · `BLOCKED` · `SKIPPED` · `NOT_EXECUTED`

---

## Bulk Update Executions

Update multiple test executions in one call. The fields inside `updateRequest` are the same as for a single update.

```
PUT /api/test-executions/bulk-update
Content-Type: application/json

{
  "executionIds": [101, 102, 103],
  "updateRequest": {
    "status": "PASS",
    "comments": "Automated regression run passed"
  }
}
```

The response is the list of updated executions.

---

## Java / RestAssured Example

```java
// Fetch test data
Response response = given()
    .header("Authorization", "Bearer " + token)
    .queryParam("projectId", 1)
    .queryParam("name", "Login Credentials")
    .queryParam("environment", "QA")
    .get("http://localhost:8080/api/automation/test-data/by-name");

String data = response.jsonPath().getString("data");
Map<String, String> credentials = new ObjectMapper().readValue(data, Map.class);

// Post result
given()
    .header("Authorization", "Bearer " + token)
    .contentType(ContentType.JSON)
    .body(Map.of("status", "PASS", "actualResult", "Login successful"))
    .put("http://localhost:8080/api/test-executions/101");
```
