 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.regex.Pattern;

/**
 * 
 * @author Student
 */
public class Login {
    //User storage variables
    private String storedUsername;
    private final String storedPassword;
    private String storedPhoneNumber;
    private String firstname;
    private String lastname;
    private final String firstName;
    private final String lastName;
    private String storedpassword;
    private String storedFirstName;
    private String storedLastName;
    
    //Constructor
    public Login() {
        //Initialize empty storage
        this.storedUsername = "";
        this.storedPassword = "";
        this.storedPhoneNumber = "";
        this.firstName ="";
        this.lastName ="";
        
    
}
/**
 * Method 1: Checks if username contains underscore and is max 5 characters long
 * @param username The username to validate
 * @return true if valid, false otherwise
 */
public boolean checkUserName(String username) {
    // Username must contain underscore and be no more than 5 characters
    return username.contains("_") && username.length()<=5;
    
}
/**
 * Method 2: Checks password complexity rules
 * Rules: at least 8 characters, contains capital letter, number, and special character
 * @param password password The password to validate
 *@return true if meets all requirements, false otherwise 
 */
public boolean checkPasswordComplexity(String password) {
    boolean hasMinLength = password.length() >= 8;
    boolean hasCapital = !password.equals(password.toLowerCase());
    boolean hasNumber = password.matches(".*\\d.*");
    boolean hasSpecial = !password.matches("[A-Za-z0-9]*");
    
    return hasMinLength && hasCapital && hasNumber && hasSpecial;
    
}
/**
 * Method 3: Validates South African cell phone number with international code
 * Format: + followed by country code(27 for SA) and 9-digit number (total 12 characters with +)
 * @param phoneNumber The phone number to validate
 * @return true if valid format, false otherwise 
 */
public boolean checkCellPhineNumber(String phoneNumber) {
    // Regex explanation:
    // ^ - start of string
    // \\+ literal plus sign (escaped)
    // 27 - South African country code
    // [0-9]{9} - exactly 9 digits
    // $ - end of string
    // Total length: 1(+) +2(27) + 9 =12 characters
    String phoneRegex = "^^\\+27[0-9]{9}$";
    return Pattern.matches(phoneRegex, phoneNumber);
}
/**
 * Method 4: Returns registrations message based on validation results
 * @param username The username to register 
 * @param password The password to register
 * @param phoneNumber The phone number to register 
 * @param firstName Users first name
 * @param lastName Users last name
 * @return Appropriate status message
 */
public String registerUser(String username, String password, String phoneNumber, String firstName, String lastName) {
    boolean isValidUsername = checkUserName(username);
    boolean isValidPassword = checkPasswordComplexity(password);
        boolean isValidPhone;
        isValidPhone = checkCellPhoneNumber(phoneNumber);
    
    if (!isValidPassword) {
        return "Username is not correctly formatted; please ensure that your username" +
                "contains an underscore and is no more than five characters in length.";
    }
    if (!isValidPassword) {
        return "Password is not correctly formatted; please ensure that the password" +
                "contains at least eigth characters, a capital letter, a number, and a special letter. ";
        
    }
    if (!isValidPhone) {
        return "Cell phone number incorrectly formatted or does not contain international code.";
    }
    // All validations passed - store user data
    this.storedUsername = username;
    this.storedpassword= password;
    this.storedPhoneNumber= phoneNumber;
    /*this.firstName = firstName;*/
    /*this.lastName = lastName;*/
    return """
           Username successfully captured.
           Password successfully captured.
           Cell phone number successfully added.
           User registered successfully!""";
}
/**
 * Method 5: Verifies login credentials match stored registration data
 * @param username The entered username
 * @param password The entered password
 * @return true if credentials match, false otherwise
 */
public boolean loginUser(String username, String password) {
    return this.storedUsername.equals(username) && this.storedPassword.equals(password);
    
}
/**
 * Method 6: Returns login status message
 * @param username The entered username
 * @param password The entered password
 * @return Welcome message on success, error message on failure
 */
public String returnLogin(String username, String password){
    if (loginUser(username, password)) {
        return "Welcome " + this.firstName + "" + this.lastName +
                ", it is great to see you again";
        
        
    } else {
        return "Username or password incorrect, please try again,";
        
    }
}

//Getters for testing purposes
public String getStoredUsername() { return storedUsername; }
public String getStoredPassword() { return storedPassword; }
public String getStoredPhoneNumber() { return storedPhoneNumber; }
public String getStoredFirstNmae() { return storedFirstName; }
public String getStoredLastName() { return storedLastName; }

    boolean checkCellPhoneNumber(String phoneNumber) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String returnLoginStatus(String fakeuser_, String password1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

     

   
        
    }

 