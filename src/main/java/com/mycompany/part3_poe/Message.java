package com.mycompany.part3_poe;

public class Message {
    
    //Part 1 & 2 State Variables
    private String recipientCell;
    private String messageText;
    private int totalMessagesProcessed = 0;
    
    //START OF PART 3
    private String[] sentMessages;
    private String[] disregardedMessages;
    private String[] storedMessages;
    private String[] messageHashes;
    private String[] messageIds;
    private String[] storedRecipients; //Tracks parallel recipients for storage arrays
    
    //Track count sizes inside arrays manually
    private int sentCount = 0;
    private int disregardCount = 0;
    private int storedCount = 0;
    //END OF PART 3 

    //Constructor to dynamic allocate sizes based on session limit inputs
    public Message(int maxCapacity) {
        this.sentMessages = new String[maxCapacity];
        this.disregardedMessages = new String[maxCapacity];
        this.storedMessages = new String[maxCapacity];
        this.messageHashes = new String[maxCapacity];
        this.messageIds = new String[maxCapacity];
        this.storedRecipients = new String[maxCapacity];
    }

    public String processMessageInput(String cell, String text) {
        if (!cell.startsWith("+27") || cell.length() != 12) {
            return "Cell phone number is incorrectly formatted.";
        }
        if (text.length() > 180) {
            return "Message exceeds 180 characters limit.";
        }
        this.recipientCell = cell;
        this.messageText = text;
        return "Message ready to send.";
    }

    public String SentMessage(int action, String cell, String text) {
        this.recipientCell = cell;
        this.messageText = text;
        totalMessagesProcessed++;
        
        //Match expected unique rules mapping hashes and mock unique strings
        String generatedId = "MSG-" + (1000 + totalMessagesProcessed);
        String generatedHash = Integer.toHexString((cell + text + generatedId).hashCode());

        switch (action) {
            case 1: //Send Message
                sentMessages[sentCount] = text;
                sentCount++;
                return "Message Status: Sent Successfully.";
            case 2: // Disregard Message
                disregardedMessages[disregardCount] = text;
                disregardCount++;
                return "Message Status: Disregarded.";
            case 3: //Store Message
                storedMessages[storedCount] = text;
                storedRecipients[storedCount] = cell;
                messageIds[storedCount] = generatedId;
                messageHashes[storedCount] = generatedHash;
                storedCount++;
                return "Message Status: Stored Successfully.";
            default:
                return "Unknown action code.";
        }
    }

    public void displayMessageDetails() {
        System.out.println("\n--- Current Processing Details ---");
        System.out.println("Recipient: " + recipientCell);
        System.out.println("Message Content: " + messageText);
    }

    public int returnTotalMessagesSent() {
        return totalMessagesProcessed;
    }
    
    public void displaySentMessages() {
        if (sentCount == 0) {
            System.out.println("No sent messages logged in this session.");
            return;
        }
        for (int i = 0; i < sentCount; i++) {
            System.out.println("- " + sentMessages[i]);
        }
    }

    //START OF PART 3 
    
    //Requirement 2a: Display sender & recipient of all stored messages
    public void displaySendersAndRecipients() {
        System.out.println("\n--- Senders and Recipients of Stored Messages ---");
        if (storedCount == 0) {
            System.out.println("No records found.");
            return;
        }
        for (int i = 0; i < storedCount; i++) {
            System.out.println("Record [" + i + "] -> Sender: Current User | Recipient: " + storedRecipients[i]);
        }
    }

    //Requirement 2b: Display the longest stored message
    public String getLongestMessage() {
        if (storedCount == 0) {
            return "No messages currently stored.";
        }
        String longest = storedMessages[0];
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i].length() > longest.length()) {
                longest = storedMessages[i];
            }
        }
        return "Longest Stored Message: \"" + longest + "\"";
    }

    //Requirement 2c: Search for a message ID and display recipient and message
    public String searchByMessageId(String id) {
        for (int i = 0; i < storedCount; i++) {
            if (messageIds[i] != null && messageIds[i].equalsIgnoreCase(id)) {
                return "Found! [ID: " + id + "]\nRecipient: " + storedRecipients[i] + "\nMessage: \"" + storedMessages[i] + "\"";
            }
        }
        return "Message ID '" + id + "' not found.";
    }

    //Requirement 2d: Search for all messages stored for a particular recipient
    public void searchByRecipient(String recipient) {
        System.out.println("\nSearch Results for Recipient: " + recipient);
        boolean found = false;
        for (int i = 0; i < storedCount; i++) {
            if (storedRecipients[i] != null && storedRecipients[i].equals(recipient)) {
                System.out.println("- \"" + storedMessages[i] + "\"");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching messages found for this recipient number.");
        }
    }

    //Requirement 2e: Delete a message using the message hash via array shifts
    public String deleteMessageByHash(String hash) {
        for (int i = 0; i < storedCount; i++) {
            if (messageHashes[i] != null && messageHashes[i].equals(hash)) {
                String deletedMsg = storedMessages[i];
                
                //Shift subsequent elements left to close the blank index gap
                for (int j = i; j < storedCount - 1; j++) {
                    storedMessages[j] = storedMessages[j + 1];
                    storedRecipients[j] = storedRecipients[j + 1];
                    messageIds[j] = messageIds[j + 1];
                    messageHashes[j] = messageHashes[j + 1];
                }
                
                storedMessages[storedCount - 1] = null;
                storedRecipients[storedCount - 1] = null;
                messageIds[storedCount - 1] = null;
                messageHashes[storedCount - 1] = null;
                storedCount--;
                
                return "Message: \"" + deletedMsg + "\" successfully deleted.";
            }
        }
        return "Deletion aborted. Hash sequence not recognized.";
    }

    //Requirement 2f: Display a report that lists full details of all stored messages
    public void displayFullReport() {
        System.out.println("               STORED MESSAGES REPORT                  ");
        if (storedCount == 0) {
            System.out.println("No data points available.");
            return;
        }
        for (int i = 0; i < storedCount; i++) {
            System.out.println("ID: " + messageIds[i]);
            System.out.println("Hash: " + messageHashes[i]);
            System.out.println("Recipient: " + storedRecipients[i]);
            System.out.println("Message: " + storedMessages[i]);
        }
    }
    
    //Array Getters
    public void forceInjectTestData(String text, String recipient, String id, String hash) {
        if (storedCount < storedMessages.length) {
            this.storedMessages[storedCount] = text;
            this.storedRecipients[storedCount] = recipient;
            this.messageIds[storedCount] = id;
            this.messageHashes[storedCount] = hash;
            storedCount++;
        }
    }
    
    public String[] getSentMessagesArray() { return sentMessages; }
    public int getSentCount() { return sentCount; }

    //END OF PART 3
}