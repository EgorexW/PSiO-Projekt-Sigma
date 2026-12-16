package Animal;

abstract public class FarmAnimal extends Animal {

    /*Nazwy składowych i klas są karkołomne jak gwint, poźniej się poprawi najwyżej*/

    private boolean trained;
    private Collar col = null;

    public FarmAnimal(char sex, String breed, int age, boolean vaccinated, boolean alive, boolean trained) {
        super(sex, breed, age, vaccinated, alive);
        this.trained = trained;
    }

    public boolean getTrained() {
        return this.trained;
    }

    public void setTrained(boolean trained) {
        this.trained = trained;
    }

    public void buyCollar(Collar collar) {
        col = collar;
    }

    public void buyCollar(String colour, String brand, double diameter, double price) {
        col = new Collar(colour, brand, diameter, price);
    }

    public Collar getCol() {
        return col;
    }

    public boolean shouldBePutDown(){
        if(getAge()>20){
            return true;
        }
        else return false;
    }

    @Override
    public void getStan() {

        System.out.println("ZWIERZE HODOWLANE");
        super.getStan();
        System.out.println("Czy wytresowany: "+getTrained());
    }
}
