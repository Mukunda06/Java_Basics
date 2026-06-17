abstract class Payment {
    double amount;
    Payment(double amount) {
        this.amount = amount;
    }
    abstract void processPayment();
}
class UPI extends Payment {
    UPI(double amount) {
        super(amount);
    }
    void processPayment() {
        System.out.println("UPI Payment of Rs." + amount + " processed successfully.");
    }
}
class CreditCard extends Payment {

    CreditCard(double amount) {
        super(amount);
    }
    void processPayment() {
        System.out.println("Credit Card Payment of Rs." + amount + " processed successfully.");
    }
}
class NetBanking extends Payment {

    NetBanking(double amount) {
        super(amount);
    }
    void processPayment() {
        System.out.println("Net Banking Payment of Rs." + amount + " processed successfully.");
    }
}
public class PaymentProcessing {
    public static void main(String[] args) {

        Payment p1 = new UPI(5000);
        Payment p2 = new CreditCard(10000);
        Payment p3 = new NetBanking(7500);

        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}




