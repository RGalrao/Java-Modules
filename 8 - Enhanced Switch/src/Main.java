import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String day;

        System.out.print("Enter the day: ");
        day = scanner.nextLine();

        /*
        switch (day.toLowerCase()){
            case "monday" -> System.out.println("Weekday");
            case "tuesday" -> System.out.println("Weekday");
            case "wednesday" -> System.out.println("Weekday");
            case "thursday" -> System.out.println("Weekday");
            case "friday" -> System.out.println("Weekday");
            case "saturday" -> System.out.println("Weekend");
            case "sunday" -> System.out.println("Weekend");
            default -> System.out.printf("%s is not a day", day);
        }
        */
        switch (day.toLowerCase()){
            case "monday", "tuesday", "wednesday", "thursday", "friday" -> System.out.println("Weekday");
            case "saturday", "sunday" -> System.out.println("Weekend");
            default -> System.out.printf("%s is not a day.", day);
        }
    }
}
