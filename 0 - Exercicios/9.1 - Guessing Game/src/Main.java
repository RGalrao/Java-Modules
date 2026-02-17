import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Number guessing game
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts = 0;
        int min = 1;
        int max = 100;
        int randomNr = random.nextInt(min, max+1);

        System.out.println("The Number Guessing Game.");

        do {
            System.out.printf("Guess the number form %d to %d: ", min, max);
            guess = scanner.nextInt();
            attempts ++;

            if (guess < randomNr){
                System.out.println("Too LOW, guess again.");
            } else if (guess > randomNr) {
                System.out.println("Too HIGH, guess again.");
            }
            else {
                System.out.println("You guessed it!\nThe number was " + randomNr + ".\nTook you " + attempts + " attempts!");
            }
        }while(guess != randomNr);


        scanner.close();
    }
}
