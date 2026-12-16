package Animal;

public class Bovine extends SlaughterAnimal {
/*klasa bardzo okrojona, resztę wraz z innymi klasami (Koty,Psy itp.) doda się potem) */
    boolean forSlaughter;

    public Bovine(char sex, String breed, int age, boolean vaccinated, boolean alive, double amount, boolean forSlaughter){
        super(sex, breed, age, alive, vaccinated, amount);
        this.forSlaughter = forSlaughter;
    }

    public boolean isMilked(){

        if(getSex()=='F'&&isVaccinated()){
            return true;
        }
        else return false;

    }

    public boolean isForSlaughter() {
        return forSlaughter;
    }

    @Override
    public void getStan() {

        System.out.println();
        System.out.println("KROWA");
        super.getStan();
        System.out.println("Czy na ubój: " + isForSlaughter());
        System.out.println("Czy doić: " + isMilked());
    }
}
