import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Thread = a set of instructions that run independently
        // Threading allows a program to run multiple tasks simultaneously
        // Improve performance with time-consuming operations

        // 1 - Extend Thread Class (simple)
        // 2 - Implement the Runnable interface (better) - USED HERE

        Scanner scanner = new Scanner(System.in);

        MyRunnable myRunnable = new MyRunnable();

        Thread thread = new Thread(myRunnable);

        thread.setDaemon(true); // so the thread ends when the main thread is finished (name is inserted)

        thread.start();

        System.out.println("You have 5sec to enter your name.");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name);



        scanner.close();

    }
}
