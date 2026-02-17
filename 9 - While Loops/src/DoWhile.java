import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int number = 0;

        do{
            System.out.print("Enter a number from 1 - 10: ");
            number = scanner.nextInt();
        }while(number <= 1 || number >= 10);

        System.out.println("you picked " + number);

        scanner.close();

    }
}
