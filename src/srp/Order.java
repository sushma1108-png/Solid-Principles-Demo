package srp;

public class Order {
    private final String id;
    private final double amount;
    public Order(String id, double amount) {
        this.id = id;
        this.amount = amount;
    }
    public String getId() { return id; }
    public double getAmount() { return amount; }
}
// Single responisibility package - A class should have only one reason to change