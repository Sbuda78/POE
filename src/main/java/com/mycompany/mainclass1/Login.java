/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainclass1;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *
 * @author RC_Student_lab
 */
public class Login {
    public String username;
    public String password;
    public String cellPhone;

    // Constructor
    public Login() {
        this.username = null;
        this.password = null;
        this.cellPhone = null;
    }

    // Registration
    public boolean register(String username, String password, String phone) {
        if (!isValidUsername(username)) {
            System.out.println("Invalid username format.");
            return false;
        }

        if (!isValidPassword(password)) {
            System.out.println("Password does not meet complexity requirements.");
            return false;
        }

        if (!isValidPhone(phone)) {
            System.out.println("Invalid phone number format.");
            return false;
        }

        this.username = username;
        this.password = password;
        this.cellPhone = phone;
        System.out.println("Registration successful!");
        return true;
    }

    // Login
    public boolean login(String username, String password) {
        if (this.username == null) {
            System.out.println("No registered user found. Please register first.");
            return false;
        }

        if (username.equals(this.username) && password.equals(this.password)) {
            System.out.println("Login successful!");
            return true;
        } else {
            System.out.println("Incorrect username or password. Try again.");
            return false;
        }
    }

    // Username validation
    public boolean isValidUsername(String username) {
        System.out.println("Checking username: " + username);
        return username.contains("_") && username.length() <= 5;
    }

    // Password validation
    public boolean isValidPassword(String password) {
         System.out.println("Checking password: " + password);
        return password.matches("^(?=.[a-z])(?=.[A-Z])(?=.\\d)(?=.[@#!$%^&+=]).{8,}$");
    }

    // Phone validation (international format)
    public boolean isValidPhone(String phone) {
        System.out.println("Checking ^\\+27\\d{9}$: " + ("^\\+27\\d{9}$"));
        return Pattern.matches("^\\+27\\d{9}$", phone);
    }

    // Getters (optional, for testing)
    public String getUsername() { return username; }
    public String getCellPhone() { return cellPhone; }

}