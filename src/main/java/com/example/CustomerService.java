package com.example;

public class CustomerService {

    public String registerCustomer(String name, String email) {
        if (name == null || email == null) {
            return "Registration failed: Invalid details";
        }
        return "Customer Registered successfully";
    }
}