package com.chatapp;

import java.util.Random;
import java.util.Scanner;

public class Message {
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String message;
    private String messageHash;
    private String status;
    private static int totalMessagesSent = 0;
    
    public Message(int numMessagesSent, String recipient, String message) {
        this.numMessagesSent = numMessagesSent;
        this.recipient = recipient;
        this.message = message;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
        this.status = "pending";
    }
    
    private String generateMessageID() {
        Random rand = new Random();
        long messageIDNum = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(messageIDNum);
    }
    
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }
    
    public String checkRecipientCell() {
        if (recipient != null && recipient.matches("^\\+27\\d{9}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    public String createMessageHash() {
        String firstTwoNumbers = messageID.substring(0, 2);
        String hexCount = String.format("%02X", numMessagesSent);
        String[] words = message.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0].toUpperCase() : "";
        String lastWord = words.length > 1 ? words[words.length - 1].toUpperCase() : firstWord;
        return firstTwoNumbers + ":" + hexCount + ":" + firstWord + lastWord;
    }
    
    public String sentMessage(Scanner scanner) {
        System.out.println("\n--- MESSAGE OPTIONS ---");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message (Delete)");
        System.out.println("3) Store Message to send later");
        System.out.print("Choose option (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch(choice) {
            case 1:
                status = "sent";
                totalMessagesSent++;
                return "Message successfully sent";
            case 2:
                status = "disregarded";
                return "Press D to delete the message";
            case 3:
                status = "stored";
                storeMessage();
                return "Message successfully stored";
            default:
                return "Invalid choice.";
        }
    }
    
    public String printMessages() {
        return "Message ID: " + messageID + " | Message Hash: " + messageHash + 
               " | Recipient: " + recipient + " | Message: " + message + " | Status: " + status;
    }
    
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    public void storeMessage() {
        JSONHandler.storeSingleMessage(this);
    }
    
    public static String validateMessageLength(String messageText) {
        if (messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }
    
    public static String checkCellPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && phoneNumber.matches("^\\+27\\d{9}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    public String getMessageID() { return messageID; }
    public int getNumMessagesSent() { return numMessagesSent; }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public String getMessageHash() { return messageHash; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}