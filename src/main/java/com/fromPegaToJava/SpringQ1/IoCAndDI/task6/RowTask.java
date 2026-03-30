package com.fromPegaToJava.SpringQ1.IoCAndDI.task6;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope("prototype")
public class RowTask {
    private final List<String> steps = new ArrayList<>();

    public void addStep(String value) {
        steps.add(value);
    }

    public List<String> steps() {
        return steps;
    }
}
