package prog6112;

public class SeniorTicket extends Ticket {
    private double discountPercentage = 30.00;

    public SeniorTicket(String movieName, double basePrice, double discountPercentage) {
        super(movieName, basePrice);
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double getPrice() {
        double basePrice = super.getPrice();
        return basePrice - (basePrice * discountPercentage / 100);
    }
}
