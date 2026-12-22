import java.time.*;

public class Test123 {
    public static void main(String[] args) {

        Period p = Period.of(2, 5, 10);

        System.out.println(p.getYears());
        System.out.println(p.getMonths());
        System.out.println(p.getDays());

        System.out.println(p.toTotalMonths());

        Duration d = Duration.ofHours(2);

        System.out.println(d.toMinutes());
        System.out.println(d.toSeconds());
        System.out.println(d.toMillis());

        Duration d1 = Duration.ofHours(3)
                .plusMinutes(20)
                .plusSeconds(30);

        System.out.println(d1.toHours());
        System.out.println(d1.toMinutes());
        System.out.println(d1.toSeconds());



    }
}