package com.fromPegaToJava.SpringQ1.IoCAndDI.task3;

import org.springframework.stereotype.Component;

@Component("creator")
public class CreateRequestHandler implements RequestHandler{
    @Override
    public String handle(String payload) {
        return "created:" + payload;
    }
}
