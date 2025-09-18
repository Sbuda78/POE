/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainclass1;
import java.util.Scanner;

public class MainClass1 {

    /**
     * @param args the command line arguments
     */
     public static void main(String[] args) {
       
         Scanner scanner = new Scanner(System.in);
        Login loginSystem = new Login();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter username (max 5 chars, must include _): ");
                    String username = scanner.nextLine();
                    System.out.print("Enter password (min 8 chars, 1 uppercase, 1 lowercase, 1 digit, 1 special char): ");
                    String password = scanner.nextLine();
                    System.out.print("Enter cellphone number (+27xxxxxxxxx): ");
                    String phone = scanner.nextLine();

                    // Check if registration is successful and provide feedback
                    if (!loginSystem.register(username, password, phone)) {
                        System.out.println("Registration failed. Please try again with valid inputs.");
                    }
                    break;

                case "2":
                    System.out.print("Enter username: ");
                    String loginUser = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String loginPass = scanner.nextLine();

                    // Attempt to log in and provide feedback
                    if (!loginSystem.login(loginUser, loginPass)) {
                        System.out.println("Login failed. Please check your username and password.");
                    }
                    break;

                case "3":
                    System.out.println("Exiting application. Goodbye!");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}