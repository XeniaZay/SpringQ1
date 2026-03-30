package com.fromPegaToJava.SpringQ1.IoCAndDI.task3;

import org.springframework.stereotype.Component;

@Component("deleter")
public class DeleteRequestHandler implements RequestHandler{
    @Override
    public String handle(String payload){
        return "deleted:" + payload;
    }

}
