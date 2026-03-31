import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

class GameloseException extends Exception {
    public GameloseException(String message) {
        super(message);
    }
}

public class GuessingGame {
    public static void main(String[] args) {
        Random rand = new Random();
        int randomNumber = rand.nextInt(100) + 1;
        Scanner scan = new Scanner(System.in);
        int attempts = 3;

        System.out.println("Welcome to number guess game!");
        System.out.println("Guess number between 1 - 100");

        for (int i = 1; i <= attempts; i++) {
            try {
                System.out.println("Attempt " + i + ": Enter your guess");
                int guess = scan.nextInt();
                if (guess > randomNumber) {
                    System.out.println("The number you guessed is too high");
                } else if (guess < randomNumber) {
                    System.out.println("The number you guessed is too low");
                } else {
                    System.out.println("You guessed right!");
                    scan.close();
                    return;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input, please enter only number");
                scan.nextLine();
            }
        }
        try {
            throw new GameloseException("You lost the game");
        } catch (GameloseException e) {
            System.out.println(e.getMessage());
            System.out.println("The correct number was: " + randomNumber);
        }
        scan.close();
    }
}
