package com.fromPegaToJava.SpringQ1.IoCAndDI.task3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RequestConfig {

    @Bean
    public CreateRequestHandler createRequestHandler(){
        return new CreateRequestHandler();
    }

    @Bean
    public UpdateRequestHandler updateRequestHandler(){
        return new UpdateRequestHandler();
    }
}
