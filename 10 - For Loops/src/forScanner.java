import java.util.Scanner;

public class forScanner {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("How many times you want to loop?: ");
        int loop = scanner.nextInt();

        for (int i = 1; i <= loop; i++){
            System.out.println(i);
        }

        scanner.close();
    }
}
