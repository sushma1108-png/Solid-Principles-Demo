package ocp;

public class CheckoutService {
    public double calculateFinalPrice(double amount, DiscountStrategy discount) {
        return discount.apply(amount);
    }
}
