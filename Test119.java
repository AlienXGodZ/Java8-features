import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class Test119 {

    public static void main(String[] args){

        ZonedDateTime z = ZonedDateTime.now();

        System.out.println(z);

        ZonedDateTime z1 = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        System.out.println(z1);

        ZonedDateTime z2 = ZonedDateTime.now(ZoneId.of("Europe/London"));

        System.out.println(z2);

        ZonedDateTime z3 = ZonedDateTime.of(2012, 5, 12, 11, 25, 1, 0,ZoneId.of("Asia/Kolkata"));

        System.out.println(z3);

        ZonedDateTime z4 = ZonedDateTime.parse("2026-05-11T10:30:00+05:30[Asia/Kolkata]");

        System.out.println(z4);

        System.out.println(z.getYear());
        System.out.println(z.getMonth());
        System.out.println(z.getDayOfMonth());

        System.out.println(z.getHour());
        System.out.println(z.getMinute());

        System.out.println(z.getZone());
        System.out.println(z.getOffset());

        ZonedDateTime z5 = ZonedDateTime.of(2026,5,10,10,45,1,1,ZoneId.of("UTC"));

        ZonedDateTime z6 = z5.withZoneSameInstant(ZoneId.of("Asia/Kolkata"));

        System.out.println(z5);
        System.out.println(z6);

        ZonedDateTime z7 = ZonedDateTime.of(2026,5,10,10,45,1,1,ZoneId.of("Asia/Kolkata"));

        ZonedDateTime z8 = z7.withZoneSameLocal(ZoneId.of("UTC"));

        System.out.println(z7);
        System.out.println(z8);


        System.out.println(z.plusHours(5));
        System.out.println(z.minusDays(2));
        System.out.println(z.plusMonths(1));


        ZoneId z9 = ZoneId.of("Asia/Kolkata");

        ZoneOffset z10 = ZoneOffset.of("+05:30");

        System.out.println(z9);
        System.out.println(z10);

    }


}
