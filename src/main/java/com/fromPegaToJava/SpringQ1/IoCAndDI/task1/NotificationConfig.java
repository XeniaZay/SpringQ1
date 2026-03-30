package com.fromPegaToJava.SpringQ1.IoCAndDI.task1;

import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationConfig {

    @Bean
    public NotificationHttpClient httpClient(){
        return new NotificationHttpClient("baseUrl");
    }

    @Bean
    public NotificationTemplateEngine templateEngine(){
        return new NotificationTemplateEngine();
    }

}
