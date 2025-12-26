package com.tcs.userRegistration;
import java.util.Scanner;


class UserRegistration {
 private User user;

 public void registerUser() {
     Scanner scanner = new Scanner(System.in);
     System.out.println("Register a new user:");

     String userName;
     while (true) {
         System.out.print("Enter username (at least 5 characters): ");
         userName = scanner.nextLine();
         if (userName.length() >= 5 && (!(userName == null || userName.isEmpty())) && userName.length() <= 10 &&(!(userName.matches("\\d+")))) {
             break;
         } else {
             System.out.println("Invalid userName. It must be at least 5 characters long.");
         }
     }

     // Validate password strength
     String password;
     while (true) {
         System.out.print("Enter password (at least 8 characters, with uppercase, lowercase, and digits): ");
         password = scanner.nextLine();
         String strength = checkPasswordStrength(password);
         if (strength.equals("Strong password")) {
             System.out.println("Password is strong.");
             break;
         } else {
             System.out.println("Password is not strong enough. Please try again.");
         }
     }

     // Create a new user
     user = new User(userName, password);
     System.out.println("User registered successfully!");
 }

 public User getUser() {
     return user;
 }

 private String checkPasswordStrength(String password) {
     boolean hasUpper = false, hasLower = false, hasDigit = false;

     if (password.length() >= 8) {
         for (char ch : password.toCharArray()) {
             if (Character.isUpperCase(ch)) hasUpper = true;
             if (Character.isLowerCase(ch)) hasLower = true;
             if (Character.isDigit(ch)) hasDigit = true;
         }
     }

     if (hasUpper && hasLower && hasDigit) {
         return "Strong password";
     } else if (password.length() >= 6) {
         return "Normal password";
     } else {
         return "Weak password";
     }
 }
}


