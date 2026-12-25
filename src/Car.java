public class Car {

    // private final String model;
    private String model;
    private int year;
    private String name;

    Car(String name, int year, String model){
        this.name = name;
        this.year = year;
        this.model = model;
    }

    String getName(){
       return this.name;
    }

    String getModel(){
       return this.model;
    }

    int getYear(){
        return this.year;
    }
    //String getYear(){
    //   return "$" + this.year;
    //}

   void setModel(String model){
         this.model = model;
    }

    void setName(String name){
        this.name = name;
    }
    void setYear(int year){
        this.year = year;
    }

}
