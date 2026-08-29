package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AppTest {
    @Test
    public void testValidLogin() {
        App ap = new App();
        assertTrue(ap.login("admin", "pass123"));
    }
    
    @Test
    public void testInvalidPassword() {
        App ap = new App();
        assertFalse(ap.login("admin", "wrong"));
    }

    @Test
    public void testInvalidUsername() {
        App ap = new App();
        assertFalse(ap.login("wrong", "pass123"));
    }

    @Test
    public void testInvalidUsernameAndPassword() {
        App ap = new App();
        assertFalse(ap.login("wrong", "wrong"));
    }
}