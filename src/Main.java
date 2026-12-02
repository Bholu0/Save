import java.util.Scanner;
import java.util.Random;



public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int num = random.nextInt(0,3);
        String[] options = {"rock", "paper", "scissors"};
        String choice;
        String enter = "yes";

        do{
            System.out.println("rock, paper, scissors");


            System.out.print("Enter your move: ");
            choice = scanner.nextLine();

            System.out.println("Computer choice = " + options[num]);

            if(choice.equalsIgnoreCase(options[num])){
                System.out.println("tie");
            }
            else if((choice.equalsIgnoreCase("rock") && options[num].equalsIgnoreCase("scissors")) ||
                    (choice.equalsIgnoreCase("paper") && options[num].equalsIgnoreCase("rock")) ||
                    (choice.equalsIgnoreCase("scissors") && options[num].equalsIgnoreCase("paper"))) {
                System.out.println("win");
            }
            else{
                System.out.println("lose");
            }

            System.out.println("Do you want to playagain(yes/no)");
            enter = scanner.nextLine();

        }while(enter.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing");
    }
}
///





















































