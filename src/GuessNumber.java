import java.util.Scanner;
import java.util.Random;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int secret = rand.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("start of the game");

        while (guess != secret) {
            System.out.print("Guess a number: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < secret) {
                System.out.println("your number is smaller");
            } else if (guess > secret) {
                System.out.println("your number is larger");
            } else {
                System.out.println("nice-number on attempts: " + attempts);
            }
        }

        sc.close();
    }
}
