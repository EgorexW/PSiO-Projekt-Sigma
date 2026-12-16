package Animal;

public class SlaughterMethod2 implements SlaughterMethod {
    public void slaughterAnimal(SlaughterAnimal animal){

        if(!animal.isAlive()){
            System.out.println("Zwierzę już jest martwe, nie ubijemy");
        } else if(!animal.isVaccinated()){
            System.out.println("Zwierzę niezaszczepione, nie ubijemy");
        } else if(animal.getAge()>10){
            System.out.println("Zwierzę za stare, nie ubijemy");
        } else if(animal.getAge()<5){
            System.out.println("Zwierzę za młode, nie ubijemy");
        } else if(animal.getAmount()<100){
            System.out.println("Zwierzę nie dostarczy wystarczającej ilości mięsa, nie ubijemy");
        } else {
            animal.putAnimalDown();
            System.out.println("Zwierzę zostało ubite");
        }
        System.out.println();
    }

}
