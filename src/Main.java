import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        // Overloaded Constructor = Allow a class to have multiple constructor
        //                          with different parameter list.
        //                          Enable us to initialized an object in various ways.

        Person person1 = new Person("Robert");
        Person person2 = new Person("Jack", "Jack123@gmail.com");
        Person person3 = new Person("Isika", "isika123@gamil.com", 22);

        System.out.println(person1.name);
        System.out.println(person1.email);
        System.out.println(person1.age);

        System.out.println(person2.name);
        System.out.println(person2.email);
        System.out.println(person2.age);

        System.out.println(person3.name);
        System.out.println(person3.email);
        System.out.println(person3.age);








    }
}
//
//


























































