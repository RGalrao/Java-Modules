import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){


        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning){
            System.out.println("Piggy Bank:");
            System.out.println("1 - Show balance.");
            System.out.println("2 - Deposit.");
            System.out.println("3 - Withdraw.");
            System.out.println("4 - Exit.");

            System.out.print("-> Choose option (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> System.out.printf("\nBalance: € %.2f\n\n", balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE!\n");
            }
        }
        System.out.println("\nYou left the Bank, goodbye!");

        scanner.close();
    }

    static double deposit(){
        System.out.print("\n-> Amount to deposit: ");
        double amount = scanner.nextDouble();
        System.out.println();

        if (amount < 0){
            System.out.println("\nAmount can't be lower than 0.");
            return 0;
        }
        else{
            return amount;
        }
    }
    static double withdraw(double balance){

        System.out.print("\n-> Enter amount to Withdraw: ");
        double amount = scanner.nextDouble();
        System.out.println();

        if (amount > balance){
            System.out.println("Cannot withdraw more than the balance you have!\n");
            return 0;
        }
        else if (amount < 0 ){
            System.out.println("Cannot withdraw negative values!\n");
            return 0;
        }
        else {
            return amount;
        }

    }

}