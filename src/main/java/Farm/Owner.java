package Farm;

public class Owner {
    private final String name;
    private double money;

    public Owner(String name) {
        this.name = name;
        this.money = 1000;
    }

    public String getName() {
        return name;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }
}
