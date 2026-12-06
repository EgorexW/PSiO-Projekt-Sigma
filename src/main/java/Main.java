public class Main {

    public static void main(String[] args){

        Enclosure enclosure = new Enclosure(3);
        Dog dog1 =new Dog('M', "Owczarek niemiecki", 4, false, true, true, "Pasterski");
        Dog dog2 =new Dog('F', "Borzoj", 3, true, true, true, "Myślwiski");
        Bovine cow = new Bovine('F', "Polska czerwona", 15, true, true, 100, false);

        enclosure.addAnimal(dog1);
        enclosure.addAnimal(dog2);
        enclosure.addAnimal(cow);
        enclosure.getStan();

        Collar col1 = new Collar("Czerwona", "BCH", 30, 167);
        Collar col2 = new Collar("Niebieska", "NFZ", 45, 500);

        dog1.buyCollar(col1);
        dog2.buyCollar(col2);

        enclosure.getStan();

        dog1.vaccinateAnimal();
        dog2.vaccinateAnimal();
        cow.putAnimalDown();
        enclosure.getStan();
        enclosure.buryBodies();
        enclosure.getStan();
    }
}
