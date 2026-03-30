package com.fromPegaToJava.SpringQ1.IoCAndDI.task4;

import org.springframework.stereotype.Service;

@Service
public class ApiService {
    private final OrdersClient ordersClient;
    private final BillingClient billingClient;

    public ApiService(OrdersClient ordersClient, BillingClient billingClient){
        this.ordersClient = ordersClient;
        this.billingClient = billingClient;
    }

    public String callOrdersClient(){
        return ordersClient.call();
    }

    public String callBillingClient(){
        return billingClient.call();
    }

    public String callAll() {
        return ordersClient.call() + " | " + billingClient.call();
    }

}
