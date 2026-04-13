package payments;

public class EWalletPayment extends Payment {
    private String walletId;

    public EWalletPayment(double amount, String walletId) {
        super(amount);
        this.walletId = walletId;
    }

    public void pay() {
        System.out.println("Paid " + amount + " using E-Wallet: " + walletId);
    }
}