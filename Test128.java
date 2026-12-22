import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Test128 {

    public static void main(String[] args){

        LocalDate date = LocalDate.of(2026, 12, 25);

        DateTimeFormatter change = DateTimeFormatter.ofPattern("dd?MMM?YYYY").withLocale(Locale.CHINA);

        System.out.println(date.format(change));


    }


}
