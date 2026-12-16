package Animal;

public class SlaughterMethod1 implements SlaughterMethod {

    public void slaughterAnimal(SlaughterAnimal animal){

        if(animal.isVaccinated()&&animal.shouldBePutDown()&& animal.isAlive()){
            animal.putAnimalDown();
            System.out.println("Zwierze zostało ubite");
        }
        else System.out.println("Zwierze nie zostało ubite");
        System.out.println();
    }

}
