/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppro;



import java.util.HashMap;
import java.util.Scanner;

// A simple login system with registration and login features
public class Registration {
    
    // Store username with their passwords
    static HashMap<String, String> users = new HashMap<>();
    // Store usernames with their cell numbers
    static HashMap<String, String> numbers = new HashMap<>();
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            
            System.out.println("\n===MENU===");
            System.out.println("1.Register");
            System.out.println("2.Login");
            System.out.println("3.Exit");
            
            System.out.print("Choose option: ");
            String choice = input.nextLine();
            
            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please choose 1, 2 or 3.");
            }
        }
    }
      
    // Register new user 
    public static void register() {
        System.out.println("\n---Register---");
        // Ask for username
        System.out.println("Enter username:");
        String username = input.nextLine();
        
        // Validate username: must contain "_" and be max 5 characters
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured");
        } else {
            System.out.println("Username is not correctly formatted. It must contain an underscore and be no longer than 5 characters.");
            return;
        }
        
        // Ask for password
        System.out.println("Enter password:");
        String password = input.nextLine();
        
        // Validate password: at least 8 chars, uppercase, number, special char
        if (checkPassword(password)) {
            System.out.println("Password successfully captured");
        } else {
            System.out.println("Password is not correctly formatted. It must be at least 8 characters long, include a capital letter, a number, and a special character.");
            return;
        }
        
        // Ask for South Africa cell number
        System.out.println("Enter SA cell number:");
        String cell = input.nextLine();
        
        // Validate SA cell number: must start with 06, 07 or 08 and be 10 digits (or use +27)
        if (cell.matches("(\\+27|0)[6-8][0-9]{8}")) {
            System.out.println("Cell number successfully added");
        } else {
            System.out.println("Cell number incorrectly formatted. Example: 0827084567");
            return;
        }
        
        // Save user details
        users.put(username, password);
        numbers.put(username, cell);
        
        System.out.println("User registered successfully!");
    }
    
    // Password validation
    public static boolean checkPassword(String password) {
        boolean hasUpper = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            if (Character.isDigit(ch)) hasNumber = true;
            if (!Character.isLetterOrDigit(ch)) hasSpecial = true;
        }
        return password.length() >= 8 && hasUpper && hasNumber && hasSpecial;
    }
    
    // Login existing user 
    public static void login() {
        System.out.println("\n---Login---");
        
        System.out.print("Enter username: ");
        String username = input.nextLine();
        
        System.out.print("Enter password: ");
        String password = input.nextLine();
        
        // Check if username exists and password matches
        if (users.containsKey(username) && users.get(username).equals(password)) {
            System.out.println("Welcome back, " + username + ". It is great to see you again.");
        } else {
            System.out.println("Username or password incorrect. Please try again.");
        }
    }
}




    
    
    

