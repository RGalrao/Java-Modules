import java.util.Scanner;

public class Main {
    public static void main (String[] args){

        double h = 0;
        double w = 0;
        double area = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the height: ");
        h = scanner.nextDouble();

        System.out.print("Enter the width: ");
        w = scanner.nextDouble();

        area = h * w;

        System.out.print("The area is " + area + "cm2");
        scanner.close();
    }

}
