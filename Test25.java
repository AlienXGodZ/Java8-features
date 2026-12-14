import java.util.function.Function;
import java.util.function.Predicate;

public class Test25 {

    public static void main(String[] args){

        Predicate<Integer> p = n -> n > 10;

        Predicate<Integer> p1 = p.negate();

        System.out.println(p1.test(12));

        System.out.println(p1.test(5));

    }

}
