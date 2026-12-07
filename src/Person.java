public class Person {

    String name = "jack";
    int age = 25;
    String email = "jack123@gmail.com";
    boolean hasCar = true;

    Person(String name){

        this.name = name;
        this.email = "Unprovided";
        this.age = 0;
    }
    Person(String name, String email){
        this.name = name;
        this.email = email;
        this.age = 0;
    }
    Person(String name, String email, int age){
        this.name = name;
        this.email = email;
        this.age = age;
    }
}
//