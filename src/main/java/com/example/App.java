package com.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public boolean login(String username, String password) {
        return "admin".equals(username) && "pass123".equals(password);
    }
}
