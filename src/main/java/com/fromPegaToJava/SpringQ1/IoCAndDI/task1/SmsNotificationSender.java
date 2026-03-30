package com.fromPegaToJava.SpringQ1.IoCAndDI.task1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("smsSender")
public class SmsNotificationSender implements NotificationSender {
    private final NotificationHttpClient client;

    public SmsNotificationSender(NotificationHttpClient client) {
        this.client = client;
    }

    @Override
    public String send(String user, String message) {
        return client.post("[SMS] " + user + ": " + message);
    }
}
