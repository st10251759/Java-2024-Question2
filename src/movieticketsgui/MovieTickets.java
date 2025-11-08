
package movieticketsgui;

/**
 * Implementation class for movie ticket operations
 * Handles calculations and validation logic
 */
public class MovieTickets implements IMovieTickets {
    
    // VAT rate constant set to 14%
    private static final double VAT_RATE = 0.14;
    
    /**
     * Calculates the total ticket price including VAT
     * @param numberOfTickets The number of tickets purchased
     * @param ticketPrice The price per ticket
     * @return The total price including 14% VAT
     */
    @Override
    public double CalculateTotalTicketPrice(int numberOfTickets, double ticketPrice) {
        // Calculate base price
        double basePrice = numberOfTickets * ticketPrice;
        // Add VAT to get total price
        double totalPrice = basePrice + (basePrice * VAT_RATE);
        return totalPrice;
    }
    
    /**
     * Validates the movie ticket data
     * Checks if movie name is not empty and values are greater than zero
     * @param movieTicketData The data object containing ticket information
     * @return true if all validation rules pass, false otherwise
     */
    @Override
    public boolean ValidateData(MovieTicketData movieTicketData) {
        // Check if movie name is empty or null
        if (movieTicketData.getMovieName() == null || 
            movieTicketData.getMovieName().trim().isEmpty()) {
            return false;
        }
        
        // Check if ticket price is less than or equal to zero
        if (movieTicketData.getTicketPrice() <= 0) {
            return false;
        }
        
        // Check if number of tickets is less than or equal to zero
        if (movieTicketData.getNumberOfTickets() <= 0) {
            return false;
        }
        
        // All validation checks passed
        return true;
    }
}