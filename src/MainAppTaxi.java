public class MainAppTaxi {
    public static void main(String[] args) {
        TaxiTicket ticket = new TaxiTicket("Alice", "Downtown", "Airport", 50.0, 30.0, 60.0);

        ticket.detailedInfo();

        ticket.CheckStatus();

        ticket.DisplayRoute();
        ticket.DisplayEstimatedDuration();

        ticket.sLowDown(20);
        ticket.speedUP(15);
    }
}
