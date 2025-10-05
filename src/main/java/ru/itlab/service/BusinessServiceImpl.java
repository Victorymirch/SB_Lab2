package ru.itlab.service;

import ru.itlab.exception.UnsupportedCodeException;
import ru.itlab.model.Request;
import ru.itlab.model.Response;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class BusinessServiceImpl implements BusinessService {
    @Override
    public Response process(Request request) {
        // Special case: uid == "123" -> custom exception
        if ("123".equals(request.getUid())) {
            throw new UnsupportedCodeException("Не поддерживаемая ошибка");
        }

        // Build success response
        String now = OffsetDateTime.now().toString();
        return new Response(
                request.getUid(),
                request.getOperationUid(),
                now,
                "success",
                null,
                null
        );
    }
}
