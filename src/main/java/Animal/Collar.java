package Animal;

public class Collar {

    public String colour;
    public String brand;
    public double diameter;
    public double price;


    public Collar(String colour, String brand, double diameter, double price){
        this.colour=colour;
        this.brand=brand;
        this.diameter=diameter;
        this.price=price;
    }


    public double getDiameter() {
        return diameter;
    }

    public double getPrice() {
        return price;
    }

    public String getBrand() {
        return brand;
    }

    public String getColour() {
        return colour;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void getStan(){
        System.out.println("OBROŻA");
        System.out.println("Marka: "+getBrand());
        System.out.println("Cena: "+getPrice());
        System.out.println("Kolor: "+getColour());
        System.out.println("Srednica: "+ getDiameter());
    }
}
