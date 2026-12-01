import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

         /*
                "Which part of the computer is considered the brain?",
                "What year was Facebook launched?",
                "Who is known as the father of computers?",
                "What was the first programming language?"};


                {"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"},
                {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};

          */
        int ans;
        int[] answers = {2,3,4,5,};
        int score = 0;

        String[] questions = {"Which part of the computer is considered the brain?",
                "What year was Facebook launched?",
                "Who is known as the father of computers?",
                "What was the first programming language?"};

        String[][] options = {{"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                              {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                              {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"},
                              {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};


        for (int i = 0; i < questions.length; i++) {

            System.out.println(questions[i]);

            for(String option : options[i]){
                System.out.println(option);
            }

            System.out.println("Enter your option: ");
            ans = scanner.nextInt();

            if (ans == answers[i]){
                score++;
            }


            }
        System.out.println("your score is " + score);

            }
        }
        //


















































