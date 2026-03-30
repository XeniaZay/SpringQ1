package com.fromPegaToJava.SpringQ1.IoCAndDI.task1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("emailSender")
@Primary
public class EmailNotificationSender implements NotificationSender {
    private final NotificationHttpClient client;
    private final NotificationTemplateEngine templateEngine;

    public EmailNotificationSender(NotificationHttpClient client, NotificationTemplateEngine templateEngine) {
        this.client = client;
        this.templateEngine = templateEngine;
    }

    @Override
    public String send(String user, String message) {
        return client.post(templateEngine.render("[EMAIL] {user}: " + message, user));
    }
}
