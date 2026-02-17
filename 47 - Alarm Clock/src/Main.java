import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;
        String filePath = "Dagored - Quiet Fields (freetouse.com).wav";

        while (alarmTime == null){
            try{
                System.out.print("Enter time for alarm (HH:MM:SS): ");
                String inputTime = scanner.nextLine();

                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Alarm set for " + alarmTime);
            }
            catch (DateTimeParseException e){
                System.out.println("Invalid time format.");
            }
        }

        AlarmClock alarmClock = new AlarmClock(alarmTime,filePath);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();


        scanner.close();
    }
}
