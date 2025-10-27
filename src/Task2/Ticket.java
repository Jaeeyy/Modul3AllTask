package Task2;
/**
 * Ticket store passenger and route details.
 */
public abstract class Ticket {
    public String PassengerName;
    public String StartLocation;
    public String destination;
    public double Price;

    /**Constuctro for Ticket
     *
     * @param PassengerName
     * @param StartLocation
     * @param destination
     * @param price
     */
    public Ticket(String PassengerName, String StartLocation, String destination, double price) {
        this.PassengerName = PassengerName;
        this.StartLocation = StartLocation;
        this.destination = destination;
        this.Price = price;
    }

    /** to show the displayinfo for another file
     *
     */
    public abstract void displayInfo();
}
