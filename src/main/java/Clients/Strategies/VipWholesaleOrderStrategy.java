package Clients.Strategies;

public class VipWholesaleOrderStrategy extends WholesaleOrderStrategy {
    private static final double VIP_DISCOUNT = 0.85;

    @Override
    public double calculatePrice(int quantity, double unitPrice) {
        return quantity * unitPrice * VIP_DISCOUNT;
    }
}