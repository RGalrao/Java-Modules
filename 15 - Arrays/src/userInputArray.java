import java.util.Scanner;

public class userInputArray {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String[] foods; // array creation
        int size; // variable for array size

        // get user desired size
        System.out.print("Enter number of foods to add: ");
        size = scanner.nextInt();
        scanner.nextLine(); // prevent scanner issue

        // set array size according to user preference
        foods = new String[size];

        for (int i = 0; i < foods.length; i++){
            System.out.printf("Add food (" + (i+1) + "): ");
            foods[i] = scanner.nextLine();
        }

        for (String food : foods){
            System.out.println(food);
        }

        scanner.close();
    }
}
