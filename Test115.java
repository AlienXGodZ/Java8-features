import java.time.LocalDate;

public class Test115 {

    public static void main(String[] args){

        LocalDate date = LocalDate.now();

        System.out.println(date);

        LocalDate date1 = LocalDate.of(2000,12,1);

        System.out.println(date1);

        LocalDate date2 = LocalDate.parse("2000-12-01");

        System.out.println(date2);

        System.out.println(date.getMonth());

        System.out.println(date.getYear());

        System.out.println(date.getMonthValue());

        System.out.println(date.getDayOfMonth());

        System.out.println(date.getDayOfWeek());

        System.out.println(date.getDayOfYear());

        System.out.println(date.lengthOfMonth());

        System.out.println(date.lengthOfYear());

        System.out.println("After 10 days: " + date.plusDays(10));

        System.out.println("After 2 months: " + date.plusMonths(2));

        System.out.println("Leap year: " + date.isLeapYear());


        LocalDate d1 = LocalDate.of(2025,01,05);
        LocalDate d2 = LocalDate.of(2025,01,15);

        System.out.println(d1.isBefore(d2));
        System.out.println(d2.isBefore(d1));
        System.out.println(d1.isEqual(d2));

        LocalDate d = LocalDate.of(2024, 2, 1);

        System.out.println(d.isLeapYear());

        System.out.println(d.lengthOfYear());

        System.out.println(d.lengthOfMonth());


    }

}
