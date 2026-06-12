package com.chatapp;

import java.util.ArrayList;
import java.util.Scanner;

public class ChatApp {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Message> allMessages = new ArrayList<>();
        User currentUser = null;
        Login loginManager = null;
        boolean loggedIn = false;
        
        System.out.println("==========================================");
        System.out.println("     WELCOME TO QUICKCHAT APPLICATION     ");
        System.out.println("==========================================\n");
        
        System.out.println("--- NEW USER REGISTRATION ---\n");
        
        String username;
        do {
            System.out.print("Enter username (must contain underscore, e.g., john_doe): ");
            username = input.nextLine();
            if (!User.checkUserName(username)) {
                System.out.println("ERROR: Username is not correctly formatted.\n");
            }
        } while (!User.checkUserName(username));
        
        String password;
        do {
            System.out.print("Enter password (min 8 chars, 1 capital, 1 digit, 1 special char): ");
            password = input.nextLine();
            if (!User.checkPasswordComplexity(password)) {
                System.out.println("ERROR: Password is not complex enough.\n");
            }
        } while (!User.checkPasswordComplexity(password));
        
        System.out.print("Enter first name: ");
        String firstName = input.nextLine();
        
        System.out.print("Enter last name: ");
        String lastName = input.nextLine();
        
        String phoneNumber;
        do {
            System.out.print("Enter phone number (format: +27XXXXXXXXX): ");
            phoneNumber = input.nextLine();
            String result = User.checkCellPhoneNumber(phoneNumber);
            System.out.println(result);
            if (!result.equals("Cell phone number successfully captured.")) {
                System.out.println("Please try again.\n");
            }
        } while (!User.checkCellPhoneNumber(phoneNumber).equals("Cell phone number successfully captured."));
        
        currentUser = new User(username, password, firstName, lastName, phoneNumber);
        loginManager = new Login(currentUser);
        System.out.println("\n✓ Registration successful!\n");
        
        System.out.println("--- LOGIN TO QUICKCHAT ---\n");
        
        loggedIn = loginManager.authenticate(input);
        
        if (!loggedIn) {
            System.out.println("Too many failed login attempts. Exiting application.");
            System.exit(0);
        }
        
        System.out.print("\nHow many messages would you like to send today? ");
        int maxMessages = input.nextInt();
        input.nextLine();
        System.out.println("You will be able to send up to " + maxMessages + " messages.\n");
        
        boolean running = true;
        StoredMessagesManager storedManager = new StoredMessagesManager();
        
        while (running) {
            System.out.println("=== QUICKCHAT MAIN MENU ===");
            System.out.println("Option 1) Send Messages");
            System.out.println("Option 2) Show recently sent messages");
            System.out.println("Option 3) Quit");
            System.out.println("Option 4) Stored Messages Management");
            System.out.print("Please select an option (1-4): ");
            
            int option = input.nextInt();
            input.nextLine();
            System.out.println();
            
            switch (option) {
                case 1:
                    sendMessagesFeature(input, allMessages, maxMessages);
                    break;
                case 2:
                    System.out.println("╔════════════════════════════════════╗");
                    System.out.println("║  Coming Soon - Feature in Development  ║");
                    System.out.println("╚════════════════════════════════════╝\n");
                    break;
                case 3:
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    running = false;
                    break;
                case 4:
                    storedMessagesMenu(input, storedManager);
                    break;
                default:
                    System.out.println("Invalid option. Please select 1-4.\n");
            }
        }
        
