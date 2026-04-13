/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class ChatApp {

   
       
    
    private static final Login loginSystem = new Login();
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        try (scanner) {
            System.out.println("=".repeat(50));
            System.out.println(" WELCOME TO THE CHAT APP");
            System.out.println("=" .repeat(50));
        
            
            boolean exit =false;
            while (!exit) {
                System.out.println("\nPlease choose an option:");
                System.out.println("1. Register New Account");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice (1-3): ");
                
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newLine
                
                switch (choice){
                    case 1 -> registerNewUser();
                    case 2 -> loginUser();
                    case 3 -> {
                        exit =true;    
                        System.out.println("Thank you for using Chat App. Goodbye!");
                    }
                    default -> System.out.println("Invalid option Please try again");
                        
                }
            }   }
}
private static void registerNewUser(){
    System.out.println("\n--- REGISTERATION FORM ---");
    
    System.out.print("Enter First Name: ");
    String firstName = scanner.nextLine();
    
    System.out.print("Enter Last Name: ");
    String lastName = scanner.nextLine();
    
    String username;
    boolean validUsername = false;
    do {
        System.out.print("Enter Username (must contain _ and be max 5 characters): ");
        username = scanner.nextLine();
        if (!loginSystem.checkUserName(username)) {
            System.out.println("Invalid username! Must contain underscore (_) and be max 5 characters long.");
        }else {
            validUsername = true;
        }
        }while (!validUsername);
    
    String password;
    boolean validPassword = false;
    do{
        System.out.print("Enter Password (8+ characters, 1 capital, 1 number, 1 special character): ");
        password = scanner.nextLine();
        if (!loginSystem.checkPasswordComplexity(password)) {
            System.out.println("Invalid password! Must be at least 8 characters with a capital letter, number, and special character,");
        } else {
            validPassword = true;
        }
    } while (!validPassword);
    
    String phoneNumber;
    boolean validPhone = false;
    do {
        System.out.print("Enter Cell Phone Number (+27xxxxxxxxxx): ");
        phoneNumber = scanner.nextLine();
        if (!loginSystem.checkCellPhoneNumber(phoneNumber)) {
            System.out.println("Invalid phone number! Must start with +27 followed by 9 digits.");
        } else {
            validPhone = true;
        }
        } while (!validPhone);
            
        String result; 
        result = loginSystem.registerUser(firstName, lastName, username, password, phoneNumber);
       System.out.println("\n" + result);
       
        }
       
        
        private static void loginUser() {
            System.out.println("\n--- LOGIN ---");
            
            System.out.print("Enter Username: ");
            String username = scanner.nextLine();
            
            System.out.print("Enter Password: ");
            String password = scanner.nextLine();
            
            String status = loginSystem.returnLoginStatus(username, password);
            System.out.println("\n" + status);
        }
    
}
   
 
   

