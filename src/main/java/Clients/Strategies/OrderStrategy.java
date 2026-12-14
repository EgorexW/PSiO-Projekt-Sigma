package Clients.Strategies;

public interface OrderStrategy {
    boolean canOrder(int quantity);

    double calculatePrice(int quantity, double unitPrice);
}