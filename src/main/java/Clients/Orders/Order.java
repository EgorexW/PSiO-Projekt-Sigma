package Clients.Orders;

public class Order {
    private final OrderType type;
    private final String itemName;
    private final int quantity;
    private final double totalPrice;

    public Order(OrderType type, String itemName, int quantity, double totalPrice) {
        this.type = type;
        this.itemName = itemName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public OrderType getType() {
        return type;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    @Override
    public String toString() {
        return "Order{" +
                "type=" + type +
                ", itemName='" + itemName + '\'' +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                '}';
    }
}