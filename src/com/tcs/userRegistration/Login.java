package com.tcs.userRegistration;

import java.util.Scanner;
//once user registered successfully, it should not ask to register again, instead it should ask for login.
//if user tries more than 3 attempts for login,he should have to get message that user account got locked
class Login {
 private User user;
 private boolean isLoggedIn = false;

 public Login(User user) {
     this.user = user;
 }

 public void loginUser() {
     if (isLoggedIn) {
        // System.out.println("Welcome back, " + user.getUserName() + "!");
    
         return;
     }

     Scanner scanner = new Scanner(System.in);
     int attempts = 3;

     while (attempts > 0) {
         System.out.print("Enter username: ");
         String inputUsername = scanner.nextLine();
         System.out.print("Enter password: ");
         String inputPassword = scanner.nextLine();

         if (inputUsername.equals(user.getUserName()) && inputPassword.equals(user.getPassword())) {
             System.out.println("User logged in successfully"); 
             System.out.println("Welcome, " + user.getUserName() + "!");
             isLoggedIn = true;
             return;
         } else {
             attempts--;
             System.out.println("Invalid credentials. Attempts remaining: " + attempts);
         }
     }

     System.out.println("Account locked due to too many failed attempts.");
 }

 public static void main(String[] args) {
     UserRegistration registration = new UserRegistration();
     registration.registerUser();

     User user = registration.getUser();
     Login login = new Login(user);

     login.loginUser();
     login.loginUser(); 
 }
}