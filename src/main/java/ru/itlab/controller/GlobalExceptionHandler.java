package ru.itlab.controller;

import ru.itlab.exception.UnsupportedCodeException;
import ru.itlab.model.Response;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .findFirst()
                .orElse("Ошибка валидации");
        return new Response(null, null, OffsetDateTime.now().toString(), "failed",
                "ValidationException", msg);
    }

    @ExceptionHandler(UnsupportedCodeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response handleUnsupported(UnsupportedCodeException ex) {
        return new Response(null, null, OffsetDateTime.now().toString(), "failed",
                "UnsupportedCodeException", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Response handleUnknown(Exception ex) {
        return new Response(null, null, OffsetDateTime.now().toString(), "failed",
                "UnknownException", "Произошла непредвиденная ошибка");
    }
}
