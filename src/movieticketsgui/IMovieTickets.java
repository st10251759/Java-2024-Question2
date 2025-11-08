
package movieticketsgui;

/**
 * Interface for movie ticket operations
 * Defines methods for calculating prices and validating data
 */
public interface IMovieTickets {
    
    /**
     * Calculates the total ticket price including VAT
     * @param numberOfTickets The number of tickets purchased
     * @param ticketPrice The price per ticket
     * @return The total price including 14% VAT
     */
    double CalculateTotalTicketPrice(int numberOfTickets, double ticketPrice);
    
    /**
     * Validates the movie ticket data
     * @param movieTicketData The data object containing ticket information
     * @return true if data is valid, false otherwise
     */
    boolean ValidateData(MovieTicketData movieTicketData);
}