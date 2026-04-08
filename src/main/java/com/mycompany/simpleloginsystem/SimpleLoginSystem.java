/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simpleloginsystem;

/**
 *
 * @author mdewlok
 */

import java.util.Scanner;
public class SimpleLoginSystem {

    public static void main(String[] args) {
        
        //OPTION 1:
        Scanner input = new Scanner(System.in);

        // Hardcoded credentials
        String correctUsername = "Admin";
        String correctPassword = "A1234";

        // Prompt user for input
        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        // Check login details
        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            System.out.println("Login successful! Welcome, " + username);
        } else {
            System.out.println("Error: Invalid username or password.");
        }

        input.close();
        
        
        
        
        
        //OPTION 2:
        
       // Scanner input = new Scanner(System.in);

        // Prompt user
        //System.out.print("Enter username: ");
       //String username = input.nextLine();

       //System.out.print("Enter password: ");
        //String password = input.nextLine();

        //Check directly in the if condition
       //if (username.equals("Admin") && password.equals("A1234")) {
       //System.out.println("Login successful!");
       // } else {
       // System.out.println("Error: Invalid username or password.");
      // }

      // input.close();
    }
}
