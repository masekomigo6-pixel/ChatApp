/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author Student
 */
/**
 * Simple unit tests for ChatApp Login functionality
 */
public class ChatAppTest {
    
    private Login loginSystem;
    
    @BeforeEach
    public void setUp() {
        loginSystem = new Login();
    }
    
    @Test
    public void testValidUsername() {
        assertTrue(loginSystem.checkUserName("user_"));
        assertTrue(loginSystem.checkUserName("test_"));
        assertTrue(loginSystem.checkUserName("a_b"));
    }
    
    @Test
    public void testInvalidUsername() {
        assertFalse(loginSystem.checkUserName("user"));
        assertFalse(loginSystem.checkUserName("username"));
        assertFalse(loginSystem.checkUserName(""));
    }
    
    @Test
    public void testValidPassword() {
        assertTrue(loginSystem.checkPasswordComplexity("Password1!"));
        assertTrue(loginSystem.checkPasswordComplexity("Hello123!"));
        assertTrue(loginSystem.checkPasswordComplexity("A1b2C3d4!"));
    }
    
    @Test
    public void testInvalidPassword() {
        assertFalse(loginSystem.checkPasswordComplexity("pass"));        // too short
        assertFalse(loginSystem.checkPasswordComplexity("password"));    // no capital/number/special
        assertFalse(loginSystem.checkPasswordComplexity("Password"));    // no number/special
        assertFalse(loginSystem.checkPasswordComplexity("Password1"));   // no special char
        assertFalse(loginSystem.checkPasswordComplexity("password1!"));  // no capital
    }
    
    @Test
    public void testValidPhoneNumber() {
        assertTrue(loginSystem.checkCellPhoneNumber("+27123456789"));
        assertTrue(loginSystem.checkCellPhoneNumber("+27631234567"));
    }
    
    @Test
    public void testInvalidPhoneNumber() {
        assertFalse(loginSystem.checkCellPhoneNumber("0712345678"));     // no +27
        assertFalse(loginSystem.checkCellPhoneNumber("+2712345"));       // too short
        assertFalse(loginSystem.checkCellPhoneNumber("+271234567890"));  // too long
        assertFalse(loginSystem.checkCellPhoneNumber("27123456789"));    // missing +
    }
    
    @Test
    public void testSuccessfulRegistration() {
        String result = loginSystem.registerUser(
            "John", 
            "Doe", 
            "john_", 
            "Password1!", 
            "+27123456789"
        );
        
        assertTrue(result.contains("successful"));
    }
    
    @Test
    public void testRegistrationWithInvalidUsername() {
        String result = loginSystem.registerUser(
            "John", 
            "Doe", 
            "john",           // invalid - no underscore
            "Password1!", 
            "+27123456789"
        );
        
        assertTrue(result.contains("not correctly formatted"));
    }
    
    @Test
    public void testDuplicateUsername() {
        // Register first user
        loginSystem.registerUser("John", "Doe", "test_", "Password1!", "+27123456789");
        
        // Try to register with same username
        String result = loginSystem.registerUser(
            "Jane", 
            "Smith", 
            "test_",          // same username
            "Password2!", 
            "+27987654321"
        );
        
        assertTrue(result.contains("already exists"));
    }
    
    @Test
    public void testSuccessfulLogin() {
        // Register a user first
        loginSystem.registerUser("Test", "User", "test_", "Password1!", "+27123456789");
        
        // Try to login
        String result = loginSystem.returnLoginStatus("test_", "Password1!");
        
        assertTrue(result.contains("Welcome"));
    }
    
    @Test
    public void testLoginWithWrongPassword() {
        // Register a user first
        loginSystem.registerUser("Test", "User", "test_", "Password1!", "+27123456789");
        
        // Try to login with wrong password
        String result = loginSystem.returnLoginStatus("test_", "WrongPass1!");
        
        assertTrue(result.contains("incorrect") || result.contains("Invalid"));
    }
    
    @Test
    public void testLoginWithNonExistentUser() {
        // Try to login without registering
        String result = loginSystem.returnLoginStatus("fakeuser_", "Password1!");
        
        assertTrue(result.contains("incorrect") || result.contains("Invalid"));
    }
}
