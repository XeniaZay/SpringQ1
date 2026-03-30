package com.fromPegaToJava.SpringQ1.IoCAndDI.task5;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

    @Bean
    AuditSink customAuditSink() {
        return event -> System.out.println("[CUSTOM-AUDIT] " + event);
    }
}
