/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppro;

import java.util.ArrayList;
import java.util.Scanner;

// =======================================================
// MAIN EXECUTABLE CLASS
// =======================================================
public class QuickChatApp {
    
    private static final Scanner input = new Scanner(System.in);
    private static boolean isLoggedIn = false;
    private static User registeredUser = null;

    // Robust collection layer prevents array misalignment bugs completely
    private static ArrayList<Message> messageVault = new ArrayList<>();

    public static void main(String[] args) {
        prePopulateTestData();

        System.out.println("=======================================");
        System.out.println("        WELCOME TO QUICKCHAT SYSTEM       ");
        System.out.println("=======================================");

        // STEP 1: Registration Phase
        System.out.println("\n--- User Registration ---");
        System.out.print("Choose a username (Must contain '_' and be 3-12 characters): ");
        String username = input.nextLine();

        System.out.print("Create a password (Min 8 chars, 1 Upper, 1 Digit, 1 Symbol): ");
        String password = input.nextLine();

        System.out.print("Enter your phone number: ");
        String cellPhone = input.nextLine();

        User tempUser = new User(username, password, cellPhone);
        String registrationMessage = tempUser.registerUser();
        System.out.println(registrationMessage);

        if (!registrationMessage.contains("Success")) {
            System.out.println("Registration failed. Exiting application.");
            return;
        }

        registeredUser = tempUser;

        // STEP 2: Login Phase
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
            System.out.println("Access Denied. You must be logged in to view features.");
            return;
        }

