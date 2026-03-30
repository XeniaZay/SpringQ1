package com.fromPegaToJava.SpringQ1.IoCAndDI.task3;

import java.util.Map;

public class RequestProcessingService {
    private final Map<String, RequestHandler> requestHandlers;

    public RequestProcessingService(Map<String, RequestHandler> requestHandlers){
        this.requestHandlers = requestHandlers;
    }

    public String process(String operation, String payload) {
        RequestHandler handler = requestHandlers.get(operation);
        if (handler == null) {
            throw new UnsupportedOperationException(
                    "error: unknown operation: '" + operation + "'. Available: " + requestHandlers.keySet()
            );
        }
        return handler.handle(payload);
    }
}
