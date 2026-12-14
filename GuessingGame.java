import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int min = 1;
        int max = 100;
        int secretNumber = random.nextInt(max - min + 1) + min; // random number from 1 to 100
        int attempts = 0;
        int guess = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between " + min + " and " + max + ".");

       
        while (guess != secretNumber) {
            System.out.print("Enter your guess: ");

           
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid whole number.");
                scanner.next(); // discard the invalid input
                continue;
            }

            guess = scanner.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Correct! You guessed it in " + attempts + " attempts.");
            }
        }

        scanner.close();
    }
}