package chatapplication;

import java.util.Scanner;

public class Registration {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Register New User ---");
        
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phoneNumber = scanner.nextLine();
        
        // Now, we check if the input is correct
        if (checkUserName(username) && checkPasswordComplexity(password)) {
            // If valid, create a User object
            User newUser = new User(username, password, firstName, lastName, phoneNumber);
            System.out.println("Registration Successful! User created.");
        } else {
            System.out.println("Registration Failed. Check requirements.");
        }
        
        scanner.close();
    }

    // Method to validate username (must contain '_' and be <= 5 chars)
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Method to validate password (complex regex)
    public static boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
        return password != null && password.matches(regex);
    }
}