        input.close();
    }
    
    public static void sendMessagesFeature(Scanner input, ArrayList<Message> allMessages, int maxMessages) {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║        SEND MESSAGES FEATURE       ║");
        System.out.println("╚════════════════════════════════════╝\n");
        
        for (int messageCounter = 1; messageCounter <= maxMessages; messageCounter++) {
            System.out.println("──────────────────────────────────────────");
            System.out.println("Message " + messageCounter + " of " + maxMessages);
            System.out.println("──────────────────────────────────────────\n");
            
            String recipient;
            do {
                System.out.print("Enter recipient cell number (+27XXXXXXXXX): ");
                recipient = input.nextLine();
                String result = User.checkCellPhoneNumber(recipient);
                System.out.println(result);
                if (!result.equals("Cell phone number successfully captured.")) {
                    System.out.println("Hint: Format should be +27 followed by 9 digits\n");
                }
            } while (!User.checkCellPhoneNumber(recipient).equals("Cell phone number successfully captured."));
            
            String messageText;
            do {
                System.out.print("Enter your message (max 250 characters): ");
                messageText = input.nextLine();
                String result = Message.validateMessageLength(messageText);
                System.out.println(result);
                if (!result.equals("Message ready to send.")) {
                    System.out.println("Please reduce your message length.\n");
                }
            } while (!Message.validateMessageLength(messageText).equals("Message ready to send."));
            
            Message newMessage = new Message(messageCounter, recipient, messageText);
            
            System.out.println("\n--- MESSAGE DETAILS ---");
            System.out.println("Message ID: " + newMessage.getMessageID());
            System.out.println("Message Hash: " + newMessage.getMessageHash());
            System.out.println("Recipient: " + newMessage.getRecipient());
            System.out.println("Message: " + newMessage.getMessage());
            System.out.println("Message Number: " + newMessage.getNumMessagesSent());
            
            String result = newMessage.sentMessage(input);
            System.out.println("\n✓ " + result);
            
            if (!newMessage.getStatus().equals("disregarded")) {
                allMessages.add(newMessage);
            }
            
            if (newMessage.getStatus().equals("sent")) {
                System.out.println("\n╔════════════════════════════════════╗");
                System.out.println("║     MESSAGE SENT SUCCESSFULLY      ║");
                System.out.println("╚════════════════════════════════════╝");
                System.out.println(newMessage.printMessages());
            } else if (newMessage.getStatus().equals("stored")) {
                System.out.println("\nMessage has been stored for later sending.");
            } else if (newMessage.getStatus().equals("disregarded")) {
                System.out.println("\nMessage has been disregarded/deleted.");
            }
            
            System.out.println("\n");
        }
        
        System.out.println("═══════════════════════════════════════════");
        System.out.println("                 FINAL SUMMARY               ");
        System.out.println("═══════════════════════════════════════════");
        System.out.println("Total number of messages sent: " + Message.returnTotalMessages());
        System.out.println("Total messages stored in system: " + allMessages.size());
        System.out.println("═══════════════════════════════════════════\n");
        
        JSONHandler.storeMessages(allMessages);
        
        System.out.println("--- ALL MESSAGES IN SYSTEM ---");
        if (allMessages.isEmpty()) {
            System.out.println("No messages were sent or stored.");
        } else {
            for (int i = 0; i < allMessages.size(); i++) {
                System.out.println((i + 1) + ". " + allMessages.get(i).printMessages());
            }
        }
        System.out.println();
    }
    
    public static void storedMessagesMenu(Scanner input, StoredMessagesManager manager) {
        boolean backToMain = false;
        
        while (!backToMain) {
            System.out.println("╔═══════════════════════════════════════════╗");
            System.out.println("║        STORED MESSAGES MANAGEMENT        ║");
            System.out.println("╚═══════════════════════════════════════════╝");
            System.out.println("a) Display sender and recipient of all stored messages");
            System.out.println("b) Display the longest stored message");
            System.out.println("c) Search for a message ID");
            System.out.println("d) Search for all messages for a particular recipient");
            System.out.println("e) Delete a message using the message hash");
            System.out.println("f) Display full report of all stored messages");
            System.out.println("g) Back to Main Menu");
            System.out.print("\nSelect an option (a-g): ");
            
            String choice = input.nextLine().toLowerCase();
            System.out.println();
            
            switch (choice) {
                case "a":
                    manager.displaySenderAndRecipient();
                    break;
                case "b":
                    manager.displayLongestMessage();
                    break;
                case "c":
                    System.out.print("Enter Message ID to search: ");
                    String msgId = input.nextLine();
                    manager.searchByMessageID(msgId);
                    break;
                case "d":
                    System.out.print("Enter recipient number: ");
                    String recipient = input.nextLine();
                    manager.searchByRecipient(recipient);
                    break;
                case "e":
                    System.out.print("Enter Message Hash to delete: ");
                    String hash = input.nextLine();
                    manager.deleteByMessageHash(hash);
                    break;
                case "f":
                    manager.displayFullReport();
                    break;
                case "g":
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid option. Please select a-g.\n");
            }
            System.out.println();
        }
    }
}