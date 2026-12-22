import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Test125 {

    public static void main(String[] args){


        LocalDate date = LocalDate.of(2026, 12, 23);

        DateTimeFormatter change = DateTimeFormatter.ofPattern("YYYY-MM-dd");

        String result = date.format(change);

        System.out.println(result);

        System.out.println(
                date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        );

        System.out.println(
                date.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
        );

        System.out.println(
                date.format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy"))
        );


        LocalTime time = LocalTime.of(14, 30, 45);

        DateTimeFormatter change1 = DateTimeFormatter.ofPattern("hh mm ss");

        System.out.println(time.format(change1));


        LocalDateTime dateTime =
                LocalDateTime.of(2026, 12, 23, 14, 30);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("hh:mm:ss dd-MM-yyyy ");

        System.out.println(dateTime.format(formatter));


    }

}
