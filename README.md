# Lab 2: Simple REST Service

- Spring Boot: 2.7.16
- Java: 17
- Port: 8082

## Run
```bash
mvn spring-boot:run
```

## Endpoint
POST `http://localhost:8082/api/process`

### Request (valid example)
```json
{
  "uid": "1",
  "operationUid": "op-1",
  "systemName": "WEB",
  "systemTime": "2025-10-05T12:00:00+03:00",
  "source": "site",
  "communicationId": 100,
  "templateId": 8,
  "productCode": 1500,
  "smsCode": 10
}
```

### Responses
- **Success**: `code = "success"`
- **Validation error**: `code = "failed"`, `errorCode = "ValidationException"`
- **Unsupported uid=123**: `code = "failed"`, `errorCode = "UnsupportedCodeException"`
