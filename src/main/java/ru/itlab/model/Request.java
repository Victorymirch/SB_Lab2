package ru.itlab.model;

import lombok.Data;
import javax.validation.constraints.*;

@Data
public class Request {
    @NotBlank
    @Size(max = 32)
    private String uid;

    @NotBlank
    @Size(max = 32)
    private String operationUid;

    private String systemName; // optional

    @NotBlank
    private String systemTime; // keep as String per spec

    private String source; // optional

    @NotNull
    @Min(1)
    @Max(100000)
    private Integer communicationId;

    private Integer templateId; // optional
    private Integer productCode; // optional
    private Integer smsCode; // optional
}
