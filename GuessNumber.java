import java.util.Random;
import java.util.Scanner;

public class GuessNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1; // number between 1 to 100
        int userGuess = 0;
        int attempts = 0;

        System.out.println("Welcome to Guess the Number Game!");
        System.out.println("I have chosen a number between 1 and 100.");

        while (userGuess != numberToGuess) {

            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();

            attempts++;

            if (userGuess < numberToGuess) 
            {
                System.out.println("Too low! Try again.");
            }

            else if (userGuess > numberToGuess) {
                System.out.println("Too high! Try again.");
            }

            else {
                System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
            }
        }

        sc.close();
    }
}