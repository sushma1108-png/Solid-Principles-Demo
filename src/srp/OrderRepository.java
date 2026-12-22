package srp;

public class OrderRepository {
    public void save(Order order) {
        System.out.println("Saving order " + order.getId() + " to database.");
    }
}
// persistence only