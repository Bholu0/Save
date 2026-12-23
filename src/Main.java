public class Main {
    public static void main(String[] args) {

        // Abstraction = Abstraction used to define abstract class and methods.
        //               Abstraction is the process of hide the implementation details
        //               and show only essential features;
        //               Abstract class cant be instantiated directly
        //               Can contain "Abstract" method (Which must be implemented)
        //               Can contain "concrete" method (Which is inherited)

        Circle circle = new Circle();
        Traingle traingle = new Traingle();

        circle.is();
        traingle.is();

        System.out.println(circle.iss());
        System.out.println(traingle.iss());




    }
}
