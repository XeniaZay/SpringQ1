package com.fromPegaToJava.SpringQ1.IoCAndDI.task4;

public class OrdersClient {
    private final AuthClient authClient;

    public OrdersClient(AuthClient authClient) {
        this.authClient = authClient;
    }

    public String call() {
        return "orders by " + authClient.token();
    }
}
