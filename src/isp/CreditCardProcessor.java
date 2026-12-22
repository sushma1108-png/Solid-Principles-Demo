package isp;

public class CreditCardProcessor  implements PaymentCollector, Refundable{
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " via credit card.");
    }
    @Override
    public void refund(double amount) {
        System.out.println("Refunded $" + amount + " to credit card.");
    }
}
