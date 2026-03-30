package com.fromPegaToJava.SpringQ1.IoCAndDI.task4;

public class BillingClient {
    private final AuthClient authClient;

    public BillingClient(AuthClient authClient) {
        this.authClient = authClient;
    }

    public String call() {
        return "billing by " + authClient.token();
    }
}
