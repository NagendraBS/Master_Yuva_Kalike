package com.backendlearning.ecommerce.payments;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.backendlearning.ecommerce.checkout.CheckoutMessaging;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import(CheckoutMessaging.class)
public class PaymentsApplication {
    public static void main(String[] args) {
        SpringApplication.run(PaymentsApplication.class, args);
    }
}
