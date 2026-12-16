package Clients;

import Clients.Orders.OrderType;
import Crops.CropType;

public class ClientsDemo {
    public static void main(String[] args) {
        ClientsManager manager = new ClientsManager();

        IndividualClient jan = new IndividualClient("C1", "Jan", "Kowalski", 5000.0, 12.0, 10.0, 15.0);
        jan.setCropType(CropType.PSZENICA);
        System.out.println("Jan (25 units limit): " + jan.placeOrder(OrderType.CROP, CropType.PSZENICA.name(), 25, 40.0));
        System.out.println("Jan (10 units, no discount): " + jan.placeOrder(OrderType.CROP, CropType.PSZENICA.name(), 10, 40.0));
        jan.activateLoyaltyProgram();
        System.out.println("Jan (10 units, 5% loyalty discount): " + jan.placeOrder(OrderType.CROP, CropType.OWIES.name(), 10, 40.0));

        BusinessClient agroPol = new BusinessClient("C2", "Anna", "Nowak", "AgroPol", "1234567890", 50000.0, 150.0, 40.0, 60.0);
        System.out.println("AgroPol (60 units, 10% wholesale discount): " + agroPol.placeOrder(OrderType.CROP, CropType.KUKURYDZA.name(), 60, 40.0));
        agroPol.upgradeToVip();
        System.out.println("AgroPol (5 cows, 15% VIP discount): " + agroPol.placeOrder(OrderType.ANIMAL, "Cow", 5, 250.0));

        IndividualClient piotr = new IndividualClient("C3", "Piotr", "Adamski", 12000.0, 35.0, 20.0, 25.0);

        manager.addClient(jan);
        manager.addClient(agroPol);
        manager.addClient(piotr);

        System.out.println("\nAlphabetically:");
        manager.getClientsSortedByName()
                .forEach(c -> System.out.println(c.getLastName() + " " + c.getFirstName()));

        System.out.println("\nBy budget descending:");
        manager.getClientsSortedByBudgetDescending()
                .forEach(c -> System.out.println(c.getFullName() + ": " + c.getBudget()));

        System.out.println("\nBy order count descending:");
        manager.getClientsSortedByOrderCountDescending()
                .forEach(c -> System.out.println(c.getFullName() + ": " + c.getOrders().size() + " orders"));
    }
}