import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        // Static keyword = Make a variable or methods belong to Class
        //                  rather than any specific object
        //                  Commanly used for utility methods or shared resources

       Friend friend1 = new Friend("Harry");
       Friend friend2 = new Friend("Lucia");
       Friend friend3 = new Friend("Walt");


       /*
       System.out.println(friend1.numOfFriend);
       System.out.println(friend2.numOfFriend);
       System.out.println(friend3.numOfFriend);
        */
        System.out.println(Friend.numOfFriend);

        Friend.allFriend();

        /*
        Math.round(2.99);

        Math math1 = new Math();
        math1.round(2.99);
         */




    }
}
//

























































