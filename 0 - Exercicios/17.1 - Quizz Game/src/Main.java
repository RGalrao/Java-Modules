import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        // JAVA QUIZ GAME
        // QUESTIONS ARRAY[]
        // OPTIONS ARRAY[]
        // VARIABLES
        // WELCOME MESSAGE
        // QUESTIONS LOOP
        //  options
        //  get guess
        //  check guess
        // DISPLAY SCORE

        String[] questions = {
                "What is the capital of France?",
                "How many continents are there on Earth?",
                "Which gas do plants absorb from the atmosphere?",
                "Which of these is a type of rock?",
                "Who wrote Romeo and Juliet?"
        };

        String[][] options = {
                {"1. Berlin","2. Madrid","3. Paris","4. Rome"},
                {"1. 5","2. 6","3. 7","4. 8"},
                {"1. Oxygen","2. Carbon Dioxide","3. Nitrogen","4. Helium"},
                {"1. Granite","2. Silk","3. Wool","4. Cotton"},
                {"1. Charles Dickens","2. William Shakespeare","3. Mark Twain","4. J.K. Rowling"},
        };

        int [] answers = {3,3,2,1,2};
        int score = 0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        System.out.println("WELCOME TO THE QUIZ GAME!");

        for (int i = 0; i < questions.length; i++){
            System.out.println(questions[i]); //prints the question at the index of i
            for (String option : options[i]){ // nested loop to display the options
                System.out.println(option);// prints the options[] from the row of the index of the question
            }
            System.out.print("-> Guess: ");
            guess = scanner.nextInt();
            if (guess == answers[i]){ // guess = to the answers[] element with the index i
                score ++;
                System.out.println("\nCORRECT\n");
            }
            else {
                System.out.println("\nWRONG\n");
            }
        }
        System.out.println("You guessed " + score + " of " + questions.length + "!");
        scanner.close();
    }
}
