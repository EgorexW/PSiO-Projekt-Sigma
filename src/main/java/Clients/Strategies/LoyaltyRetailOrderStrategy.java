package Clients.Strategies;

public class LoyaltyRetailOrderStrategy extends RetailOrderStrategy {
    private static final double LOYALTY_DISCOUNT = 0.95;

    @Override
    public double calculatePrice(int quantity, double unitPrice) {
        return super.calculatePrice(quantity, unitPrice) * LOYALTY_DISCOUNT;
    }
}