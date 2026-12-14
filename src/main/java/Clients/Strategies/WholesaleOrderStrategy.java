package Clients.Strategies;

public class WholesaleOrderStrategy implements OrderStrategy {
    private static final int BULK_THRESHOLD = 50;
    private static final double BULK_DISCOUNT = 0.9;

    @Override
    public boolean canOrder(int quantity) {
        return true;
    }

    @Override
    public double calculatePrice(int quantity, double unitPrice) {
        double basePrice = quantity * unitPrice;
        return quantity >= BULK_THRESHOLD ? basePrice * BULK_DISCOUNT : basePrice;
    }
}