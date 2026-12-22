import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.function.Supplier;

public class Test122 {

    public static void main(String[] args){

        LocalTime t = LocalTime.of(12,05,00);

        LocalTime t1 = LocalTime.of(13,05,00);

        Duration p = Duration.between(t,t1);

        System.out.println(p.toDays());

        System.out.println(p.toHours());

        System.out.println(p.toMinutes());

        LocalDate d1 = LocalDate.of(2025, 1, 1);
        LocalDate d2 = LocalDate.of(2026, 3, 15);

        Period p5 = Period.between(d1, d2);

        System.out.println(p5.getYears());
        System.out.println(p5.getMonths());
        System.out.println(p5.getDays());

    }

}
