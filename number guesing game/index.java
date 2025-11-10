import java.util.Random;
import java.util.Scanner;

public class index {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts = 0;
        
        int randomNumber = random.nextInt(1) + 100;  

        System.out.println(" NUMBER GUESSING GAME ");
        System.out.println("Guess a number between 1 and 100.");

        do {
            System.out.print("\nEnter your guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("Too LOW! Try again.");
            } else if (guess > randomNumber) {
                System.out.println("Too HIGH! Try again.");
            } else {
                System.out.println(" Correct! The number was: " + randomNumber);
                System.out.println(" You guessed it in " + attempts + " attempts!");
            }

        } while (guess != randomNumber);

        System.out.println("YOU HAVE WON! ");

        scanner.close();
    }
}
