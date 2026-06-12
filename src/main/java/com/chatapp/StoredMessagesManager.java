package com.chatapp;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.*;

public class StoredMessagesManager {
    
    private ArrayList<Message> sentMessages;
    private ArrayList<Message> disregardedMessages;
    private ArrayList<Message> storedMessages;
    private ArrayList<String> messageHashes;
    private ArrayList<String> messageIDs;
    
    public StoredMessagesManager() {
        sentMessages = new ArrayList<>();
        disregardedMessages = new ArrayList<>();
        storedMessages = new ArrayList<>();
        messageHashes = new ArrayList<>();
        messageIDs = new ArrayList<>();
        
        loadFromJSON();
    }
    
    public void loadFromJSON() {
        File file = new File("messages.json");
        if (!file.exists()) {
            System.out.println("No existing messages file found. Starting fresh.");
            return;
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            StringBuilder jsonContent = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonContent.append(line);
            }
            reader.close();
            
            JSONArray messageArray = new JSONArray(jsonContent.toString());
            
            for (int i = 0; i < messageArray.length(); i++) {
                JSONObject obj = messageArray.getJSONObject(i);
                String status = obj.getString("status");
                String msgId = obj.getString("messageID");
                int msgCount = obj.getInt("numMessagesSent");
                String recipient = obj.getString("recipient");
                String messageText = obj.getString("message");
                String msgHash = obj.getString("messageHash");
                
                Message msg = new Message(msgCount, recipient, messageText);
                
                if (status.equals("sent")) {
                    sentMessages.add(msg);
                } else if (status.equals("disregarded")) {
                    disregardedMessages.add(msg);
                } else if (status.equals("stored")) {
                    storedMessages.add(msg);
                }
                
                messageHashes.add(msgHash);
                messageIDs.add(msgId);
            }
            
        } catch (IOException e) {
            System.out.println("Error loading from JSON: " + e.getMessage());
        }
    }
    
    public void addMessage(Message msg) {
        if (msg.getStatus().equals("sent")) {
            sentMessages.add(msg);
        } else if (msg.getStatus().equals("disregarded")) {
            disregardedMessages.add(msg);
        } else if (msg.getStatus().equals("stored")) {
            storedMessages.add(msg);
        }
        messageHashes.add(msg.getMessageHash());
        messageIDs.add(msg.getMessageID());
    }
    
    public void displaySenderAndRecipient() {
        System.out.println("=== SENDER AND RECIPIENT OF ALL STORED MESSAGES ===");
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        
        for (int i = 0; i < storedMessages.size(); i++) {
            Message msg = storedMessages.get(i);
            System.out.println((i + 1) + ". Sender: User | Recipient: " + msg.getRecipient());
        }
    }
    
    public void displayLongestMessage() {
        System.out.println("=== LONGEST STORED MESSAGE ===");
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        
        Message longest = storedMessages.get(0);
        for (Message msg : storedMessages) {
            if (msg.getMessage().length() > longest.getMessage().length()) {
                longest = msg;
            }
        }
        
        System.out.println("Longest Message: \"" + longest.getMessage() + "\"");
        System.out.println("Length: " + longest.getMessage().length() + " characters");
        System.out.println("Recipient: " + longest.getRecipient());
        System.out.println("Message Hash: " + longest.getMessageHash());
    }
    
    public void searchByMessageID(String messageID) {
        System.out.println("=== SEARCH RESULTS FOR MESSAGE ID: " + messageID + " ===");
        
        for (Message msg : sentMessages) {
            if (msg.getMessageID().equals(messageID)) {
                System.out.println("Found in SENT messages:");
                System.out.println("Recipient: " + msg.getRecipient());
                System.out.println("Message: \"" + msg.getMessage() + "\"");
                return;
            }
        }
        
        for (Message msg : storedMessages) {
            if (msg.getMessageID().equals(messageID)) {
                System.out.println("Found in STORED messages:");
                System.out.println("Recipient: " + msg.getRecipient());
                System.out.println("Message: \"" + msg.getMessage() + "\"");
                return;
            }
        }
        
        System.out.println("Message ID not found.");
    }
    
    public void searchByRecipient(String recipient) {
        System.out.println("=== MESSAGES FOR RECIPIENT: " + recipient + " ===");
        boolean found = false;
        int count = 1;
        
        for (Message msg : sentMessages) {
            if (msg.getRecipient().equals(recipient)) {
                System.out.println(count + ". [SENT] \"" + msg.getMessage() + "\"");
                found = true;
                count++;
            }
        }
        
        for (Message msg : storedMessages) {
            if (msg.getRecipient().equals(recipient)) {
                System.out.println(count + ". [STORED] \"" + msg.getMessage() + "\"");
                found = true;
                count++;
            }
        }
        
        if (!found) {
            System.out.println("No messages found for recipient: " + recipient);
        }
    }
    
    public void deleteByMessageHash(String messageHash) {
        System.out.println("=== DELETING MESSAGE WITH HASH: " + messageHash + " ===");
        boolean deleted = false;
        String deletedMessage = "";
        
        for (int i = 0; i < sentMessages.size(); i++) {
            if (sentMessages.get(i).getMessageHash().equals(messageHash)) {
                deletedMessage = sentMessages.get(i).getMessage();
                sentMessages.remove(i);
                deleted = true;
                break;
            }
        }
        
        if (!deleted) {
            for (int i = 0; i < storedMessages.size(); i++) {
                if (storedMessages.get(i).getMessageHash().equals(messageHash)) {
                    deletedMessage = storedMessages.get(i).getMessage();
                    storedMessages.remove(i);
                    deleted = true;
                    break;
                }
            }
        }
        
        if (deleted) {
            System.out.println("Message: \"" + deletedMessage + "\" successfully deleted.");
            saveToJSON();
        } else {
            System.out.println("Message hash not found.");
        }
    }
    
    public void displayFullReport() {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    COMPLETE STORED MESSAGES REPORT           ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        
        if (storedMessages.isEmpty()) {
            System.out.println("\nNo stored messages found.\n");
            return;
        }
        
        System.out.println("\nTotal Stored Messages: " + storedMessages.size() + "\n");
        
        for (int i = 0; i < storedMessages.size(); i++) {
            Message msg = storedMessages.get(i);
            System.out.println("────────────────────────────────────────────────────────────");
            System.out.println("STORED MESSAGE #" + (i + 1));
            System.out.println("────────────────────────────────────────────────────────────");
            System.out.println("Message Hash: " + msg.getMessageHash());
            System.out.println("Recipient:    " + msg.getRecipient());
            System.out.println("Message:      \"" + msg.getMessage() + "\"");
            System.out.println("Message ID:   " + msg.getMessageID());
            System.out.println("Status:       " + msg.getStatus());
            System.out.println();
        }
    }
    
    public void saveToJSON() {
        ArrayList<Message> allMessages = new ArrayList<>();
        allMessages.addAll(sentMessages);
        allMessages.addAll(storedMessages);
        allMessages.addAll(disregardedMessages);
        JSONHandler.storeMessages(allMessages);
    }
    
    public ArrayList<Message> getSentMessages() { 
        return sentMessages; 
    }
    
    public ArrayList<Message> getStoredMessages() { 
        return storedMessages; 
    }
    
    public ArrayList<Message> getDisregardedMessages() { 
        return disregardedMessages; 
    }
}