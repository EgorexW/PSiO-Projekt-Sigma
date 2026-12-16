package Animal;
abstract public class Animal {

    private char sex;
    private String breed;
    private int age;
    private boolean vaccinated;
    private boolean alive;

    public Animal(char sex, String breed, int age, boolean vaccinated, boolean alive){
        this.sex= sex;
        this.breed = breed;
        this.age =age;
        this.vaccinated =vaccinated;
        this.alive = alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setVaccinated(boolean vaccinated) {
        this.vaccinated = vaccinated;
    }

    public void setSex(char sex){
        this.sex = sex;
    }

    public void setAge(int age){
        this.age = age;
    }
    public void setBreed(String breed){
        this.breed = breed;
    }

    public char getSex() {
        return sex;
    }

    public String getBreed() {
        return breed;
    }

    public int getAge() {
        return age;
    }

    public boolean isVaccinated() {
        return vaccinated;
    }

    public void getStan(){

        System.out.println("Plec: " + getSex());
        System.out.println("Rasa: " + getBreed());
        System.out.println("Wiek: " + getAge());
        System.out.println("Czy szczepiony: "+ isVaccinated());
        System.out.println("Czy żywy: "+ isAlive());
    }

    public void putAnimalDown(){
        Veterinarian.putDown(this);
    }

    public void vaccinateAnimal(){
        Veterinarian.vaccinate(this);
    }

    public void deleteAnimal(Animal a){

    }

    abstract public boolean shouldBePutDown();
}
