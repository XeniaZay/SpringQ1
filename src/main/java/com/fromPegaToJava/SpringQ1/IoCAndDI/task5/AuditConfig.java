package com.fromPegaToJava.SpringQ1.IoCAndDI.task5;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@AutoConfiguration
@ConditionalOnProperty(name = "audit.enabled", havingValue = "true")
public class AuditConfig {

    @Bean
    @ConditionalOnMissingBean
    public AuditSink auditSink(){
        return new ConsoleAuditSink();
    }

    @Bean
    @ConditionalOnBean(AuditSink.class)
    @ConditionalOnMissingBean
    AuditService auditService(AuditSink auditSink){
        return new AuditService(auditSink);
    }
}
