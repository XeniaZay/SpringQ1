package com.fromPegaToJava.SpringQ1.IoCAndDI.task1;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationSender sender;

    public NotificationService(NotificationSender sender) {
        this.sender = sender;
    }

    public String notifyUser(String user, String message) {
        return sender.send(user, message);
    }
}