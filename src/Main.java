import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {


        /*
         Car car1 = new Car("M17", "bugatti");
        Car car2 = new Car("F68", "Fararri");
        Car car3 = new Car("M199", "Lamborgini");

        Car[] cars = {car1, car2, car3};

        for(Car car : cars){
            System.out.println(car);
            car.drive();
        }
         */
        Car car1 = new Car("M17", "bugatti");
        Car car2 = new Car("F68", "Fararri");
        Car car3 = new Car("M199", "Lamborgini");

        Car[] cars = {new Car("M17", "bugatti"),
                new Car("F68", "Fararri"),
                new Car("M199", "Lamborgini")};

        for(Car car : cars){
            car.model = "M17";
        }

        for (Car car : cars) {
            System.out.println(car);
            car.drive();

        }
    }
}
//


























































