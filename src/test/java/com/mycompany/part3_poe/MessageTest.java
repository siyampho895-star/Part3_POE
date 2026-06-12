package com.mycompany.part3_poe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {
    
    private Message msgSystem;

    @BeforeEach
    public void setUp() {
        // Instantiate using standard test bounds capacity of 5 rows
        msgSystem = new Message(5);
    }

    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {
        msgSystem.SentMessage(1, "+27834557896", "Did you get the cake?");
        msgSystem.SentMessage(1, "0838884567", "It is dinner time !");
        
        assertEquals(2, msgSystem.getSentCount());
        assertEquals("Did you get the cake?", msgSystem.getSentMessagesArray()[0]);
        assertEquals("It is dinner time !", msgSystem.getSentMessagesArray()[1]);
    }

    @Test
    public void testDisplayLongestMessage() {
        msgSystem.forceInjectTestData("Did you get the cake?", "+27834557896", "MSG-1001", "hash1");
        msgSystem.forceInjectTestData("Where are you? You are late! I have asked you to be on time.", "+27838884567", "MSG-1002", "hash2");
        
        String longestResult = msgSystem.getLongestMessage();
        assertTrue(longestResult.contains("Where are you? You are late! I have asked you to be on time."));
    }

    @Test
    public void testSearchByMessageId() {
        msgSystem.forceInjectTestData("It is dinner time !", "0838884567", "MSG-1004", "hash4");
        
        String searchResult = msgSystem.searchByMessageId("MSG-1004");
        assertTrue(searchResult.contains("It is dinner time !"));
        assertTrue(searchResult.contains("0838884567"));
    }

    @Test
    public void testDeleteMessageByHash() {
        msgSystem.forceInjectTestData("Where are you? You are late! I have asked you to be on time.", "+27838884567", "MSG-1002", "hashXYZ");
        
        String deletionReport = msgSystem.deleteMessageByHash("hashXYZ");
        assertEquals("Message: \"Where are you? You are late! I have asked you to be on time.\" successfully deleted.", deletionReport);
    }
}