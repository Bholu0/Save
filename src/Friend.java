public class Friend {

    String name = "Bholu alam";
    static int numOfFriend;

    Friend(String name){
        this.name = name;
        numOfFriend++;
    }
    static void allFriend(){

        System.out.println("Total number of friends are " + numOfFriend);
    }
}
