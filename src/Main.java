import dip.OrderProcessor;
import isp.CreditCardProcessor;
import isp.GiftCardProcessor;
import isp.PaymentCollector;
import lsp.Deliverable;
import lsp.PaidOrder;
import lsp.PromotionalGift;
import ocp.DiscountStrategy;
import ocp.PercentageDiscount;
import srp.EmailNotifier;
import srp.Order;
import srp.OrderRepository;
public class Main {
    public static void main(String[] args) {
        // SRP + OCP + ISP + DIP working together
        Order order = new Order("ORD-101", 100.0);
        DiscountStrategy discount = new PercentageDiscount(0.10);
        PaymentCollector payment = new CreditCardProcessor();
        OrderRepository repository = new OrderRepository();
        EmailNotifier notifier = new EmailNotifier();

        OrderProcessor processor = new OrderProcessor(payment, repository, notifier);
        processor.process(order, discount);

        System.out.println("---");

        // Swapping payment method (ISP / DIP)
        PaymentCollector giftCard = new GiftCardProcessor();
        OrderProcessor giftProcessor = new OrderProcessor(giftCard, repository, notifier);
        giftProcessor.process(new Order("ORD-102", 50.0), amount -> amount);

        System.out.println("---");

        // LSP: both subtypes work safely as Deliverable
        Deliverable paid = new PaidOrder();
        Deliverable gift = new PromotionalGift();
        paid.ship();
        gift.ship();
    }
}