        // STEP 3: Protected App Loop
        if (isLoggedIn) {
            executeMainMenu();
        }
    }

    private static void executeMainMenu() {
        while (true) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("1. Send Message");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Stored Messages (Management Sub-Menu)");
            System.out.println("4. Quit");
            System.out.print("Choose an option: ");
            
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    handleSendMessage();
                    break;
                case "2":
                    displayReportFiltered("Sent");
                    break;
                case "3":
                    handleStoredMessagesMenu();
                    break;
                case "4":
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
            }
        }
    }

    private static void handleSendMessage() {
        System.out.print("Enter recipient cell phone number: ");
        String recipientCell = input.nextLine();
        
        System.out.print("Type your message: ");
        String msgContent = input.nextLine().trim();
        
        Message textMsg = new Message(recipientCell, msgContent);
        
        String statusReport = textMsg.sendMessage();
        System.out.println(statusReport);
        
        if (statusReport.contains("exceeds") || statusReport.contains("incorrectly formatted") || statusReport.contains("Error")) {
            return;
        }
        
        System.out.println("Message ID generated automatically: " + textMsg.getMessageId());
        System.out.println("\nProcessing routing parameters:");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message");
        System.out.println("3. Store Message");
        System.out.print("Choose an option: ");
        String subChoice = input.nextLine().trim();
        
        switch (subChoice) {
            case "1":
                System.out.println("Message successfully sent.");
                textMsg.commitMessage("Sent");
                messageVault.add(textMsg);
                break;
            case "2":
                System.out.println("Press 0 to delete the message.");
                String confirmDelete = input.nextLine().trim();
                if (confirmDelete.equals("0")) {
                    System.out.println("Message successfully deleted.");
                    textMsg.setMessageHash("N/A");
                    textMsg.setMessageFlag("Disregard");
                    messageVault.add(textMsg);
                } else {
                    System.out.println("Action cancelled. Message discarded safely by default.");
                }
                break;
            case "3":
                System.out.println("Message successfully stored.");
                textMsg.commitMessage("Stored");
                messageVault.add(textMsg);
                break;
            default:
                System.out.println("Invalid handling selection. Message discarded.");
                break;
        }
    }

    private static void handleStoredMessagesMenu() {
        System.out.println("\n==== STORED MESSAGES MANAGEMENT VAULT ====");
        System.out.println("a. Display sender and recipient of all stored messages");
        System.out.println("b. Display the longest stored message");
        System.out.println("c. Search for a message ID and display tracking details");
        System.out.println("d. Search for all messages stored for a particular recipient");
        System.out.println("e. Delete a message using the message hash");
        System.out.println("f. Display a comprehensive report of all system logs");
        System.out.print("Select operations key (a-f): ");
        String subKey = input.nextLine().trim().toLowerCase();

        switch (subKey) {
            case "a":
                System.out.println("\n--- Stored Messages Profiles ---");
                boolean foundA = false;
                for (Message m : messageVault) {
                    if ("Stored".equals(m.getMessageFlag())) {
                        System.out.println("Owner/Sender: " + (registeredUser != null ? registeredUser.getUsername() : "Unknown") + " | Recipient: " + m.getRecipientCell());
                        foundA = true;
                    }
                }
                if (!foundA) System.out.println("No records found with status 'Stored'.");
                break;

            case "b":
                System.out.println("\n--- Longest Stored Message Inspection ---");
                Message longest = null;
                for (Message m : messageVault) {
                    if ("Stored".equals(m.getMessageFlag())) {
                        if (longest == null || m.getMessageContent().length() > longest.getMessageContent().length()) {
                            longest = m;
                        }
                    }
                }
                if (longest != null) {
                    System.out.println("Longest Stored Message Text:\n\"" + longest.getMessageContent() + "\"");
                } else {
                    System.out.println("No stored messages to evaluate.");
                }
                break;

            case "c":
                System.out.print("Enter target Message ID to trace: ");
                String searchId = input.nextLine().trim();
                Message foundIdMsg = null;
                for (Message m : messageVault) {
                    if (m.getMessageId().equals(searchId)) {
                        foundIdMsg = m;
                        break;
                    }
                }
                if (foundIdMsg != null) {
                    System.out.println("\n[Match Found] Target ID: " + searchId);
                    System.out.println("Recipient: " + foundIdMsg.getRecipientCell());
                    System.out.println("Content: \"" + foundIdMsg.getMessageContent() + "\"");
                    System.out.println("Status/Flag: " + foundIdMsg.getMessageFlag());
                } else {
                    System.out.println("Message ID '" + searchId + "' not found within active vault logs.");
                }
                break;

            case "d":
                System.out.print("Enter Recipient Cell Number to filter: ");
                String searchRecipient = input.nextLine().trim();
                System.out.println("\n--- Log Matches for Recipient: " + searchRecipient + " ---");
                boolean foundD = false;
                for (Message m : messageVault) {
                    if (m.getRecipientCell().equals(searchRecipient)) {
                        System.out.println("[" + m.getMessageFlag() + "] Msg: \"" + m.getMessageContent() + "\"");
                        foundD = true;
                    }
                }
                if (!foundD) System.out.println("No matching logs documented for this recipient.");
                break;

            case "e":
                System.out.print("Enter specific unique Message Hash to scrub: ");
                String targetHash = input.nextLine().trim().toUpperCase();
                Message toRemove = null;
                for (Message m : messageVault) {
                    if (m.getMessageHash().equalsIgnoreCase(targetHash)) {
                        toRemove = m;
                        break;
                    }
                }
                if (toRemove != null) {
                    System.out.println("Message: \"" + toRemove.getMessageContent() + "\" successfully deleted.");
                    messageVault.remove(toRemove);
                } else {
                    System.out.println("Scrub failed. Hash match reference not found.");
                }
                break;

            case "f":
                displayReportFiltered(null);
                break;

            default:
                System.out.println("Invalid structural key operation bypassed.");
                break;
        }
    }

    private static void displayReportFiltered(String filterFlag) {
        System.out.println("\n==========================================");
        System.out.println("      SYSTEM TRANSMISSION REPORT LOG      ");
        System.out.println("==========================================");
        boolean entriesFound = false;

        for (Message m : messageVault) {
            if (filterFlag == null || m.getMessageFlag().equalsIgnoreCase(filterFlag)) {
                System.out.println("ID: " + m.getMessageId() + 
                                   " | Hash: [" + m.getMessageHash() + "]" +
                                   " | To: " + m.getRecipientCell() + 
                                   " | Flag: " + m.getMessageFlag());
                System.out.println("Content: \"" + m.getMessageContent() + "\"");
                System.out.println("------------------------------------------");
                entriesFound = true;
            }
        }
        if (!entriesFound) {
            System.out.println("(No active validated messages matching requirements processed yet)");
        }
    }

    private static void prePopulateTestData() {
        Message m1 = new Message("+27834557896", "Did you get the cake?");
        m1.setMessageId("0015"); m1.setMessageHash("00:0:DIDCAKE"); m1.setMessageFlag("Sent"); Message.incrementTotalMessageCounter();
        
        Message m2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.");
        m2.setMessageId("0016"); m2.setMessageHash("00:1:WHEREON"); m2.setMessageFlag("Stored"); Message.incrementTotalMessageCounter();
        
        Message m3 = new Message("+27834444567", "Yohoooo, I am at your gate.");
        m3.setMessageId("0017"); m3.setMessageHash("N/A"); m3.setMessageFlag("Disregard"); 
        
        Message m4 = new Message("+27838884567", "It is dinner time !"); 
        m4.setMessageId("0018"); m4.setMessageHash("00:2:IT!"); m4.setMessageFlag("Sent"); Message.incrementTotalMessageCounter();
        
        Message m5 = new Message("+27838884567", "Ok, I am leaving without you.");
        m5.setMessageId("0019"); m5.setMessageHash("00:3:OKYOU."); m5.setMessageFlag("Stored"); Message.incrementTotalMessageCounter();

        messageVault.add(m1);
        messageVault.add(m2);
        messageVault.add(m3);
        messageVault.add(m4);
        messageVault.add(m5);
    }
}

