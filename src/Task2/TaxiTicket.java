package Task2;
/**
 * TaxiTicket represents a taxi trip that includes a ticket,
 * distance, and current speed.
 */
public class TaxiTicket extends Ticket implements Operasional {
    public static final double TAX_RATE = 0.1;
    private double duration;
    private double speed;
    private static final double MIN_SPEED = 5;
    private static final double MAX_SPEED = 100;

    /**constructor
     *
     * @param ticketInfo
     * @param duration
     * @param speed
     */
    public TaxiTicket(TicketInfo ticketInfo, double duration, double speed) {
        super(ticketInfo.passengerName(), ticketInfo.startLocation(), ticketInfo.destination(), ticketInfo.price());
        this.duration = duration;
        this.speed = speed;
    }

    /**To check where the taxi is heading
     *
     */
    @Override
    public void CheckStatus() {
        System.out.println("Your Taxi is heading to: " + destination);
    }

    /** to show how much is the duration of the travel
     *
     */
    @Override
    public void displayEstimatedDuration() {
        System.out.println("Estimated travel duration: " + duration + "minutes");
    }

    /**Start location of the travel
     *
     */
    @Override
    public void displayRoute() {
        System.out.println("Route: " + StartLocation + "-> " + destination);
    }

    /** TRavel slowing down
     *
     * @param speedRedcution
     */
    public void sLowDown(double speedRedcution) {
        speed -= speedRedcution;
        if (speed < MIN_SPEED)
            speed = MIN_SPEED;
        duration += speedRedcution = 0.5;
        System.out.println("Taxi slowed down! Current speed: " + speed + " km/h");
    }

    /** travel going up in speed
     *
     * @param speedIncrease
     */
    public void speedUP(double speedIncrease) {
        speed += speedIncrease;
        if (speed > MAX_SPEED)
            speed = MAX_SPEED;
        System.out.println("Taxi sped up! Current speed: " + speed + "km/h");
    }

    /** shows the info of the ride
     *
     */
    @Override
    public void displayInfo() {
        System.out.println("Passenger Name : " + PassengerName);
        System.out.println("Start Location: " + StartLocation);
        System.out.println("Destination: " + destination);
        System.out.println("Price: " + Price);
        System.out.println("Final Price: " + (Price + CalculateFinalPrice()));
    }

    /** final price of the ride
     *
     * @return
     */
    private double CalculateFinalPrice() {
        return Price * TAX_RATE;
    }

    /** info of the travel speed
     *
     */
    public void detailedInfo() {
        displayInfo();
        System.out.println("Duration: " + duration + "minutes");
        System.out.println("Speed: " + speed + "km/h");
    }

}



