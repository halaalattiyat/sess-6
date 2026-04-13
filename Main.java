import payments.*;
import notifications.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Payment> payments = new ArrayList<>();

        payments.add(new CashPayment(100));
        payments.add(new EWalletPayment(200, "W123"));
        payments.add(new BankTransferPayment(300, "ACC456"));

        Notification notification = new EmailNotification(); // polymorphism

        for (Payment p : payments) {
            p.pay(); // polymorphism
            String txn = p.generateTransactionId();
            notification.send("Payment done. ID: " + txn);
        }
    }
}