// =======================================================
// MESSAGE LOGIC CLASS
// =======================================================
class Message {
    private String messageId;
    private String recipientCell;
    private String messageContent;
    private String messageHash;
    private String messageFlag; 
    
    private static int totalMessagesCount = 0;
    private static int nextMessageId = 15;
    

    public Message(String recipientCell, String messageContent) {
        this.recipientCell = recipientCell;
        this.messageContent = messageContent;
        this.messageHash = "N/A";
        this.messageFlag = "Pending";
        this.messageId = createMessageID(); 
        
    }
    public final String createMessageID() {
        return String.format("%04d",nextMessageId++);
    }

    

    public String getMessageId() { return messageId; }
    public void setMessageId(String id) { this.messageId = id; } 
    public String getRecipientCell() { return recipientCell; }
    public String getMessageContent() { return messageContent; }
    public String getMessageFlag() { return messageFlag; }
    public void setMessageFlag(String flag) { this.messageFlag = flag; }
    public void setMessageHash(String hash) { this.messageHash = hash; }
    
    private static int totalMessageCount = 0 ;
    
    
    

    public boolean checkMessageID() {
        return messageId != null && messageId.matches("\\d{4}");
    }

    public String checkRecipientCell() {
        if (recipientCell != null && recipientCell.matches("^(\\+27|0)[6-8][0-9]{8}$")) {
            return "VALID";
        }
        return "INVALID_FORMAT";
    }

    public String createMessageHash() {
        if (!checkMessageID() || messageContent == null || messageContent.trim().isEmpty()) {
            this.messageHash = "HASH_ERROR";
            return "HASH_ERROR";
        }
        
        String idPrefix = messageId.substring(0, 2);
        
        // Clean words array to get rid of leading/trailing symbols or punctuation marks
        String cleanContent = messageContent.replaceAll("[^a-zA-Z0-9\\s]", "");
        String[] words = cleanContent.trim().split("\\s+");
        
        // CRITICAL BUG FIX: If clean content has no valid alphanumeric words (e.g., ":) !!!")
        if (words.length == 0 || words[0].isEmpty()) {
            String fallbackString = idPrefix + ":" + totalMessagesCount + ":MSG";
            this.messageHash = fallbackString.toUpperCase();
            return this.messageHash;
        }
        
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        
        String builtString = idPrefix + ":" + totalMessagesCount + ":" + firstWord + (words.length > 1 ? lastWord : "");
        this.messageHash = builtString.toUpperCase();
        return this.messageHash;
    }

    public String sendMessage() {
        if (messageContent == null || messageContent.trim().isEmpty()) {
            return "Error: Cannot process empty message formats.";
        }
        if (messageContent.length() > 250) {
            return "Message exceeds 250 characters by " + (messageContent.length() - 250) + "; please reduce size.";
        }
        if (checkRecipientCell().equals("INVALID_FORMAT")) {
            return "Cell phone number is incorrectly formatted. Please check and try again.";
        }
        return "Cell phone number successfully captured.\nSuccess\nMessage ready to send.";
    }

    public void commitMessage(String flag) {
        this.messageFlag = flag;
        createMessageHash();
        totalMessagesCount++;
    }

    public String getMessageHash() {
        return this.messageHash;
    }

    public static int returnTotalMessage() {
        return totalMessagesCount;
    }

    public static void incrementTotalMessageCounter() {
        totalMessagesCount++;
    }
}

// =======================================================
// USER ACCOUNT AUTHENTICATION CLASS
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

    public String getUsername() { return username; }

    public boolean isValidUsername() {
        // BUG FIX: Adjusted length restriction to a dynamic, standard range (3 to 12 chars)
        // Previous rules rejected regular names containing underscores like 'john_doe'
        return username != null && username.matches("[A-Za-z 0-9]+_[A-Za-z0-9]+") && username.length() >= 3 && username.length() <= 12;
    }

    public boolean isStrongPassword() {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            if (Character.isDigit(ch)) hasDigit = true;
            // BUG FIX: Spaces were falsely counted as symbols. explicitly tracking standard symbols.
            if ("!@#$%^&*()-_=+[{]};:'\",<.>/?\\|`~".indexOf(ch) != -1) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    public boolean isValidCellPhone() {
        return cellPhone != null && cellPhone.matches("^(\\+27|0)[6-8][0-9]{8}$");
    }

    public String registerUser() {
        if (!isValidUsername()) {
            return "Oops! Your username isn’t valid. It must include an underscore (_) and be between 3 and 12 characters.";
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
        return username != null && password != null && username.equals(inputUsername) && password.equals(inputPassword);
    }

    public String getLoginMessage(boolean status, String firstName, String lastName) {
        if (status) {
            return "Welcome back, " + firstName + " " + lastName + "! Great to see you again.";
        } else {
            return "Login failed. Please double-check your username and password.";
        }
    }
}




