import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        // ROCK PAPER SCISSORS
        // VARIABLES
        // GET CHOICE
        // get random choice comp
        // CHECK WIN CONDITIONS
        // PLAY AGAIN?
        // BYE

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String botChoice;
        String playAgain = "y";
        int score = 0;
        int runs = 0;

        System.out.println("ROCK PAPER SCISSORS GAME");

        do {
            //PLAYER CHOICE
            System.out.print("\nCHOOSE (rock - paper - scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") &&
                    !playerChoice.equals("r") &&
                    !playerChoice.equals("paper") &&
                    !playerChoice.equals("p") &&
                    !playerChoice.equals("scissors") &&
                    !playerChoice.equals("s")){
                System.out.println("\nINVALID CHOICE.");
                continue;
            }

            switch (playerChoice){
                case "r" -> playerChoice = "rock";
                case "p" -> playerChoice = "paper";
                case "s" -> playerChoice = "scissors";
            }

            //BOT CHOICE
            botChoice = choices[random.nextInt(3)];
            System.out.println("Bot Chose: " + botChoice + "\n");

            if (playerChoice.equals(botChoice)){
                System.out.println("TIED.\n");
            }
            else if (playerChoice.equals("rock") && botChoice.equals("scissors")) {
                System.out.println("YOU WIN!\n");
                score++;
            }
            else if (playerChoice.equals("paper") && botChoice.equals("rock")) {
                System.out.println("YOU WIN!\n");
                score++;
            }
            else if (playerChoice.equals("scissors") && botChoice.equals("paper")) {
                System.out.println("YOU WIN!\n");
                score++;
            }
            else {
                System.out.println("YOU LOST!\n");
            }

            runs++;

            do {
                System.out.print(" -> Play again? (y/n): ");
                playAgain = scanner.nextLine().toLowerCase();

                if (!playAgain.equals("y") && !playAgain.equals("n")) {
                    System.out.println("Invalid input. Please enter 'y' or 'n'.");
                }
            } while (!playAgain.equals("y") && !playAgain.equals("n"));


        } while (playAgain.equals("y"));

        int winRate = (score * 100) / runs;
        System.out.printf("\nYou won %d in %d.\n", score, runs);
        System.out.printf("Win rate: %d%%", winRate);
        System.out.println("\nGoodbye!");

        scanner.close();
    }
}
