public class Hawk implements Predator, Prey {

    @Override
    public void flee(){
        System.out.println("Hawl is flying away ");
    }

    @Override
    public void hunt(){
        System.out.println("Hawk is hunting");
    }

}
