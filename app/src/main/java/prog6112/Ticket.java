package prog6112;

public class Ticket {
    private String movieName;
    private double basePrice;

    public Ticket(String movieName, double basePrice) {
        this.movieName = movieName;
        this.basePrice = basePrice;
    }

    public String getMovieName() {
        return movieName;
    }

    public double getPrice() {
        return basePrice;
    }
}
