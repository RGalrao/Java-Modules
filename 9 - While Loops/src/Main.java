import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String name = "";

        while (name.isEmpty()){ // while name = "" the while will keep running
            System.out.print("Enter your name: ");
            name = scanner.nextLine();
        }
        System.out.printf("Hello %s", name); // when name = user input, the while will break and the name will be printed here
        scanner.close();
    }
}

/*
    while(1==1){
        System.out.println("You are stuck in a loop");
    }
 */