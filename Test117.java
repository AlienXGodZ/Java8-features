import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class Test117 {

    public static void main(String[] args){

        LocalTime d = LocalTime.now();

        System.out.println(d);

        LocalTime d1 = LocalTime.of(14,13,1);

        System.out.println(d1);

        LocalTime d2 = LocalTime.parse("14:05:01");

        System.out.println(d2);

        LocalTime time = LocalTime.of(14, 30, 45, 500000000);

        System.out.println(time.getHour());

        System.out.println(time.getMinute());

        System.out.println(time.getSecond());

        System.out.println(time.getNano());

        LocalTime time1 = LocalTime.of(1, 30);

        System.out.println(time1.toSecondOfDay());


        LocalTime time2 = LocalTime.of(10, 30,1);

        System.out.println(time2.plusHours(2));
        System.out.println(time2.plusMinutes(2));
        System.out.println(time2.plusMinutes(5));

        System.out.println(time2.minusHours(5));

        System.out.println(time2);

        LocalTime t1 = LocalTime.of(10, 30);
        LocalTime t2 = LocalTime.of(12, 30);

        System.out.println(t1.isBefore(t2));
        System.out.println(t1.isAfter(t2));
        System.out.println(t1.equals(t2));

        LocalTime time3 = LocalTime.of(14, 30);

        System.out.println(time3.withHour(10));

        System.out.println(time3.withMinute(35));

        System.out.println(time3.withSecond(30));

        System.out.println(time.with(LocalTime.MIN));

        System.out.println(LocalTime.MIN);

        System.out.println(LocalTime.MAX);


        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(18, 0);


        Duration workinghour = Duration.between(start,end);

        System.out.println("Start: " + start);
        System.out.println("end: " + end);

        System.out.println("Hours: " + workinghour.toHours());
        System.out.println("Min: " + workinghour.toMinutes());

    }

}
