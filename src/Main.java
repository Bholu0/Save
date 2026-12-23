
public class Main {
    public static void main(String[] args) {

        // Interface = A blueprint of a class that specifies a set of abstract method
        //             that implementing class must define.
        //             Support multi inheritance like behavior;

        Rabbit rabbit = new Rabbit();
        Hawk hawk = new Hawk();
        Fish fish = new Fish();

        rabbit.flee();
        fish.flee();
        hawk.flee();
        hawk.hunt();


    }
}
//