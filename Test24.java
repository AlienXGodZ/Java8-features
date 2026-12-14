import java.util.function.Predicate;

public class Test24 {

    public static void main(String[] args) {

        Predicate<Integer> p1 = n -> n > 10;

        Predicate<Integer> p2 = n -> n % 2 == 0;

        Predicate<Integer> result = p1.or(p2);

        System.out.println(result.test(20));
        System.out.println(result.test(15));
        System.out.println(result.test(8));
        System.out.println(result.test(7));
    }
}