package prog6112;

public class ChildTicket extends Ticket {
    private double discountPercentage = 50.00;

    public ChildTicket(String movieName, double basePrice){
        super(movieName, basePrice);
    }

    @Override
    public double getPrice(){
        double price = super.getPrice();
        return price - (price * discountPercentage / 100);
    }
}
