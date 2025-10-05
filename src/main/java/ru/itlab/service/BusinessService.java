package ru.itlab.service;

import ru.itlab.model.Request;
import ru.itlab.model.Response;

public interface BusinessService {
    Response process(Request request);
}
