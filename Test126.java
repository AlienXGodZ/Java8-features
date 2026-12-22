import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Test126 {

    public static void main(String[] args){

        String input = "25-12-2026";

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate result = LocalDate.parse(input,formatter);

        System.out.println(result);

        String input1 = "02:30:45 PM";

        DateTimeFormatter formatter1 =
                DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);

        LocalTime time = LocalTime.parse(input1, formatter1);

        System.out.println(time);

        String input2 = "25-12-2026 14:30";

        DateTimeFormatter formatter2 =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        LocalDateTime dateTime =
                LocalDateTime.parse(input2, formatter2);

        System.out.println(dateTime);



    }



}
