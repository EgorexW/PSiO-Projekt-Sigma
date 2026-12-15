package Clients.Strategies;

public class RetailOrderStrategy implements OrderStrategy {
    private static final int MAX_RETAIL_QUANTITY = 20;

    @Override
    public boolean canOrder(int quantity) {
        return quantity <= MAX_RETAIL_QUANTITY;
    }

    @Override
    public double calculatePrice(int quantity, double unitPrice) {
        return quantity * unitPrice;
    }
}