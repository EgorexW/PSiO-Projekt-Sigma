package Clients;

import Clients.Orders.Order;
import Clients.Orders.OrderType;
import Clients.Strategies.OrderStrategy;
import Crops.CropType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Client implements Comparable<Client> {
    private final String id;
    private String firstName;
    private String lastName;
    private double budget;
    private double fieldArea;
    private CropType cropType;
    private double fieldX;
    private double fieldY;
    private final List<String> machines;
    private final List<String> animals;
    private final List<String> resources;
    private final List<Order> orders;
    private OrderStrategy orderStrategy;

    protected Client(String id, String firstName, String lastName, double budget,
                     double fieldArea, double fieldX, double fieldY, OrderStrategy orderStrategy) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.budget = budget;
        this.fieldArea = fieldArea;
        this.cropType = null;
        this.fieldX = fieldX;
        this.fieldY = fieldY;
        this.machines = new ArrayList<>();
        this.animals = new ArrayList<>();
        this.resources = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.orderStrategy = orderStrategy;
    }

    @Override
    public int compareTo(Client other) {
        int lastNameComparison = this.lastName.compareToIgnoreCase(other.lastName);
        if (lastNameComparison != 0) {
            return lastNameComparison;
        }
        return this.firstName.compareToIgnoreCase(other.firstName);
    }

    public boolean placeOrder(OrderType type, String itemName, int quantity, double unitPrice) {
        if (type == null || itemName == null || itemName.isBlank() || quantity <= 0 || unitPrice < 0) {
            return false;
        }
        if (!orderStrategy.canOrder(quantity)) {
            return false;
        }

        double finalPrice = orderStrategy.calculatePrice(quantity, unitPrice);
        if (budget < finalPrice) {
            return false;
        }

        budget -= finalPrice;
        orders.add(new Order(type, itemName, quantity, finalPrice));
        return true;
    }

    protected void setOrderStrategy(OrderStrategy orderStrategy) {
        if (orderStrategy != null) {
            this.orderStrategy = orderStrategy;
        }
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    public void checkWeather() {
    }

    public void checkMachineCondition(String machine) {
    }

    public void addMachine(String machine) {
        machines.add(machine);
    }

    public void removeMachine(String machine) {
        machines.remove(machine);
    }

    public void addAnimal(String animal) {
        animals.add(animal);
    }

    public void removeAnimal(String animal) {
        animals.remove(animal);
    }

    public void addResource(String resource) {
        resources.add(resource);
    }

    public void removeResource(String resource) {
        resources.remove(resource);
    }

    public int getMachineCount() {
        return machines.size();
    }

    public int getAnimalCount() {
        return animals.size();
    }

    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getFieldArea() {
        return fieldArea;
    }

    public void setFieldArea(double fieldArea) {
        this.fieldArea = fieldArea;
    }

    public CropType getCropType() {
        return cropType;
    }

    public void setCropType(CropType cropType) {
        this.cropType = cropType;
    }

    public double getFieldX() {
        return fieldX;
    }

    public double getFieldY() {
        return fieldY;
    }

    public List<String> getMachines() {
        return machines;
    }

    public List<String> getAnimals() {
        return animals;
    }

    public List<String> getResources() {
        return resources;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "id='" + id + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", budget=" + budget +
                ", fieldArea=" + fieldArea +
                ", cropType=" + cropType +
                ", fieldX=" + fieldX +
                ", fieldY=" + fieldY +
                ", machines=" + machines +
                ", animals=" + animals +
                ", resources=" + resources +
                ", orders=" + orders +
                '}';
    }
}