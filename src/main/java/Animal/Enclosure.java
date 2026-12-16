package Animal;

import java.util.ArrayList;
import java.util.Iterator;

public class Enclosure {



    private ArrayList<Animal> livestock;


    public Enclosure(){

        this.livestock= new ArrayList<>();
    }


    /*getter rozmiaru odpuścić?*/





    public void getStan(){
        System.out.println();
        System.out.println("ZAGRODA");
        System.out.println("Liczba zwierząt: "+ livestock.size());
        for(Animal a : livestock){
            System.out.println();
            a.getStan();
        }
    }

    public void deleteAnimal(Animal animal){
        for(Animal a : livestock){
            if(a==animal){
                livestock.remove(a);
                break;
            }
        }
    } /* można by jeszcze dać analogicze delete, ale dla jakiegoś parametru (imię?)*/


    public void deleteAll() {
        Iterator<Animal> iterator = livestock.iterator();
        while (iterator.hasNext()) {

                Animal animal = iterator.next();
                iterator.remove();


        }
    }

    public void buryBodies(){
        Iterator<Animal> iterator = livestock.iterator();
        while(iterator.hasNext()){
            {
                Animal animal = iterator.next();
                {
                    if(!animal.isAlive()){
                        iterator.remove();
                    }
                }

            }
        }
    }
    public void addAnimal(Animal animal){
        livestock.add(animal);
    }

}
