package com.fromPegaToJava.SpringQ1.IoCAndDI.task5;

public class ConsoleAuditSink implements AuditSink{
    @Override
    public void emit(String event) {
        System.out.println("[AUDIT] " + event);
    }
}
