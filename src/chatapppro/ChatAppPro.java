/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapppro;

import java. util.Scanner;

/**
 *
 * @author BUSISIWE
 */
public class ChatAppPro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       

             Scanner input = new Scanner(System.in);

                
                   System.out.println("=== User Registration ===");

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

                   if (loginUsername.equals(username)
                  && loginPassword.equals(password)) {

                 System.out.println("\nWelcome " + username+ ", it is great to see you again.");

                 System.out.println("\nWelcome to QuickChat.");

                     System.out.print("How many messages? ");
                     int numberOfMessages = input.nextInt();
                    input.nextLine();

                   int totalMessages = 0;
                  String lastMessage = "";

                 while (true) {

              System.out.println("\n1) Send Messages");
              System.out.println("2) Show recently sent messages");
              System.out.println("3) Quit");

              System.out.print("Choose option: ");
                String option = input.nextLine();

            
                 if (option.equals("1")) {

               System.out.print("Recipient: ");
              String recipient = input.nextLine();

                   System.out.println("Cell phone number successfully captured.");

                          System.out.print("Message: ");
                   String message = input.nextLine();

              if (message.length() > 250) {

                    System.out.println(
                        "Please enter a message of less than 250 characters.");

                } else {

                   System.out.println("Message ready to send.");

                        System.out.println("\n1) Send");
                        System.out.println("2) Discard");
                        System.out.println("3) Store");

                       System.out.print("Choose option: ");
                       String messageOption = input.nextLine();

                            
                      if (messageOption.equals("1")) {

                            totalMessages++;

                        String messageID = "2140653676";

                     String[] words = message.split(" ");

                String firstWord = words[0].toUpperCase();

                       String lastWord =
                 words[words.length - 1].toUpperCase();

                 String hash =
                 messageID.substring(0, 2)
                                 + ":"
                                 + totalMessages
                                 + ":"
                                 + firstWord
                                 + lastWord;

                       lastMessage = message;

            System.out.println("\nMessage successfully sent.");
                 
           System.out.println("Message ID: " + messageID);

           System.out.println("Hash: " + hash);

           System.out.println("Recipient: " + recipient);

           System.out.println("Message: " + message);

}

                 
              else if (messageOption.equals("2")) {

             System.out.println("Message discarded.");

      }

                    
               else if (messageOption.equals("3")) {

              System.out.println("Message stored.");

        }

                    
           else {

              System.out.println("Invalid option.");

           }
             }
    }
                   else if (option.equals("2")) {

            System.out.println("\nTotal messages sent: " + totalMessages);
           
            

            if (lastMessage.equals("")) {

           System.out.println("No messages sent yet.");

      } else {

             System.out.println("\nRecently sent message:");
                    
             
         System.out.println(lastMessage);

     }

    }
         else if (option.equals("3")) {

            System.out.println("Goodbye!");
                       break;

       }
             else {

         System.out.println("Invalid option.");

          }
      }

           } else {

       System.out.println("Username or password incorrect.");

     }

              input.close();
      }
    }

    
        
        
        

