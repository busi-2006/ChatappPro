/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package chatapppro;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author BUSISIWE
 */
public class MessageTest {
    private Message validMessage;
    private Message invalidMessage;
    public MessageTest() {
        
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
        
    }
    
    

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
   
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        
        // Test valid ID scenario (Expected: true)
        boolean result1 = validMessage.checkMessageID();
        assertTrue(result1);
        
        // Test invalid ID scenario (Expected: false)
        boolean result2 = invalidMessage.checkMessageID();
        assertFalse(result2);
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        
        String expResult = "0821234567";
        String result = validMessage.checkRecipientCell();
        assertEquals(expResult, result);
    }
    /**
     * Test of createMessageHash method, of class Message.
     */
    @Test
    
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        
        String result = validMessage.createMessageHash();
        assertNotNull(result);
        assertTrue(result.startsWith("HASH#"));
    }
    /**
     * Test of sendMessage method, of class Message.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        
        String expResult = "Message Sent Successfully";
        String result = validMessage.sendMessage();
        assertEquals(expResult, result);
    }
    /**
     * Test of commitMessage method, of class Message.
     */
    @Test
   
    public void testCommitMessage() {
        System.out.println("commitMessage");
        
        
        validMessage.commitMessage();
    }
    /**
     * Test of printMessage method, of class Message.
     */
    @Test
   
    public void testPrintMessage() {
        System.out.println("printMessage");
        
        String expResult = "To: 0821234567 | Body: Hello, this is a test chat!";
        String result = validMessage.printMessage();
        assertEquals(expResult, result);
    }

    /**
     * Test of returnTotalMessage method, of class Message.
     */
    @Test
    
public void testReturnTotalMessage() {
        System.out.println("returnTotalMessage");
        int result = Message.returnTotalMessage();
        assertTrue(result >= 2);
    }
}