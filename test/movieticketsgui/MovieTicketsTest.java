/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package movieticketsgui;

import org.junit.Test; 
import static org.junit.Assert.*;  

/**
 * Unit tests for the MovieTickets class
 * Tests calculation and validation functionality
 */
public class MovieTicketsTest {
    
    /**
     * Test to verify total ticket price calculation
     * Supplies number of tickets and price to check correct total
     */
    @Test
    public void testCalculateTotalTicketPrice_CalculatedSuccessfully() {
        // Create a MovieTickets object for testing
        MovieTickets tickets = new MovieTickets();
        
        // Test with 3 tickets at R 100 each
        int numberOfTickets = 3;
        double ticketPrice = 100.0;
        
        // Expected result: 3 * 100 = 300, plus 14% VAT = 300 * 1.14 = 342.0
        double expectedTotal = 342.0;
        
        // Call the method to calculate total price
        double actualTotal = tickets.CalculateTotalTicketPrice(numberOfTickets, ticketPrice);
        
        // Check if the calculated total matches expected total
        assertEquals("Total price calculation is incorrect", expectedTotal, actualTotal, 0.01);
    }
    
    /**
     * Test to verify data validation works correctly
     * Tests that invalid ticket price is detected
     */
    @Test
    public void testValidateData_InvalidTicketPrice() {
        // Create a MovieTickets object for testing
        MovieTickets tickets = new MovieTickets();
        
        // Create test data with invalid price (zero or less)
        MovieTicketData invalidData = new MovieTicketData("Napoleon", 3, 0);
        
        // Validate the data and expect false result
        boolean isValid = tickets.ValidateData(invalidData);
        
        // Check that validation correctly identifies invalid data
        assertFalse("Validation should fail for ticket price of zero", isValid);
    }
    
    /**
     * Additional test to verify validation of empty movie name
     */
    @Test
    public void testValidateData_EmptyMovieName() {
        // Create a MovieTickets object for testing
        MovieTickets tickets = new MovieTickets();
        
        // Create test data with empty movie name
        MovieTicketData invalidData = new MovieTicketData("", 3, 100.0);
        
        // Validate the data and expect false result
        boolean isValid = tickets.ValidateData(invalidData);
        
        // Check that validation correctly identifies empty movie name
        assertFalse("Validation should fail for empty movie name", isValid);
    }
    
    /**
     * Test to verify validation of invalid number of tickets
     */
    @Test
    public void testValidateData_InvalidNumberOfTickets() {
        // Create a MovieTickets object for testing
        MovieTickets tickets = new MovieTickets();
        
        // Create test data with invalid number of tickets
        MovieTicketData invalidData = new MovieTicketData("Oppenheimer", 0, 100.0);
        
        // Validate the data and expect false result
        boolean isValid = tickets.ValidateData(invalidData);
        
        // Check that validation correctly identifies invalid ticket count
        assertFalse("Validation should fail for zero tickets", isValid);
    }
}
