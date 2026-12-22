package dip;
import isp.PaymentCollector;
import ocp.DiscountStrategy;
import srp.EmailNotifier;
import srp.Order;
import srp.OrderRepository;

public class OrderProcessor {
    private final PaymentCollector paymentCollector;
    private final OrderRepository repository;
    private final EmailNotifier notifier;
    public OrderProcessor(
            PaymentCollector paymentCollector,
            OrderRepository repository,
            EmailNotifier notifier) {
        this.paymentCollector = paymentCollector;
        this.repository = repository;
        this.notifier = notifier;
    }
    public void process(Order order, DiscountStrategy discount) {
        double finalAmount = discount.apply(order.getAmount());
        paymentCollector.pay(finalAmount);
        repository.save(order);
        notifier.sendConfirmation(order);
    }
}
