package com.fromPegaToJava.SpringQ1.IoCAndDI.task3;

import org.springframework.stereotype.Component;

@Component("updater")
public class UpdateRequestHandler implements RequestHandler{
    @Override
    public String handle(String payload) {
        return "updated:" + payload;
    }
}
