public class Car {


    String name = "Buggati";
    String model = "M17";
    int year = 2025;
    String country = "Germany";
    boolean isRunning = true;

    void start(){
        System.out.println(isRunning);
        System.out.println("your car is running");
    }
    void stop(){
        System.out.println(isRunning = false);
        System.out.println("your car is not running");
    }

    Car(String name, String model, int a){
        this.name = name;
        this.model = model;
        this.year = a;

    }
}
//