package com.chatapp;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

public class MessageTest {
    private Message message;
    private StoredMessagesManager manager;
    
    @Before
    public void setUp() {
        message = new Message(1, "+27838968976", "Hi Keegan, did you receive the payment?");
        manager = new StoredMessagesManager();
        
        Message testMsg1 = new Message(1, "+27834557896", "Did you get the cake?");
        testMsg1.setStatus("sent");
        
        Message testMsg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.");
        testMsg2.setStatus("stored");
        
        Message testMsg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");
        testMsg3.setStatus("disregarded");
        
        Message testMsg4 = new Message(4, "0838884567", "It is dinner time !");
        testMsg4.setStatus("sent");
        
        Message testMsg5 = new Message(5, "+27838884567", "Ok, I am leaving without you.");
        testMsg5.setStatus("stored");
        
        manager.addMessage(testMsg1);
        manager.addMessage(testMsg2);
        manager.addMessage(testMsg3);
        manager.addMessage(testMsg4);
        manager.addMessage(testMsg5);
    }
    
    @Test
    public void testSentMessagesArrayPopulated() {
        ArrayList<Message> sentMessages = manager.getSentMessages();
        boolean hasCakeMessage = false;
        boolean hasDinnerMessage = false;
        
        for (Message msg : sentMessages) {
            if (msg.getMessage().equals("Did you get the cake?")) {
                hasCakeMessage = true;
            }
            if (msg.getMessage().equals("It is dinner time !")) {
                hasDinnerMessage = true;
            }
        }
        
        assertTrue(hasCakeMessage);
        assertTrue(hasDinnerMessage);
    }
    
    @Test
    public void testDisplayLongestMessage() {
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        
        Message longest = manager.getStoredMessages().get(0);
        for (Message msg : manager.getStoredMessages()) {
            if (msg.getMessage().length() > longest.getMessage().length()) {
                longest = msg;
            }
        }
        assertEquals(expectedLongest, longest.getMessage());
    }
    
    @Test
    public void testSearchByMessageID() {
        Message testMsg = new Message(4, "0838884567", "It is dinner time !");
        assertNotNull(testMsg.getMessageID());
        assertEquals(10, testMsg.getMessageID().length());
    }
    
    @Test
    public void testSearchByRecipient() {
        String targetRecipient = "+27838884567";
        ArrayList<String> foundMessages = new ArrayList<>();
        
        for (Message msg : manager.getStoredMessages()) {
            if (msg.getRecipient().equals(targetRecipient)) {
                foundMessages.add(msg.getMessage());
            }
        }
        assertTrue(foundMessages.size() >= 1);
    }
    
    @Test
    public void testMessageHashFormat() {
        Message testMsg = new Message(1, "+27838968976", "HI TONIGHT");
        String hash = testMsg.getMessageHash();
        assertTrue(hash.matches("\\d{2}:[A-F0-9]{2}:[A-Z]+"));
    }
    
    @Test
    public void testMessageLengthSuccess() {
        String shortMessage = "This is a short test message";
        String result = Message.validateMessageLength(shortMessage);
        assertEquals("Message ready to send.", result);
    }
    
    @Test
    public void testMessageLengthFailure() {
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longMessage.append("A");
        }
        String result = Message.validateMessageLength(longMessage.toString());
        assertEquals("Message exceeds 250 characters by 10; please reduce the size.", result);
    }
    
    @Test
    public void testRecipientNumberSuccess() {
        String result = User.checkCellPhoneNumber("+27838968976");
        assertEquals("Cell phone number successfully captured.", result);
    }
    
    @Test
    public void testRecipientNumberFailure() {
        String result = User.checkCellPhoneNumber("08575975889");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }
}