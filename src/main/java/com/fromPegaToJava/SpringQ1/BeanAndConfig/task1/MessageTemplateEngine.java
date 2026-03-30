package com.fromPegaToJava.SpringQ1.BeanAndConfig.task1;

public class MessageTemplateEngine {
    public String render(String template, String user, String text) {
        return template
                .replace("{user}", user)
                .replace("{text}", text);
    }
}
