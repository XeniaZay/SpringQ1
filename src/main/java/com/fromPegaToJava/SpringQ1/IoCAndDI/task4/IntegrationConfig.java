package com.fromPegaToJava.SpringQ1.IoCAndDI.task4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class IntegrationConfig {
    @Bean
    AuthClient authClient() {
        return new AuthClient("secret-token");
    }

    @Bean
    OrdersClient ordersClient(AuthClient authClient) {
        return new OrdersClient(authClient);
    }

    @Bean
    BillingClient billingClient(AuthClient authClient) {
        return new BillingClient(authClient);
    }

}
