package srp;

public class EmailNotifier {
    public void sendConfirmation(Order order) {
        System.out.println("Sending confirmation email for order " + order.getId());
    }
}
// notification only