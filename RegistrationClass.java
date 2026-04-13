/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationclass;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class RegistrationClass {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
        System.out.println("=== USER REGISTRATION ===");
        
        System.out.print("Enter first name: ");
        String firstName = input.nextLine();
        
        System.out.print("Enter last name: ");
        String lastName = input.nextLine();
        
        System.out.print("Enter username(must contain an underscore): ");
        String username = input.nextLine();
        while(!username.contains("_")) {
            System.out.print("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            username = input.nextLine();
        }
        
        System.out.print("Enter password(at least 8 characters): ");
        String password = input.nextLine();
        while(password.length() <8) {
            System.out.print("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.");
            password = input.nextLine();
        }
        
        System.out.print("Enter cellphone number(start with +27): ");
        String cellphone = input.nextLine();
        while(!cellphone.startsWith("+27")) {
            System.out.print("Cellphone number incorrectly formatted or does not contain international code.");
            cellphone = input.nextLine();
            
        System.out.println("Enter username: ");
        String inputUsername = input.nextLine();
        
        System.out.println("Enter password: ");
        String inputPassword = input.nextLine();
        }
        
        System.out.println("Registration Successful!");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Cellphone:" + cellphone);
        
        // === LOGIN ===
        System.out.println("\n=== LOGIN ===");
        
        System.out.print("Enter username: ");
        String inputUsername = input.nextLine();
        
        System.out.print("Enter password: ");
        String inputPassword = input.nextLine();
        
        LoginClass login = new LoginClass();
        String loginResult = login.returnLoginStatus(inputUsername, inputPassword);
        System.out.println(loginResult);
        
        input.close();
    }
}