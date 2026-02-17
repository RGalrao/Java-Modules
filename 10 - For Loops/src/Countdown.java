import java.util.Scanner;

public class Countdown {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Where would you like to begin the countdown form?: ");
        int start = sc.nextInt();

        for (int i = start; i > 0; i--){
            System.out.println(i);
            Thread.sleep(1000); // WE NEED TO ADD THE THROWS EXCEPTION (ALT+SHIFT+ENTER)
        }              // DEFINE INTERVAL IM MS
        System.out.println("FINISHED!");
    }
}
