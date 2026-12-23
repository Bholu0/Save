
public class Main {
    public static void main(String[] args) {

        // abstract = Used to define abstract classes and methods.
        //            Abstraction is the process of hiding implementation details
        //             and showing only the essential features.
        //             Abstract classes CAN'T be instantiated directly.
        //             Can contain 'abstract' methods (which must be implemented)
        //             Can contain 'concrete' methods (which are inherited)

        Circle circle = new Circle();
        Traingle traingle = new Traingle();

        circle.is();
        traingle.is();

        System.out.println(circle.iss());
        System.out.println(traingle.iss());

    }
}
//