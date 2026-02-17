import java.util.Scanner;

public class AgeDoWhile {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int age = 0;
        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        while (age < 0){ // while response != "Q" the while will keep running
            System.out.println("Your age can't be negative");
            System.out.print("Enter your age: ");
            age = scanner.nextInt();
        }

        /*
        - We can use a DO WHILE LOOP TOO
        - However, with a DO WHILE we will ALLWAYS run the code at least once
        - While using WHILE we may not need to enter the loop

        do{ // while response != "Q" the while will keep running
            System.out.println("Your age can't be negative");
            System.out.print("Enter your age: ");
            age = scanner.nextInt();
        }while (age < 0);


         */

        System.out.println("You are " + age + " years old."); // when response = Q, the while will break
        scanner.close();

    }
}
