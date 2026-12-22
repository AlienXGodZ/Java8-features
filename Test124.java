import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class Test124 {

    public static void main(String[] args){

        LocalDate date = LocalDate.of(2026, 4, 10);

        Period p = Period.of(1,2,15);

        LocalDate result = date.plus(p);

        System.out.println(result);

        Period p1 = Period.ofMonths(3);

        System.out.println(date.minus(p1));


        LocalTime time = LocalTime.of(10, 30);

        Duration d = Duration.ofHours(3).plusMinutes(30);

        System.out.println(time.plus(d));

    }


}
