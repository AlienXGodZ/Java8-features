import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Test130 {

    public static void main(String[] args){

        LocalDate date = LocalDate.of(2026, 8, 15);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM", Locale.US);

        System.out.println(date.format(formatter));


    }

}