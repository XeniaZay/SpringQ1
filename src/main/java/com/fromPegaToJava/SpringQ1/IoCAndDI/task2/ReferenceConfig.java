package com.fromPegaToJava.SpringQ1.IoCAndDI.task2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReferenceConfig {
    @Bean
    public ReferenceClient referenceClient(){
        return new ReferenceClient();
    }

    @Bean
    public ReferenceDictionary referenceDictionary(){
        return new ReferenceDictionary(referenceClient());
    }
}
