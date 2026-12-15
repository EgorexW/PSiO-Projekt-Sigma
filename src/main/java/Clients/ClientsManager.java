package Clients;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ClientsManager {
    private final List<Client> clients = new ArrayList<>();

    public void addClient(Client client) {
        if (client != null) {
            clients.add(client);
        }
    }

    public List<Client> getClients() {
        return Collections.unmodifiableList(clients);
    }

    public List<Client> getClientsSortedByName() {
        List<Client> sorted = new ArrayList<>(clients);
        Collections.sort(sorted);
        return sorted;
    }

    public List<Client> getClientsSortedByBudgetDescending() {
        List<Client> sorted = new ArrayList<>(clients);
        sorted.sort(Comparator.comparingDouble(Client::getBudget).reversed());
        return sorted;
    }


    public List<Client> getClientsSortedByOrderCountDescending() {
        List<Client> sorted = new ArrayList<>(clients);
        sorted.sort(Comparator.comparingInt((Client c) -> c.getOrders().size()).reversed());
        return sorted;
    }
}