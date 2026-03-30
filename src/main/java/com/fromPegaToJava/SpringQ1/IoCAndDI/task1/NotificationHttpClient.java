package com.fromPegaToJava.SpringQ1.IoCAndDI.task1;

public class NotificationHttpClient {
    private final String baseUrl;

    public NotificationHttpClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String post(String payload) {
        return "POST " + baseUrl + " -> " + payload;
    }
}

