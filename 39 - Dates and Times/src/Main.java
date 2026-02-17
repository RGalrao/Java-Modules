import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args){
        // LocalDate, LocalTime, LocalDateTime, UTC timestamps

        // get current date
        LocalDate date = LocalDate.now();
        System.out.println(date);

        // get current time
        LocalTime time = LocalTime.now();
        System.out.println(time);

        // get current date and time
        LocalDateTime datetime = LocalDateTime.now();
        System.out.println(datetime);

        // UTC TIMESTAMP
        Instant instant = Instant.now();
        System.out.println(instant);

        //custom formating
        // dd - day
        // MM - month
        // yyyy - year
        // HH - hours
        // mm - minutes
        // ss - seconds
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String newDateTime = datetime.format(formater);
        System.out.println(newDateTime);

        //custom Date object (y-m-d)
        LocalDate customDate = LocalDate.of(2026,2,17);
        System.out.println(customDate);

        //custom DateTime object (y-m-d)
        LocalDateTime customDateTime1 = LocalDateTime.of(2026,2,17,20,15,30);
        System.out.println(customDateTime1);

        //compare dates
        LocalDateTime customDateTime2 = LocalDateTime.of(2026,2,20,10,35,45);
        System.out.println(customDateTime2);

        if(customDateTime1.isBefore(customDateTime2)){
            System.out.println(customDateTime1 + " is before " + customDateTime2);
        }
        else if(customDateTime1.isAfter(customDateTime2)) {
            System.out.println(customDateTime1 + " is after " + customDateTime2);
        }
        else if(customDateTime1.isEqual(customDateTime2)) {
            System.out.println(customDateTime1 + " is equal to " + customDateTime2);
        }

    }
}
