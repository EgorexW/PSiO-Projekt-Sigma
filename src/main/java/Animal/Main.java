package Animal;

public class Main {

    public static void main(String[] args){

        Enclosure enclosure = new Enclosure();
        Dog dog1 =new Dog('M', "Owczarek niemiecki", 4, false, true, true, "Pasterski");
        Dog dog2 =new Dog('F', "Borzoj", 3, true, true, true, "Myślwiski");
        Bovine cow1 = new Bovine('F', "Polska czerwona", 15, true, true, 100, true);
        Bovine cow2 = new Bovine('F', "Holsztyńsko-fryzyjska", 11, true, true, 100, true);
        Bovine cow3 = new Bovine('F', "Holsztyńsko-fryzyjska", 11, true, true, 100, true);
        Bovine cow4 = new Bovine('M', "Simentalska", 12, true, true, 150, true);
        Bovine cow5 = new Bovine('M', "Simentalska", 12, true, true, 150, true);

        enclosure.addAnimal(dog1);
        enclosure.addAnimal(dog2);
        enclosure.addAnimal(cow1);
        enclosure.addAnimal(cow2);
        enclosure.addAnimal(cow3);
        enclosure.addAnimal(cow4);
        enclosure.addAnimal(cow5);
        enclosure.getStan();

        Collar col1 = new Collar("Czerwona", "BCH", 30, 167);
        Collar col2 = new Collar("Niebieska", "NFZ", 45, 500);

        dog1.buyCollar(col1);
        dog2.buyCollar(col2);

        enclosure.getStan();

        dog1.vaccinateAnimal();
        dog2.vaccinateAnimal();
        cow1.putAnimalDown();
        enclosure.getStan();
        enclosure.buryBodies();
        enclosure.getStan();

        cow2.setMethod(new SlaughterMethod1());
        cow2.proceedWithSlaughter();

        cow3.setMethod(new SlaughterMethod2());
        cow3.proceedWithSlaughter();

        cow4.setMethod(new SlaughterMethod1());
        cow4.proceedWithSlaughter();

        cow5.setMethod(new SlaughterMethod2());
        cow5.proceedWithSlaughter();

        enclosure.getStan();


    }
}
