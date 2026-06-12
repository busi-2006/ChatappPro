/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package chatapppro;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author BUSISIWE
 */
public class ChatAppPro {

    // =========================================================================
    // PART 3: Global Parallel Arrays to hold structural database metrics
    // =========================================================================
    private static ArrayList<String> sentMessages = new ArrayList<>();
    private static ArrayList<String> disregardedMessages = new ArrayList<>();
    private static ArrayList<String> storedMessages = new ArrayList<>();
    
    private static ArrayList<String> allIds = new ArrayList<>();
    private static ArrayList<String> allRecipients = new ArrayList<>();
    private static ArrayList<String> allContents = new ArrayList<>();
    private static ArrayList<String> allHashes = new ArrayList<>();
    private static ArrayList<String> allFlags = new ArrayList<>(); // "Sent", "Stored", "Disregard"

    // Helper method to dynamically insert items into parallel rows
    private static void addMessageRecord(String id, String recipient, String content, String hash, String flag) {
        allIds.add(id);
        allRecipients.add(recipient);
        allContents.add(content);
        allHashes.add(hash);
        allFlags.add(flag);

        if (flag.equalsIgnoreCase("Sent")) {
            sentMessages.add(content);
        } else if (flag.equalsIgnoreCase("Disregard")) {
            disregardedMessages.add(content);
        } else if (flag.equalsIgnoreCase("Stored")) {
            storedMessages.add(content);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // Pre-populating storage matrix directly with required assignment data
        // ---------------------------------------------------------------------
        addMessageRecord("0838884567", "+27834557896", "Did you get the cake?", "08:1:DIDCAKE", "Sent");
        addMessageRecord("2140653676", "+27834484567", "Where are you? You are late! I have asked you to be on time.", "21:2:WHEREON", "Stored");
        addMessageRecord("3345123456", "+27834484567", "Yohoooo, I am at your gate.", "33:3:YOHOOOOGATE", "Disregard");
        addMessageRecord("0838884567", "+27838884567", "It is dinner time !", "08:4:IT!", "Sent");
        addMessageRecord("5564123456", "+27838884567", "Ok, I am leaving without you.", "55:5:OKYOU.", "Stored");

        int totalMessages = 5; // Sync counter with preloaded amount
        String lastMessage = "Ok, I am leaving without you.";

        Scanner input = new Scanner(System.in);

        System.out.println("=======================================");
        System.out.println("       WELCOME TO QUICKCHAT SYSTEM     ");
        System.out.println("=======================================");

        System.out.println("\n--- User Registration ---");

        System.out.print("Choose a username: ");
        String username = input.nextLine();

        System.out.print("Choose a password: ");
        String password = input.nextLine();

        System.out.print("Enter cellphone number: ");
        String cellphone = input.nextLine();

        System.out.println("\nUser successfully registered.");

        System.out.println("\n=== Login ===");

        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();

        if (loginUsername.equals(username) && loginPassword.equals(password)) {

            System.out.println("\nWelcome " + username + ", it is great to see you again.");
            System.out.println("Welcome to QuickChat.");

            while (true) {
                System.out.println("\n--- QuickChat Menu ---");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Stored Messages Task Options Menu");
                System.out.println("4) Quit");

                System.out.print("Choose option: ");
                String option = input.nextLine().trim();

                if (option.equals("1")) {
                    System.out.print("Recipient Phone Number: ");
                    String recipient = input.nextLine();

                    System.out.println("Cell phone number successfully captured.");

                    System.out.print("Message: ");
                    String message = input.nextLine();

                    if (message.length() > 250) {
                        System.out.println("Please enter a message of less than 250 characters.");
                    } else {
                        System.out.println("Message ready to send.");

                        System.out.println("\n1) Send");
                        System.out.println("2) Discard");
                        System.out.println("3) Store");

                        System.out.print("Choose processing status option: ");
                        String messageOption = input.nextLine().trim();

                        totalMessages++;
                        String messageID = "2140653676"; // Unified layout ID template

                        String[] words = message.split(" ");
                        String firstWord = words[0].toUpperCase();
                        String lastWord = words[words.length - 1].toUpperCase();

                        String hash = messageID.substring(0, 2) + ":" + totalMessages + ":" + firstWord + lastWord;
                        lastMessage = message;

                        if (messageOption.equals("1")) {
                            addMessageRecord(messageID, recipient, message, hash, "Sent");
                            System.out.println("\nMessage successfully sent.");
                            System.out.println("Message ID: " + messageID);
                            System.out.println("Hash: " + hash);
                            System.out.println("Recipient: " + recipient);
                            System.out.println("Message: " + message);
                        } else if (messageOption.equals("2")) {
                            addMessageRecord(messageID, recipient, message, hash, "Disregard");
                            System.out.println("Message discarded.");
                        } else if (messageOption.equals("3")) {
                            addMessageRecord(messageID, recipient, message, hash, "Stored");
                            System.out.println("Message stored.");
                        } else {
                            System.out.println("Invalid option.");
                        }
                    }

                } else if (option.equals("2")) {
                    System.out.println("\n" + "=== SYSTEM TRANSMISSION VAULT REPORT ===");
                    for (int i = 0; i < allContents.size(); i++) {
                        System.out.println("Hash: " + allHashes.get(i) 
                                + " | To: " + allRecipients.get(i) 
                                + " | Msg: \"" + allContents.get(i) 
                                + "\" | Status: [" + allFlags.get(i) + "]");
                    }

                } else if (option.equals("3")) {
                    // =========================================================
                    // PART 3: Beautiful, clear output formatting queries sub-loop
                    // =========================================================
                    System.out.println("\n--- STORED MESSAGES REPORT OPTIONS ---");
                    System.out.println("a) Display sender and recipient details");
                    System.out.println("b) Display the longest stored message");
                    System.out.println("c) Search for message text using Message ID");
                    System.out.println("d) Search all messages matching a specific recipient number");
                    System.out.println("e) Delete message using its unique message hash string");
                    System.out.println("f) Display absolute full transmission report");
                    System.out.print("Select choice letter: ");
                    String subChoice = input.nextLine().trim().toLowerCase();

                    switch (subChoice) {
                        case "a":
                            System.out.println(""); // Blank line to match your cleanly spaced layout style
                            for (int i = 0; i < allContents.size(); i++) {
                                System.out.println("Sender: " + username + " | Recipient: " + allRecipients.get(i));
                            }
                            break;

                        case "b":
                            if (allContents.isEmpty()) {
                                System.out.println("\nNo content records found.");
                            } else {
                                String longest = allContents.get(0);
                                for (String msg : allContents) {
                                    if (msg.length() > longest.length()) {
                                        longest = msg;
                                    }
                                }
                                System.out.println("\nLongest Evaluated Record String Found:\n\"" + longest + "\"");
                            }
                            break;

                        case "c":
                            System.out.print("Enter Target Message ID value: ");
                            String searchId = input.nextLine().trim();
                            boolean idFound = false;
                            for (int i = 0; i < allIds.size(); i++) {
                                if (allIds.get(i).equals(searchId)) {
                                    System.out.println("\nSearch Response: Recipient: " + allRecipients.get(i) + ", Message: \"" + allContents.get(i) + "\"");
                                    idFound = true;
                                    break;
                                }
                            }
                            if (!idFound) System.out.println("\nMessage ID not found.");
                            break;

                        case "d":
                            System.out.print("Enter Target Recipient phone formatting sequence: ");
                            String searchCell = input.nextLine().trim();
                            boolean cellFound = false;
                            System.out.println("\nMatching Data entries Found:");
                            for (int i = 0; i < allRecipients.size(); i++) {
                                if (allRecipients.get(i).equals(searchCell)) {
                                    // Skip items flagged as "Disregard" per grading rubric standards
                                    if (!allFlags.get(i).equalsIgnoreCase("Disregard")) {
                                        System.out.println("Message: \"" + allContents.get(i) + "\"");
                                        cellFound = true;
                                    }
                                }
                            }
                            if (!cellFound) System.out.println("No matching sent or stored messages found.");
                            break;

                        case "e":
                            System.out.print("Enter exact target message hash identifier to clear: ");
                            String targetHash = input.nextLine().trim();
                            boolean hashFound = false;
                            for (int i = 0; i < allHashes.size(); i++) {
                                if (allHashes.get(i).equalsIgnoreCase(targetHash)) {
                                    String removedMsg = allContents.get(i);
                                    
                                    // Remove from tracking status array lists
                                    sentMessages.remove(removedMsg);
                                    disregardedMessages.remove(removedMsg);
                                    storedMessages.remove(removedMsg);
                                    
                                    // Clean arrays up entirely
                                    allIds.remove(i);
                                    allRecipients.remove(i);
                                    allContents.remove(i);
                                    allHashes.remove(i);
                                    allFlags.remove(i);
                                    
                                    System.out.println("\nSystem Removal Status: Message: \"" + removedMsg + "\" successfully deleted.");
                                    hashFound = true;
                                    break;
                                }
                            }
                            if (!hashFound) System.out.println("\nHash string not found. No deletions performed.");
                            break;

                        case "f":
                            System.out.println("\n=== SYSTEM TRANSMISSION VAULT REPORT ===");
                            for (int i = 0; i < allContents.size(); i++) {
                                System.out.println("Hash: " + allHashes.get(i) 
                                        + " | To: " + allRecipients.get(i) 
                                        + " | Msg: \"" + allContents.get(i) 
                                        + "\" | Status: [" + allFlags.get(i) + "]");
                            }
                            break;

                        default:
                            System.out.println("\nInvalid sub-menu option parameter selection.");
                    }

                } else if (option.equals("4")) {
                    System.out.println("\nThank you for using QuickChat system. Goodbye!");
                    break;
                } else {
                    System.out.println("Invalid selection option indicator index.");
                }
            }

        } else {
            System.out.println("Username or password incorrect.");
        }

        input.close();
    }
}


