package lsp;

public class PromotionalGift  implements Deliverable{
    @Override
    public void ship() {
        System.out.println("Shipping free promotional gift.");
    }
}
