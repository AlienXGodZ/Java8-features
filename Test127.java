import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Test127 {
    public static void main(String[] args) {

        LocalDate date = LocalDate.of(2026, 12, 25);

        String result = date.format(DateTimeFormatter.ISO_LOCAL_DATE);

        String result1 = date.format(DateTimeFormatter.ISO_LOCAL_DATE);

        String result2 = date.format(DateTimeFormatter.BASIC_ISO_DATE);

        System.out.println(result);

        System.out.println(result1);

        System.out.println(result2);



    }

}