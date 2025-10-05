package ru.itlab.controller;

import ru.itlab.exception.UnsupportedCodeException;
import ru.itlab.model.Request;
import ru.itlab.model.Response;
import ru.itlab.service.BusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Validated
public class MyController {
    private final BusinessService service;

    @PostMapping(path = "/process", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Response process(@Valid @RequestBody Request request) {
        return service.process(request);
    }
}
