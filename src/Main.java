
public class Main {
    public static void main(String[] args) {

        // Polymorphism = "POLY" = "MANY"
        //                "MORPH" = "SHAPE"
        //                  Object can identify as other objects.
        //                  Objects can be treated as objects of a common superclass.

        Bike bike = new Bike();
        Car car = new Car();
        Boat boat = new Boat();

        Vehicle[] vehicles = {bike, car, boat};

        for(Vehicle vehicle : vehicles){
            vehicle.go();
            System.out.println(vehicle);
        }







    }
}
//
//