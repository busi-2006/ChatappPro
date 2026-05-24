/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppro;


import java.util.Scanner;

// =======================================================
// MAIN EXECUTABLE CLASS
// =======================================================
public class QuickChatApp {
    
    private static boolean isLoggedIn = false;
    private static StringBuilder messageHistory = new StringBuilder();
    private static User registeredUser = null;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=======================================");
        System.out.println("     WELCOME TO QUICKCHAT SYSTEM       ");
        System.out.println("=======================================");

        // STEP 1: Registration Phase
        System.out.println("\n--- User Registration ---");

        System.out.print("Choose a username: ");
        String username = input.nextLine();

        System.out.print("Create a password: ");
        String password = input.nextLine();

        System.out.print("Enter your phone number: ");
        String cellPhone = input.nextLine();

        User tempUser = new User(username, password, cellPhone);
        String registrationMessage = tempUser.registerUser();
        System.out.println(registrationMessage);

        if (!registrationMessage.contains("Success")) {
            System.out.println("Registration failed. Exiting application.");
            input.close();
            return;
        }

        registeredUser = tempUser;

        // STEP 2:  Login Phase
        System.out.println("\n--- Login ---");
        System.out.print("Username: ");
        String loginUser = input.nextLine();

        System.out.print("Password: ");
        String loginPass = input.nextLine();

        if (registeredUser.loginUser(loginUser, loginPass)) {
            System.out.print("Enter your first name: ");
            String firstName = input.nextLine();

            System.out.print("Enter your last name: ");
            String lastName = input.nextLine();

            System.out.println("\n" + registeredUser.getLoginMessage(true, firstName, lastName));
            isLoggedIn = true; 
        } else {
            System.out.println(registeredUser.getLoginMessage(false, "", ""));
            System.out.println("Access Denied. You must be logged in to view the application features.");
            input.close();
            return;
        }

        
        if (isLoggedIn) {
            System.out.println("\n=======================");
            System.out.println("Welcome to QuickChat.");
            System.out.println("=======================");

            while (true) {
                System.out.println("\n--- QuickChat Menu ---");
                System.out.println("1. Send Message");
                System.out.println("2. Show Recently Sent Messages");
                System.out.println("3. Quit");
                System.out.print("Choose an option: ");
                
                String choice = input.nextLine().trim();

                switch (choice) {
                    case "1":
                        // ID strings (e.g., 0015, 0016...)
                        String generatedId = String.format("%04d", (Message.returnTotalMessage() + 15)); 
                        System.out.println("Message ID generated: " + generatedId);
                        
                        System.out.print("Enter recipient cell phone number: ");
                        String recipientCell = input.nextLine();
                        
                        System.out.print("Type your message: ");
                        String msgContent = input.nextLine().trim();
                        
                        Message textMsg = new Message(generatedId, recipientCell, msgContent);
                        
                        
                        String statusReport = textMsg.sendMessage();
                        System.out.println(statusReport);
                        
                        
                        if (statusReport.contains("exceeds") || statusReport.contains("incorrectly formatted")) {
                            break;
                        }
                        
                       
                        System.out.println("\nProcessing routing parameters:");
                        System.out.println("1. Send Message");
                        System.out.println("2. Disregard Message");
                        System.out.println("3. Store Message");
                        System.out.print("Choose an option: ");
                        String subChoice = input.nextLine().trim();
                        
                        switch (subChoice) {
                            case "1":
                                System.out.println("Message successfully sent.");
                                
                                textMsg.commitMessage(); 
                                messageHistory.append(textMsg.printMessage()).append("\n");
                                break;
                                
                            case "2":
                                System.out.println("Press 0 to delete the message.");
                                String confirmDelete = input.nextLine().trim();
                                if (confirmDelete.equals("0")) {
                                    System.out.println("Message successfully deleted.");
                                } else {
                                    System.out.println("Action cancelled. Message discarded safely by default.");
                                }
                                break;
                                
                            case "3":
                                System.out.println("Message successfully stored.");
                                textMsg.commitMessage();
                                messageHistory.append(textMsg.printMessage()).append(" [STORED DRAFT]\n");
                                break;
                                
                            default:
                                System.out.println("Invalid handling selection. Message discarded.");
                                break;
                        }
                        break;
                        
                    case "2":
                        System.out.println("\n--- Session Transmission Vault Log ---");
                        if (Message.returnTotalMessage() == 0) {
                            System.out.println("(No active validated messages processed in this current session yet)");
                        } else {
                            System.out.println("Total global server messages handled: " + Message.returnTotalMessage());
                            System.out.println("Current session logs:\n" + messageHistory.toString().trim());
                        }
                        break;
                        
                    case "3":
                        System.out.println("Thank you for using QuickChat. Goodbye!");
                        input.close();
                        return;
                        
                    default:
                        System.out.println("Invalid option. Please choose 1, 2, or 3.");
                }
            }
        }
    }
}

