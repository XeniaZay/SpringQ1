package com.fromPegaToJava.SpringQ1.IoCAndDI.task1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class UrgentNotificationService {
    private final NotificationSender smsSender;

    public UrgentNotificationService(@Qualifier("smsSender") NotificationSender sender) {
        this.smsSender = sender;
    }

    public String notifyUserUrgently(String user, String message) {
        return smsSender.send(user, "[URGENT] " + message);
    }
}
