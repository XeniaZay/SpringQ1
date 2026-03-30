package com.fromPegaToJava.SpringQ1.IoCAndDI.task2;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.util.HashMap;
import java.util.Map;

public class ReferenceDictionary {
    private final ReferenceClient client;
    private final Map<String, String> cache = new HashMap<>();

    public ReferenceDictionary(ReferenceClient client) {
        this.client = client;
    }

    public String getStatus(String code) {
        return cache.get(code);
    }

    @PostConstruct
    public void init(){
        client.open();
    }

    @EventListener(ApplicationReadyEvent.class)
    public void warmUp() {
        cache.clear();
        cache.putAll(client.loadData());
    }

    @PreDestroy
    public void shutdown() {
        client.close();
    }
}
