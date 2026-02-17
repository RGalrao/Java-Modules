import java.util.Scanner;

public class Game {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String response = "";

        while (!response.equals("Q")){ // while response != "Q" the while will keep running
            System.out.println("You are stuck.");
            System.out.print("Press Q to quit: ");
            response = scanner.next().toUpperCase();
        }
        System.out.println("You have quit the game"); // when response = Q, the while will break
        scanner.close();
    }
}
