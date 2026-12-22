import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

public class Test116 {

    public static void main(String[] args){

        LocalDate d = LocalDate.of(2025, 8, 15);

        System.out.println(d.withYear(2026));

        System.out.println(d.withMonth(9));

        System.out.println(d.withDayOfMonth(1));

        System.out.println(d.with(ChronoField.YEAR,2030));

        System.out.println(d.with(TemporalAdjusters.firstDayOfMonth()));

        System.out.println(d.with(TemporalAdjusters.lastDayOfMonth()));

        System.out.println(d.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY)));

        System.out.println(d.with(TemporalAdjusters.next(DayOfWeek.SUNDAY)));


        LocalDate start = LocalDate.of(2025, 1, 1);
        LocalDate end = LocalDate.of(2025, 12, 31);

        System.out.println(start.until(end,ChronoUnit.DAYS));

        System.out.println(start.until(end,ChronoUnit.MONTHS));

        System.out.println(start.until(end,ChronoUnit.YEARS));

        LocalDate start1 = LocalDate.of(2025, 1, 1);
        LocalDate end1 = LocalDate.of(2025, 1, 6);

        start1.datesUntil(end1).forEach( e -> System.out.println(e));


    }

}
