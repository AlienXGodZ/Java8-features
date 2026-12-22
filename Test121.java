import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

public class Test121 {

    public static void main(String[] args){

        LocalDate l = LocalDate.of(2026,05,15);

        LocalDate l1 = LocalDate.of(2026,06,20);

        Period p = Period.between(l,l1);

        System.out.println(p.getDays());

        System.out.println(p.getMonths());

        System.out.println(p.getYears());

    }

}
