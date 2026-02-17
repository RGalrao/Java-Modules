import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Enums are ENUMERATIONS
        // They represent a fixed set of constants
        // Improve code readability
        // More efficient with switches rather than comparing Strings

        Day day = Day.SUNDAY;

        System.out.println(day);
        System.out.println(day.getDayNumber());
        System.out.println();

        switch (day){
            case MONDAY -> System.out.println("It is a weekday.");
            case TUESDAY -> System.out.println("It is a weekday.");
            case WEDNESDAY -> System.out.println("It is a weekday.");
            case THURSDAY -> System.out.println("It is a weekday.");
            case FRIDAY -> System.out.println("It is a weekday.");
            case SATURDAY,SUNDAY -> System.out.println("It is weekend!");

        }


        System.out.println();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a day of the week: ");
        String response = scanner.nextLine().toUpperCase();

        try {
            Day dayUser = Day.valueOf(response);

            switch (dayUser){
                case MONDAY,
                     TUESDAY,
                     WEDNESDAY,
                     THURSDAY,
                     FRIDAY -> System.out.println("It is a weekday.");
                case SATURDAY,
                     SUNDAY -> System.out.println("It is weekend!");

            }
        }
        catch (IllegalArgumentException e){
            System.out.println("Choose a valid day");
        }


        scanner.close();
    }
}
