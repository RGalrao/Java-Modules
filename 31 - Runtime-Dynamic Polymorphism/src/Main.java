import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        // Runtime/Dynamic Polymorphism
        // When the method that gets executed is decided at runtime
        // based on the type of the object

        Scanner scanner = new Scanner(System.in);

        Animal animal;

        System.out.println("Which animal do you want?");
        System.out.print("1 - Dog / 2 - Cat : ");
        int choice = scanner.nextInt();

        if (choice == 1){
            animal = new Dog();
            animal.speak();
        } else if (choice == 2) {
            animal = new Cat();
            animal.speak();
        }

        scanner.close();


    }

}