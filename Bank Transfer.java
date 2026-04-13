package payments;

public class BankTransferPayment extends Payment {
    private String bankAccount;

    public BankTransferPayment(double amount, String bankAccount) {
        super(amount);
        this.bankAccount = bankAccount;
    }

    public void pay() {
        System.out.println("Paid " + amount + " via Bank: " + bankAccount);
    }
}