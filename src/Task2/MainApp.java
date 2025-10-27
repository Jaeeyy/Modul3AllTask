package Task2;
/**
 * MainApp is the entry point of the Taxi Ticket program.
 * It demonstrates how to create and use TaxiTicket objects.
 */
public class MainApp {
    /**Main Method runs the program
     *
     * @param args
     */
    public static void main(String[] args) {
        TaxiTicket ticket = new TaxiTicket(new TicketInfo("Alice", "Downtown", "Airport", 50.0), 30.0, 60.0);

        ticket.detailedInfo();

        ticket.CheckStatus();

        ticket.displayRoute();
        ticket.displayEstimatedDuration();

        ticket.sLowDown(20);
        ticket.speedUP(15);
    }
}
