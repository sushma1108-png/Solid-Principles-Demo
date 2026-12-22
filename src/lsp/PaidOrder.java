package lsp;

public class PaidOrder  implements Deliverable, Chargeable {
    @Override
    public void charge() {
        System.out.println("Charging customer card.");
    }
    @Override
    public void ship() {
        System.out.println("Shipping paid order.");
    }
}
