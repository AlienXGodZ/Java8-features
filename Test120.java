import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Test120 {

    public static void main(String[] args){

        ZonedDateTime z = ZonedDateTime.of( 2026, 12, 25, 9, 0, 0, 0, ZoneId.of("UTC"));

        ZonedDateTime z1 = z.withZoneSameInstant(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime z2 = z.withZoneSameInstant(ZoneId.of("Europe/London"));

        System.out.println(z1);
        System.out.println(z2);

    }

}
