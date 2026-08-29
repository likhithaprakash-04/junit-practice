package com.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerServiceTest {

    @Test
    public void verifyCustomerRegistration() {
        CustomerService customerService = new CustomerService();

        String result = customerService.registerCustomer(
                "harsh",
                "harsh@example.com"
        );

        assertEquals("Customer Registered successfully", result);
    }

    @AfterEach
    public void cleanup() {
        System.out.println("cleaning up");
    }
}
