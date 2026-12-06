package Clients;

import java.util.ArrayList;
import java.util.List;

public class Client {
    private final String id;
    private String firstName;
    private String lastName;
    private double budget;
    private double fieldArea;
    private String cropType;
    private double fieldX;
    private double fieldY;
    private List<String> machines;
    private List<String> animals;
    private List<String> resources;

    public Client(String id, String firstName, String lastName, double budget, double fieldArea, double fieldX, double fieldY) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.budget = budget;
        this.fieldArea = fieldArea;
        this.cropType = "None";
        this.fieldX = fieldX;
        this.fieldY = fieldY;
        this.machines = new ArrayList<>();
        this.animals = new ArrayList<>();
        this.resources = new ArrayList<>();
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

    public String getCropType() {
        return cropType;
    }

    public void setCropType(String cropType) {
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
        return "Client{" +
                "id='" + id + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", budget=" + budget +
                ", fieldArea=" + fieldArea +
                ", cropType='" + cropType + '\'' +
                ", fieldX=" + fieldX +
                ", fieldY=" + fieldY +
                ", machines=" + machines +
                ", animals=" + animals +
                ", resources=" + resources +
                '}';
    }
}