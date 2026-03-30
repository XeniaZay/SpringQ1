package com.fromPegaToJava.SpringQ1.IoCAndDI.task2;

import java.util.HashMap;
import java.util.Map;

public class ReferenceClient {
    private boolean opened;

    public void open() {
        opened = true;
    }

    public Map<String, String> loadData() {
        if (!opened) {
            throw new IllegalStateException("Client is not opened");
        }
        Map<String, String> data = new HashMap<>();
        data.put("A", "ACTIVE");
        data.put("B", "BLOCKED");
        return data;
    }

    public void close() {
        opened = false;
    }
}
