import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numberToGuess = random.nextInt(100) + 1;
        int maxAttempts = 7;
        int attempts = 0;
        boolean hasWon = false;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts.\n");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");

            // Check if input is valid integer
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number !");
                scanner.next(); // clear invalid input
                continue;
            }

            int userGuess = scanner.nextInt();
            attempts++;

            if (userGuess == numberToGuess) {
                hasWon = true;
                System.out.println(" Correct! You guessed the number in " + attempts + " attempts.");
                break;
            } else if (userGuess > numberToGuess) {
                System.out.println(" Too high!!");
            } else {
                System.out.println("Too low!!");
            }

            System.out.println("Attempts left: " + (maxAttempts - attempts) + "\n");
        }

        if (!hasWon) {
            System.out.println(" You've used all attempts!");
            System.out.println("The correct number was: " + numberToGuess);
        }

        scanner.close();
    }
}