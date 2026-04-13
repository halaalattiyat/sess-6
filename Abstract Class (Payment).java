package payments;

public abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public abstract void pay();

    public String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }
}