package Animal;

public class Veterinarian {

    public static void vaccinate(Animal a){
        System.out.println();
        if(!a.isVaccinated()){
            a.setVaccinated(true);
            System.out.println("Zaszczepiono zwierzę");
        }
        else System.out.println("Zwierzę nie potrzebuje szczepienia");
        System.out.println();
    }

    public static void putDown(Animal a){
        if(a.shouldBePutDown()){
            a.setAlive(false);
            System.out.println("Zwierzę zostało uśpione");
        } else System.out.println("Weterynarz nie udzielił zgody na uśpienie");
        System.out.println();
    }
}