// =======================================================
// MESSAGE CLASS
// =======================================================
class Message {
    private String messageId;
    private String recipientCell;
    private String messageContent;
    private String messageHash;
    
    private static int totalMessagesCount = 0;

    public Message(String messageId, String recipientCell, String messageContent) {
        this.messageId = messageId;
        this.recipientCell = recipientCell;
        this.messageContent = messageContent;
        this.messageHash = "";
    }

    public boolean checkMessageID() {
        return messageId != null && messageId.length() >= 2;
    }

    public String checkRecipientCell() {
        if (recipientCell.matches("^(\\+27|0)[6-8][0-9]{8}$")) {
            return "VALID";
        }
        return "INVALID_FORMAT";
    }

    public String createMessageHash() {
        if (!checkMessageID() || messageContent.isEmpty()) {
            return "HASH_ERROR";
        }
        
        
        String idPrefix = messageId.substring(0, 2);
        
       
        String[] words = messageContent.split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        
        
        String builtString = idPrefix + ":" + totalMessagesCount + ":" + firstWord + lastWord;
        this.messageHash = builtString.toUpperCase();
        return this.messageHash;
    }

    public String sendMessage() {
        
        if (messageContent.length() > 250) {
            int overageCount = messageContent.length() - 250;
            return "Message exceeds 250 characters by " + overageCount + "; please reduce the size.";
        }
        
        
        if (messageContent.isEmpty()) {
            return " Error: Cannot process empty message formats.";
        }
        
        
        if (checkRecipientCell().equals("INVALID_FORMAT")) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        
        return "Cell phone number successfully captured.\nSuccess\nMessage ready to send.";
    }

    
    public void commitMessage() {
        createMessageHash();
        totalMessagesCount++;
    }

    public String printMessage() {
        return "[" + this.messageHash + "] To: " + recipientCell + " -> \"" + messageContent + "\"";
    }

    public static int returnTotalMessage() {
        return totalMessagesCount;
    }
}

// =======================================================
// USER CLASS
// =======================================================
class User {
    private String username;
    private String password;
    private String cellPhone;

    public User(String username, String password, String cellPhone) {
        this.username = username;
        this.password = password;
        this.cellPhone = cellPhone;
    }

    public boolean isValidUsername() {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean isStrongPassword() {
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

    public boolean isValidCellPhone() {
        return cellPhone.matches("^(\\+27|0)[6-8][0-9]{8}$");
    }

    public String registerUser() {
        if (!isValidUsername()) {
            return "Oops! Your username isn’t valid. It must include an underscore (_) and be 5 characters or fewer.";
        }
        if (!isStrongPassword()) {
            return "Your password needs more strength. Make sure it’s at least 8 characters long, with a capital letter, a number, and a special symbol.";
        }
        if (!isValidCellPhone()) {
            return "That phone number doesn’t look right. It should start with +27 or 0 and follow the SA mobile format.";
        }
        return "Success! You’ve registered your account.";
    }

    public boolean loginUser(String inputUsername, String inputPassword) {
        return inputUsername.equals(username) && inputPassword.equals(password);
    }

    public String getLoginMessage(boolean status, String firstName, String lastName) {
        if (status) {
            return "Welcome back, " + firstName + " " + lastName + "! Great to see you again.";
        } else {
            return "Login failed. Please double-check your username and password.";
        }
    }
}




 
