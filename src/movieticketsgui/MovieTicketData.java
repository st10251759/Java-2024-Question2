
package movieticketsgui;


/**
 * Data class to hold movie ticket information
 * Used for validation and processing
 */
public class MovieTicketData {
    private String movieName;
    private int numberOfTickets;
    private double ticketPrice;
    
    /**
     * Constructor to initialize movie ticket data
     * @param movieName The name of the movie
     * @param numberOfTickets The number of tickets
     * @param ticketPrice The price per ticket
     */
    public MovieTicketData(String movieName, int numberOfTickets, double ticketPrice) {
        this.movieName = movieName;
        this.numberOfTickets = numberOfTickets;
        this.ticketPrice = ticketPrice;
    }
    
    // Getter for movie name
    public String getMovieName() {
        return movieName;
    }
    
    // Getter for number of tickets
    public int getNumberOfTickets() {
        return numberOfTickets;
    }
    
    // Getter for ticket price
    public double getTicketPrice() {
        return ticketPrice;
    }
}
