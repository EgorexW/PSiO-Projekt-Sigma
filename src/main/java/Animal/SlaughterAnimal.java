package Animal;

abstract public class SlaughterAnimal extends Animal{

    /*nazwa klasy za bardzo mi nie leży */

    private double amount;
    private SlaughterMethod method;

    public SlaughterAnimal(char sex, String breed, int age, boolean vaccinated, boolean alive, double amount){
        super(sex, breed, age, vaccinated, alive);
        this.amount=amount;

    }

    public void setMethod(SlaughterMethod method){
        this.method=method;
    }

    public double getAmount() {
        return this.amount;
    }

    public void setAmount(){
        this.amount=amount;
    }

    @Override
    public void getStan() {
        System.out.println("ZWIERZĘ NA UBÓJ");
        super.getStan();
        System.out.println("Ilość mięsa: " + getAmount());
    }

    public boolean shouldBePutDown(){
        if(getAge()>10){
            return true;
        }
        else return false;
    }

    public void proceedWithSlaughter(){
        method.slaughterAnimal(this);
    }

}
