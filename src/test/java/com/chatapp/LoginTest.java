package com.chatapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {
    private User testUser;
    private Login login;
    
    @Before
    public void setUp() {
        testUser = new User("john_doe", "Password123!", "John", "Doe", "+27838968976");
        login = new Login(testUser);
    }
    
    @Test
    public void testLoginSuccess() {
        boolean result = login.authenticate("john_doe", "Password123!");
        assertTrue(result);
        assertTrue(login.isLoggedIn());
    }
    
    @Test
    public void testLoginFailureWrongPassword() {
        boolean result = login.authenticate("john_doe", "wrongpassword");
        assertFalse(result);
        assertFalse(login.isLoggedIn());
    }
    
    @Test
    public void testLoginFailureWrongUsername() {
        boolean result = login.authenticate("wrong_user", "Password123!");
        assertFalse(result);
        assertFalse(login.isLoggedIn());
    }
    
    @Test
    public void testLoginAttemptsCount() {
        login.authenticate("wrong_user", "wrong_password");
        login.authenticate("wrong_user", "wrong_password");
        assertEquals(2, login.getLoginAttempts());
    }
    
    @Test
    public void testLogout() {
        login.authenticate("john_doe", "Password123!");
        assertTrue(login.isLoggedIn());
        login.logout();
        assertFalse(login.isLoggedIn());
    }
}