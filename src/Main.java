
public class Main {
    public static void main(String[] args) {

        // They help protect object data and add rules to accessing or modifying them
        // GETTERS = Methods that make field READABLE
        // SETTERS = Methods that make field WRITEABLE

        Car car = new Car("Asor", 2026, "v8");

        System.out.println(car.getName());
        System.out.println(car.getModel());
        System.out.println(car.getYear());

        car.setModel("V6");
        car.setYear(2025);

        System.out.println(car.getModel());
        System.out.println(car.getYear());



    }
}

//