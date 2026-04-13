package payments;

public class CashPayment extends Payment {

    public CashPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Paid " + amount + " using Cash");
    }
}