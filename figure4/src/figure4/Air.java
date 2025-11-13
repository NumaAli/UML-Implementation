package figure4;

public class Air implements Shipping {
    @Override
    public double getCost(Order order) {
        return Math.max(25, order.getTotalWeight() * 4.0);
    }

    @Override
    public String getDate(Order order) {
        return "1-3 business days";
    }
}
