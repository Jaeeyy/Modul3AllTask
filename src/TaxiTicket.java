
public class TaxiTicket extends TIcket implements Operasional {
    public static final double TAX_RATE = 0.1;
    private double duration;
    private double speed;


    private static final double MIN_SPEED = 5;
    private static final double MAX_SPEED = 100;

    public TaxiTicket(String PassengerName, String StartLocation, String destination, double price, double duration, double speed) {
        super(PassengerName, StartLocation, destination, price);
        this.duration = duration;
        this.speed = speed;
    }

    @Override
    public void CheckStatus() {
        System.out.println("Your Taxi is heading to: " + destination);
    }

    @Override
    public void DisplayEstimatedDuration() {
        System.out.println("Estimated travel duration: " + duration + "minutes");
    }

    @Override
    public void DisplayRoute() {
        System.out.println("Route: " + StartLocation + "-> " + destination);
    }

    public void sLowDown(double speedRedcution) {
        speed -= speedRedcution;
        if (speed < MIN_SPEED)
            speed = MIN_SPEED;
        duration += speedRedcution = 0.5;
        System.out.println("Taxi slowed down! Current speed: " + speed + " km/h");
    }

    public void speedUP(double speedIncrease) {
        speed += speedIncrease;
        if (speed > MAX_SPEED)
            speed = MAX_SPEED;
        System.out.println("Taxi sped up! Current speed: " + speed + "km/h");
    }

    @Override
    public void DisplayInfo() {
        System.out.println("Passenger Name : " + PassengerName);
        System.out.println("Start Location: " + StartLocation);
        System.out.println("Destination: " + destination);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + calculatefinalprice());
    }

    private double calculatefinalprice() {
        return price + (price * TAX_RATE);
    }

    public void detailedInfo() {
        DisplayInfo();
        System.out.println("Duration: " + duration + "minutes");
        System.out.println("Speed: " + speed + "km/h");
    }

}




