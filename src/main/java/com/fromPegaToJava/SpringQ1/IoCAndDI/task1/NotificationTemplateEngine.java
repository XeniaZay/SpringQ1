package com.fromPegaToJava.SpringQ1.IoCAndDI.task1;

public class NotificationTemplateEngine {
    public String render(String template, String user) {
        return template.replace("{user}", user);
    }
}
