import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double radius;
        double circ;
        double area;
        double volume;


        System.out.print("Radius: ");
        radius = scanner.nextDouble();

        circ = 2 * Math.PI * radius;
        System.out.println("A circunferencia é de: " + circ + " cm");

        area = Math.PI * Math.pow(radius,2);
        System.out.println("A area é de: " + area + " cm²"); // Alt 0178 para a potencia

        volume = (4/3) * Math.PI * Math.pow(radius, 3);
        System.out.printf("O volume é de: %.1f cm³", volume); // Alt 0179 para o cubo
        // Printf para encurtar resultados com %.1f para mostrar 1 casa decimal, e mudamos a concat para , e nao +

        scanner.close();
    }
}
