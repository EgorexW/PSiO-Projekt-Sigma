package Clients;

import Clients.Strategies.LoyaltyRetailOrderStrategy;
import Clients.Strategies.RetailOrderStrategy;

public class IndividualClient extends Client {
    public IndividualClient(String id, String firstName, String lastName, double budget,
                            double fieldArea, double fieldX, double fieldY) {
        super(id, firstName, lastName, budget, fieldArea, fieldX, fieldY, new RetailOrderStrategy());
    }

    public void activateLoyaltyProgram() {
        setOrderStrategy(new LoyaltyRetailOrderStrategy());
    }
}