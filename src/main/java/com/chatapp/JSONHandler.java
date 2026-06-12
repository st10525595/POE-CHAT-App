package com.chatapp;

import java.io.*;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public class JSONHandler {
    private static final String JSON_FILE = "messages.json";
    
    public static void storeMessages(ArrayList<Message> messages) {
        try {
            JSONArray messageArray = new JSONArray();
            
            for (Message msg : messages) {
                JSONObject messageObject = new JSONObject();
                messageObject.put("messageID", msg.getMessageID());
                messageObject.put("numMessagesSent", msg.getNumMessagesSent());
                messageObject.put("recipient", msg.getRecipient());
                messageObject.put("message", msg.getMessage());
                messageObject.put("messageHash", msg.getMessageHash());
                messageObject.put("status", msg.getStatus());
                messageObject.put("timestamp", System.currentTimeMillis());
                messageArray.put(messageObject);
            }
            
            FileWriter fileWriter = new FileWriter(JSON_FILE);
            fileWriter.write(messageArray.toString(4));
            fileWriter.close();
            
            System.out.println("✓ " + messages.size() + " messages successfully stored in " + JSON_FILE);
            
        } catch (IOException e) {
            System.out.println("Error storing messages: " + e.getMessage());
        }
    }
    
    public static void storeSingleMessage(Message message) {
        ArrayList<Message> allMessages = loadMessagesFromJSON();
        allMessages.add(message);
        storeMessages(allMessages);
    }
    
    public static ArrayList<Message> loadMessagesFromJSON() {
        ArrayList<Message> messages = new ArrayList<>();
        File file = new File(JSON_FILE);
        
        if (!file.exists()) {
            return messages;
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(JSON_FILE));
            StringBuilder jsonContent = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                jsonContent.append(line);
            }
            reader.close();
            
            JSONArray messageArray = new JSONArray(jsonContent.toString());
            
            for (int i = 0; i < messageArray.length(); i++) {
                JSONObject obj = messageArray.getJSONObject(i);
                Message msg = new Message(
                    obj.getInt("numMessagesSent"),
                    obj.getString("recipient"),
                    obj.getString("message")
                );
                messages.add(msg);
            }
            
        } catch (IOException e) {
            System.out.println("Error loading messages: " + e.getMessage());
        }
        
        return messages;
    }
}