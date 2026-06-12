package com.chatapp;

import java.util.Scanner;

public class Login {
    private User user;
    private boolean isLoggedIn;
    private int loginAttempts;
    private static final int MAX_ATTEMPTS = 3;
    
    public Login() {
        this.isLoggedIn = false;
        this.loginAttempts = 0;
    }
    
    public Login(User user) {
        this.user = user;
        this.isLoggedIn = false;
        this.loginAttempts = 0;
    }
    
    public boolean authenticate(Scanner scanner) {
        while (!isLoggedIn && loginAttempts < MAX_ATTEMPTS) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            
            if (user.loginUser(username, password)) {
                isLoggedIn = true;
                System.out.println("\n✓ Login successful!");
                System.out.println("Welcome back, " + user.returnFullName() + "!");
                return true;
            } else {
                loginAttempts++;
                System.out.println("Invalid credentials. Attempts remaining: " + (MAX_ATTEMPTS - loginAttempts));
            }
        }
        
        if (loginAttempts >= MAX_ATTEMPTS) {
            System.out.println("Too many failed login attempts. Access denied.");
        }
        return false;
    }
    
    public boolean authenticate(String username, String password) {
        if (user.loginUser(username, password)) {
            isLoggedIn = true;
            return true;
        }
        loginAttempts++;
        return false;
    }
    
    public boolean isLoggedIn() {
        return isLoggedIn;
    }
    
    public void logout() {
        isLoggedIn = false;
        System.out.println("You have been logged out successfully.");
    }
    
    public int getLoginAttempts() {
        return loginAttempts;
    }
    
    public void resetLoginAttempts() {
        loginAttempts = 0;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
}