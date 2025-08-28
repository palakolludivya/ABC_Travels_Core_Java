package com.service;
//Manages user-related operations including new admin registration and user login. It also handles the tracking of invalid login attempts and locks the account after 5 failed attempts.
import com.model.User;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class UserService {
    private List<User> users;
    private Map<String, Integer> userInvalidLoginAttempt;

    public UserService(List<User> users,Map<String, Integer> userInvalidLoginAttempt) {
    	this.users = users;
    	this.userInvalidLoginAttempt = userInvalidLoginAttempt;
    	}
    	public void registerNewAdmin() {
    	    Scanner scanner = new Scanner(System.in);
    	    System.out.println("\nNew Admin User Registration");

    	    System.out.print("Enter first name: ");
    	    String firstName = scanner.nextLine();

    	    System.out.print("Enter last name: ");
    	    String lastName = scanner.nextLine();

    	   
    	   // ✅ mobile number validation 
    	    String mobileNumber;
    	    while (true) {
    	        System.out.print("Enter mobile number (10 digits): ");
    	        mobileNumber = scanner.nextLine();
    	        if (mobileNumber.length() == 10 && 
    	                (mobileNumber.startsWith("7") || mobileNumber.startsWith("8") || mobileNumber.startsWith("9"))) { // only digits, length = 10
    	            break;
    	        } else {
    	           System.out.println("❌ Invalid mobile number. Please enter exactly 10 digits.");
    	        }
    	    }
    	    
    	    // ✅ gender validation 

    	    System.out.print("Enter Gender (Male/Female): ");
    	    String gender = scanner.nextLine().trim();

    	    while (!(gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female"))) {
    	        System.out.println("❌ Invalid input. Please enter Male or Female only.");
    	        System.out.print("Enter Gender (Male/Female): ");
    	        gender = scanner.nextLine().trim();
    	    }

    	    
    	    
    	  // ✅ Mail validation
    	    String email;
    	    while (true) {
    	        System.out.print("Enter email: ");
    	        email = scanner.nextLine();
    	        if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
    	            break; // valid email
    	        } else {
    	            System.out.println("❌ Invalid email format! Example: user123@gmail.com");
    	        }
    	    }


    	 // ✅ Password validation
    	    String password;
    	    while (true) {
    	        System.out.print("Enter password (min 7 chars, at least 1 uppercase, 1 number, 1 special char): ");
    	        password = scanner.nextLine();
    	        if (password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{7,}$")) {
    	            break;
    	        } else {
    	            System.out.println("❌ Weak password! Please include:");
    	            System.out.println("   - At least 1 uppercase letter");
    	            System.out.println("   - At least 1 number");
    	            System.out.println("   - At least 1 special character (@#$%^&+=!)");
    	            System.out.println("   - Minimum length of 7");
    	        }
    	    }


    	   
    	    if (isUserExists(email)) {
    	        System.out.println("User with this email: " + email + " already exists");
    	        return;
    	    }

    	    User newUser = new User(firstName, lastName, mobileNumber, gender, email, password, 0, "Active");
    	    users.add(newUser);
    	    System.out.println("Registration successful!");
    	}

    	private boolean isUserExists(String email) {
    	    for (User user : users) {
    	        if (user.getEmail().equals(email)) {
    	            return true;
    	        }
    	    }
    	    return false;
    	}
    	public User login() {
    	    Scanner scanner = new Scanner(System.in);
    	    System.out.print("Enter username (email): ");
    	    String username = scanner.nextLine();
    	    System.out.print("Enter password: ");
    	    String password = scanner.nextLine();

    	    // Find the user
    	    for (User user : users) {
    	        if (user.getEmail().equals(username)) {

    	            // Check if account is already locked
    	            if (user.getAccountStatus()) {
    	                System.out.println("❌ Account is locked due to multiple failed attempts. Please contact admin.");
    	                return null;
    	            }

    	            // ✅ Correct password
    	            if (user.getPassword().equals(password)) {
    	                System.out.println("✅ Login successful. Welcome " + username + "!");
    	                userInvalidLoginAttempt.put(username, 0); // reset attempts after success
    	                return user;
    	            } 
    	            else {
    	                // ❌ Wrong password
    	                int attempts = userInvalidLoginAttempt.getOrDefault(username, 0) + 1;
    	                userInvalidLoginAttempt.put(username, attempts);

    	                if (attempts >= 3) {
    	                    user.getAccountStatus(); // lock the account
    	                    System.out.println("❌ Account locked after 3 failed attempts.");
    	                } else {
    	                    System.out.println("❌ Invalid password. Attempts left: " + (3 - attempts));
    	                }
    	                return null;
    	            }
    	        }
    	    }

    	    System.out.println("❌ No user found with email: " + username);
    	    return null;
    	}


    	
    	}

