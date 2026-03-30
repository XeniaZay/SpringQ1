package com.fromPegaToJava.SpringQ1.BeanAndConfig.task1;

public class NotificationHttpClient {
    private final String baseUrl;
    private final int timeoutMillis;

    public NotificationHttpClient(String baseUrl, int timeoutMillis) {
        this.baseUrl = baseUrl;
        this.timeoutMillis = timeoutMillis;
    }

    public String post(String payload) {
        return "POST " + baseUrl + " timeout=" + timeoutMillis + " payload=" + payload;
    }
}

