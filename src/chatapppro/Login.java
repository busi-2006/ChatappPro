/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppro;
import java.util.Scanner;

/**
 *
 * @author BUSISIWE
 */
public class Login {
    public Login(){
    
    }
    
   
    private String username;
    private String password;
    private String cellPhone;

    // Constructor: create a new user with credentials
    public Login(String username, String password, String cellPhone) {
        this.username = username;
        this.password = password;
        this.cellPhone = cellPhone;
    }

    // Validate username: must contain "_" and be short enough (max 5 characters)
    public boolean isValidUsername() {
        return username.contains("_") && username.length() <= 5;
    }

   // Validate password: strong enough for real-world use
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

    // Validate South African phone number format (Supports +27 or 0 starting digits)
    public boolean isValidCellPhone() {
        return cellPhone.matches("^(\\+27|0)[6-8][0-9]{8}$");
    }

    // Register user with friendly feedback matching the actual constraints
    public String registerUser() {
        if (!isValidUsername()) {
            return "Oops! Your username isn’t valid. It must include an underscore (_) and be 5 characters or fewer.";
        }

        if (!isStrongPassword()) {
            return "Your password needs more strength. Make sure it’s at least 8 characters long, with a capital letter, a number, and a special symbol.";
        }

        if (!isValidCellPhone()) {
            return "That phone number doesn’t look right. It should start with +27 or 0 and follow the SA mobile format (e.g., 0821234567).";
        }

        return "🎉 Success! You’ve registered your account.";
    }

    // Check login credentials
    public boolean loginUser(String inputUsername, String inputPassword) {
        return inputUsername.equals(username) && inputPassword.equals(password);
    }

    // Return a warm login message
    public String getLoginMessage(boolean status, String firstName, String lastName) {
        if (status) {
            return "Welcome back, " + firstName + " " + lastName + "! Great to see you again.";
        } else {
            return "Login failed. Please double-check your username and password.";
        }
    }

    // Main program flow
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== User Registration ===");

        System.out.print("Choose a username: ");
        String username = input.nextLine();

        System.out.print("Create a password: ");
        String password = input.nextLine();

        System.out.print("Enter your phone number: ");
        String cellPhone = input.nextLine();

        Login user = new Login(username, password, cellPhone);

        String message = user.registerUser();
        System.out.println(message);

        // Only continue if registration is successful
        if (message.contains("Success")) {
            System.out.println("\n=== Login ===");

            System.out.print("Username: ");
            String loginUser = input.nextLine();

            System.out.print("Password: ");
            String loginPass = input.nextLine();

            boolean loggedIn = user.loginUser(loginUser, loginPass);

            if (loggedIn) {
                System.out.print("Enter your first name: ");
                String firstName = input.nextLine();

                System.out.print("Enter your last name: ");
                String lastName = input.nextLine();

                System.out.println(user.getLoginMessage(true, firstName, lastName));
            } else {
                System.out.println(user.getLoginMessage(false, "", ""));
            }
        }

        input.close();
    }
}
    

