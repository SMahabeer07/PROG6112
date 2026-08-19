package prog6112;

public class StudentTicket extends Ticket {
    private double discountPercentage = 35.00;

   @Override
   public double getPrice() {
        double basePrice = super.getPrice();
        return basePrice - (basePrice * discountPercentage / 100);
    }

    public StudentTicket(String movieName, double basePrice, double discountPercentage) {
        super(movieName, basePrice);
        this.discountPercentage = discountPercentage;
    }

}
