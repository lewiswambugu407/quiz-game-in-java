import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        String[] questions = {
            "What is the main function of a router?",
            "Which part of the computer is considered the brain?",
            "What year was Facebook launched?"
        };

        String[][] options = {
            {"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing passwords"},
            {"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
            {"1. 2000", "2. 2004", "3. 2006", "4. 2008"}
        };

        int[] answers = {3, 1, 2};
        int score = 0;
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }
            System.out.print("Enter your guess: ");
            int guess = scanner.nextInt();

            if (guess == answers[i]) {
                System.out.println("CORRECT!");
                score++;
            } else {
                System.out.println("WRONG!");
            }
        }

        System.out.println("\nYour final score is: " + score + " out of " + questions.length);
        scanner.close();
    }
}