package ru.itlab.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Response {
    private String uid;
    private String operationUid;
    private String systemTime; // response time
    private String code; // "success" | "failed"
    private String errorCode; // "UnsupportedCodeException" | "ValidationException" | "UnknownException"
    private String errorMessage; // RU messages per spec
}
