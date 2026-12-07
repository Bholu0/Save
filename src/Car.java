public class Car {

    String model = "Model";
    String name = "Bugatti";

    Car(String model, String name) {
        this.model = model;
        this.name = name;
    }

    void drive(){
        System.out.println("you drive " + this.model + " from " + this.name);
    }
}
//