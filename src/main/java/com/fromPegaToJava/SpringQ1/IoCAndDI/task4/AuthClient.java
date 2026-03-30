package com.fromPegaToJava.SpringQ1.IoCAndDI.task4;

public class AuthClient {
    private final String token;

    public AuthClient(String token) {
        this.token = token;
    }

    public String token() {
        return token;
    }
}
