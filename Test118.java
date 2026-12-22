import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Test118 {

    public static void main(String[] args){

        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println(dateTime);

        LocalDateTime dateTime1 = LocalDateTime.of(2026,8,15,9,5,1);

        System.out.println(dateTime1);

        LocalDateTime format = LocalDateTime.parse("2026-05-11T15:05:01");

        System.out.println(format);

        System.out.println(dateTime1.toLocalDate());

        System.out.println(dateTime1.toLocalTime());

        System.out.println(dateTime1.plusDays(5));

        System.out.println(dateTime1.plusMonths(2));

        System.out.println(dateTime1.plusHours(3));

        System.out.println(dateTime1.minusMinutes(15));

        System.out.println(dateTime1);

        LocalDateTime dt1 =
                LocalDateTime.of(2025, 8, 15, 10, 30);

        LocalDateTime dt2 =
                LocalDateTime.of(2025, 8, 15, 12, 30);

        System.out.println(dt1.isBefore(dt2));
        System.out.println(dt1.isAfter(dt2));
        System.out.println(dt1.isEqual(dt2));

        LocalDate date = LocalDate.of(2025, 8, 15);

        LocalTime time = LocalTime.of(14, 30);

        LocalDateTime dateandtime = LocalDateTime.of(date,time);

        System.out.println(dateandtime);

    }

}
