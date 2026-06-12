package com.chatapp;

public class User {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private boolean loggedIn;
    
    public User(String username, String password, String firstName, String lastName, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.loggedIn = false;
    }
    
    public static boolean checkUserName(String username) {
        if (username != null && username.contains("_") && username.length() <= 20) {
            return true;
        } else {
            return false;
        }
    }
    
    public static boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasCapital = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        
        return hasCapital && hasDigit && hasSpecial;
    }
    
    public static String checkCellPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && phoneNumber.matches("^\\+27\\d{9}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        if (username.equals(enteredUsername) && password.equals(enteredPassword)) {
            loggedIn = true;
            return true;
        } else {
            return false;
        }
    }
    
    public String returnFullName() {
        return firstName + " " + lastName;
    }
    
    public boolean isLoggedIn() {
        return loggedIn;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
}