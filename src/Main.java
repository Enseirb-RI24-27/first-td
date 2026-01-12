import human.Human;
import human.Shirt;
import human.Underwear;

public class Main {
    public static void main(String[] args) {
        Human bob = new Human("Bob");
        System.out.println(bob);
        bob.wear(new Underwear());
        bob.wear(new Shirt());
        System.out.println(bob);

        Human britney = new Human("Britney");
        System.out.println(britney);

        britney.harvest("Coeur");
        System.out.println(britney);
        britney.transplant(bob.harvest("Coeur"));


        System.out.println(britney);
        System.out.println(bob);

    }
}