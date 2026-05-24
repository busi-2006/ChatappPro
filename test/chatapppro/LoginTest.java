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
public class LoginTest {
    
    public LoginTest() {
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
     * Test of isValidUsername method, of class Login.
     */
    @Test
    
    public void testIsValidUsername() {
        System.out.println("isValidUsername");
        Login instance = new Login(); // default username is "bu_si" (valid)
        boolean expResult = true; 
        boolean result = instance.isValidUsername();
        assertEquals(expResult, result);
    }

    /**
     * Test of isStrongPassword method, of class Login.
     */
    @Test
    
    public void testIsStrongPassword() {
        System.out.println("isStrongPassword");
        Login instance = new Login(); // default password is "Password123!" (strong)
        boolean expResult = true;
        boolean result = instance.isStrongPassword();
        assertEquals(expResult, result);
    }

    /**
     * Test of isValidCellPhone method, of class Login.
     */
    @Test
    
    public void testIsValidCellPhone() {
        System.out.println("isValidCellPhone");
        Login instance = new Login(); // default phone is "0123456789" (valid)
        boolean expResult = true;
        boolean result = instance.isValidCellPhone();
        assertEquals(expResult, result);
    }

    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    
    public void testRegisterUser() {
        System.out.println("registerUser");
        Login instance = new Login();
        String expResult = "User registered successfully.";
        String result = instance.registerUser();
        assertEquals(expResult, result);
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    
    public void testLoginUser() {
        System.out.println("loginUser");
        String inputUsername = "bu_si";
        String inputPassword = "Password123!";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.loginUser(inputUsername, inputPassword);
        assertEquals(expResult, result);
    }

    /**
     * Test of getLoginMessage method, of class Login.
     */
    @Test
   
    public void testGetLoginMessage() {
        System.out.println("getLoginMessage");
        boolean status = true;
        String firstName = "Busisiwe";
        String lastName = "User";
        Login instance = new Login();
        String expResult = "Welcome Busisiwe User, it is great to see you again.";
        String result = instance.getLoginMessage(status, firstName, lastName);
        assertEquals(expResult, result);
    }

    /**
     * Test of main method, of class Login.
     */
    @Test
    
 public void testMain() {
        System.out.println("main");
        String[] args = new String[0];
        Login.main(args);
        
    }
}