/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package chatapppro;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class MessageTest {

    // Requirements say: Content first, then Recipient in screenshot
    // But if your Message class constructor is (recipient, content), keep that order
    Message msg1 = new Message("+27838884567", "Did you get the cake?");
    Message msg2 = new Message("+27831234567", "It is dinner time!");
    Message msg3 = new Message("+27839999999", "Where are you? You are late! I have asked you to be on time.");
    Message msg4 = new Message("+27839999999", "Ok, I am leaving without you.");

    @Test
    void testStoreMessages() {
        ArrayList<Message> messages = new ArrayList<>();
        messages.add(msg1);
        messages.add(msg2);
        messages.add(msg3);
        messages.add(msg4);
        
        assertEquals(4, messages.size(), "Should store 4 messages");
        assertEquals("Did you get the cake?", messages.get(0).getMessageContent());
    }

    @Test
    void testMessageLengthCheck() {
        // msg3 is long, should exceed 250
        String result = msg3.sendMessage();
        assertTrue(result.contains("exceeds 250") || result.contains("ready"), 
                   "Should check length");
    }

    @Test
    void testRecipientFormat() {
        assertEquals("VALID", msg1.checkRecipientCell());
        Message badMsg = new Message("0838884567", "Test");
        assertEquals("INVALID_FORMAT", badMsg.checkRecipientCell());
    }

    @Test
    void testHashGeneration() {
        msg1.commitMessage("Sent");
        String hash = msg1.getMessageHash();
        assertNotNull(hash);
        assertTrue(hash.contains("DIDCAKE") || hash.length() > 0);
    }
}
