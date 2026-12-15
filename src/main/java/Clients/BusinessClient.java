package Clients;

import Clients.Strategies.VipWholesaleOrderStrategy;
import Clients.Strategies.WholesaleOrderStrategy;

public class BusinessClient extends Client {
    private String companyName;
    private final String nip;

    public BusinessClient(String id, String firstName, String lastName, String companyName, String nip,
                          double budget, double fieldArea, double fieldX, double fieldY) {
        super(id, firstName, lastName, budget, fieldArea, fieldX, fieldY, new WholesaleOrderStrategy());
        this.companyName = companyName;
        this.nip = nip;
    }

    public void upgradeToVip() {
        setOrderStrategy(new VipWholesaleOrderStrategy());
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getNip() {
        return nip;
    }

    @Override
    public String toString() {
        return "BusinessClient{" +
                "companyName='" + companyName + '\'' +
                ", nip='" + nip + '\'' +
                ", details=" + super.toString() +
                '}';
    }
}