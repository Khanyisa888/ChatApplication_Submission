package chatapplication;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // This variable will hold your registered user object
        User registeredUser = null;
        Login loginSystem = new Login();
        
        boolean running = true;
        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    // Here you would call your registration logic
                    System.out.println("Registration feature selected.");
                    // After registration, assign the result to registeredUser
                    break;
                case "2":
                    if (registeredUser == null) {
                        System.out.println("Please register first.");
                    } else {
                        System.out.print("Enter username: ");
                        String u = scanner.nextLine();
                        System.out.print("Enter password: ");
                        String p = scanner.nextLine();
                        boolean success = loginSystem.loginUser(u, p, registeredUser);
                        System.out.println(loginSystem.returnLoginMessage(success));
                    }
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}