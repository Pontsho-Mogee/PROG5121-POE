/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationclass;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class LoginClass {
    
    //Variables to store user info
     String username;
     String password;
     String cellPhoneNumber;
     
    //Method to register a new user
    public String registerUser(String username, String password, String cellPhoneNumber) {
        
    //Check username
        if (checkUserName(username) == false) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
    //  Check password
        if (checkPasswordComplexity(password) == false) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
    //Check phone number
        if (checkCellPhoneNumber(cellPhoneNumber) == false) {
            return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        }
        
    //If all checks pass,save the information
        boolean validateUsername = checkUserName(username);
        boolean validatePassword = checkPasswordComplexity(password);
        boolean validateCellPhoneNumber = checkCellPhoneNumber(cellPhoneNumber);

        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.";
    }

    //Method to check if username is valid
    public boolean checkUserName(String username) {
        
        if (username.contains("_") && username.length() <= 5){
            return true;
        }else{
            return false;
        }
    }
    
    //Variables tp track what the pasword contains
    public boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) return false;
        
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isLowerCase(c)) hasLower = true;
            if (Character.isDigit(c)) hasDigit = true;
            if ("!@#%&*()".indexOf(c) >= 0) hasSpecial = true;
        }
        
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
    
    //Cellphone number should be at least 10 digits long
    //Reference:https://regexpattern.com/phone-number/
   
    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        String regex ="^\\+27\\d{9}$";
        return cellPhoneNumber.matches(regex);
    }
    
    
    //Method to login an existing user
    public boolean loginUser(String username, String password){
        
        boolean validUserName = checkUserName(username);
        boolean validPassword = checkPasswordComplexity(password);
         
        if(validUserName && validPassword){
                return true;
        }else{
            return false; 
        }     
         }
    
    //Check if username matches and password matches
     public String returnLoginStatus(String username, String password){
         
         boolean validUserName = checkUserName(username);
         boolean validPassword = checkPasswordComplexity(password);
         
         if(validUserName && validPassword){
             return "Login succesful! Welcome back.";
         }else{
             return "Login failed";
         }
     }
}