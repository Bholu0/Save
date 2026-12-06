import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int balance = 100;
        String[] symbols = {"🍎", "🍓", "🐲", "🍍", "🌲"};
        int bet;
        int payout;
        String[] row;
        String playAgain;

        System.out.println("**************");
        System.out.println("Welcome to java slot");
        System.out.println(("**************"));

        while (balance > 0) {
            System.out.println("your Balance: " + balance);
            System.out.print("Enter your bet: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            if(bet > balance){
                System.out.println("INSUFFICIENT FUNDS");
                continue;
            }
            else if(bet <= 0){
                System.out.println("Bet must be greater than 0");
                continue;
            }
            else{
                balance -= bet;
            }

                    System.out.println("Spinning");
                    row = betroll();
                    printrow(row);
                  payout = getPayout(row, bet);

                    if(payout > 0){
                        System.out.println("You won $" + payout);
                        balance += payout;
                    }
                    else{
                        System.out.println("Sorry you lost this round");
                    }

                    System.out.print("Do you want to play again? (Y/N): ");
                    playAgain = scanner.nextLine().toUpperCase();

                    if(!playAgain.equals("Y")){
                        break;
                    }
                }

        System.out.println("GAME OVER! Your final balance is $" + balance);

        scanner.close();
    }

    static String[] betroll() {

        Random random = new Random();

        String[] symbols = {"🍎", "🍓", "🐲", "🍍", "🌲"};
        String[] row = new String[3];

        for (int i = 0; i < 3; i++) {

            row[i] = symbols[random.nextInt(symbols.length)];

        }
        return row;
    }
    static void printrow(String[] row) {

        System.out.println(" " + String.join(" | ", row));

    }
    static int getPayout(String[] row, int bet) {

        if (row[0].equals(row[1]) && row[1].equals(row[2])) {

            return switch (row[0]){
                case "🍎" -> bet * 3;
                case "🍓" -> bet * 4;
                case "🐲" -> bet * 5;
                case "🍍" -> bet * 10;
                case "🌲" -> bet * 20;
                default -> 0;
            };
        } else if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🍎" -> bet * 2;
                case "🍓" -> bet * 3;
                case "🐲" -> bet * 4;
                case "🍍" -> bet * 5;
                case "🌲" -> bet * 10;
                default -> 0;
            };
        } else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍎" -> bet * 2;
                case "🍓" -> bet * 3;
                case "🐲" -> bet * 4;
                case "🍍" -> bet * 5;
                case "🌲" -> bet * 10;
                default -> 0;
            };
        }
        return 0;
    }
}
//




























































