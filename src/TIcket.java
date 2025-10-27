public abstract class TIcket {
    public String PassengerName;
    public String StartLocation;
    public String destination;
    public double price;

    public TIcket(String PassengerName, String StartLocation, String destination, double price) {
        this.PassengerName = PassengerName;
        this.StartLocation = StartLocation;
        this.destination = destination;
        this.price = price;
    }

    public abstract void DisplayInfo();
}
