package prog6112;

public class Premium3DTicket extends Ticket {

    private double surcharge = 50.00;
    private double premiumPrice;

    public Premium3DTicket(String movieName, double basePrice) {
        super(movieName, basePrice);
        this.premiumPrice = getPremium();
    }

    public double getPremium(){
        premiumPrice = super.getPrice() + surcharge;
        return premiumPrice;
    }
}
