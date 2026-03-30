package com.fromPegaToJava.SpringQ1.IoCAndDI.task5;

public class AuditService {
    private final AuditSink sink;

    public AuditService(AuditSink sink) {
        this.sink = sink;
    }

    public void audit(String event) {
        sink.emit(event);
    }
}
