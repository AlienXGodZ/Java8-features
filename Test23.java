import java.util.function.Predicate;

public class Test23 {

    public static void main(String[] args){

        Predicate<Integer> p = n -> n > 10;

        Predicate<Integer> p1 = n -> n % 2 == 0;

        Predicate<Integer> result = p.and(p1);

        System.out.println(result.test(1));
        System.out.println(result.test(12));

    }

}
