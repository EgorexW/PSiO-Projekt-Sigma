

public class Enclosure {


    private int howManyAnimals;
    private Animal[] livestock;


    public Enclosure(int howManyAnimals){
        this.howManyAnimals=howManyAnimals;
        this.livestock= new Animal[howManyAnimals];
    }

    public int getHowManyAnimals() {
        return howManyAnimals;
    }

    public void getStan(){
        System.out.println();
        System.out.println("ZAGRODA");
        System.out.println("Liczba zwierząt: "+getHowManyAnimals());
        for(int i = 0; i< livestock.length; i++){
            System.out.println();
            if(livestock[i]==null)
            {
                System.out.println();
                System.out.println("Brak zwierzęcia!");
            }
            else livestock[i].getStan();
        }
    }

    public void deleteAnimal(Animal animal){
        for(int i=0; i< livestock.length; i++){
            if(livestock[i]==animal){
                livestock[i]=null;
                break;
            }
        }
    } /* można by jeszcze dać analogicze delete, ale dla jakiegoś parametru (imię?)*/


    public void deleteAll(){
        for(int i=0; i<livestock.length; i++){
            livestock[i]=null;
        }
    }

    public void buryBodies(){
        for(int i =0; i< livestock.length; i++){
            if(!livestock[i].isAlive()){
                livestock[i]=null;
            }
        }
    }
    public void addAnimal(Animal animal){
        for(int i =0; i< livestock.length; i++ ){
            if(livestock[i]==null){
                livestock[i]=animal;
                break;
            }
        }
    }

}
