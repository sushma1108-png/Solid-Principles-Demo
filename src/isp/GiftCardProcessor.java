package isp;

public class GiftCardProcessor implements PaymentCollector {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " via gift card.");
    }
}
