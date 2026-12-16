package Animal;

public class Dog extends FarmAnimal {
     private String specialization; /* czy myśliwski, pasterski itp.*/

    public Dog(char sex, String breed, int age, boolean vaccinated, boolean alive, boolean trained, String specialization){

        super(sex, breed, age, vaccinated, alive, trained);
        this.specialization=specialization;




    }

    public String getSpecialization() {
        return this.specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public void getStan() {

        System.out.println();
        System.out.println("PIES");
        super.getStan();
        System.out.println("Typ: " + getSpecialization());
        if(getCol()!=null){
            System.out.println("Obroża: jest");
            getCol().getStan();
        }
        else System.out.println("Obroża: nie ma");
    }
}
