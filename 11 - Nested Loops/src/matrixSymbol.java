import java.util.Scanner;

public class matrixSymbol {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int rows;
        int cols;
        char symbol;

        System.out.print("Enter nr of ROWS: ");
        rows = scanner.nextInt();

        System.out.print("Enter nr of COLS: ");
        cols = scanner.nextInt();

        System.out.print("Enter Symbol: ");
        symbol = scanner.next().charAt(0); // .charAt(0) caso user use mais q um simbolo

        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                System.out.print(symbol);
            }
            System.out.println();
        }
        scanner.close();
    }
}
