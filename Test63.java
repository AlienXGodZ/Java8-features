import java.util.Optional;

public class Test63 {

    public static void main(String[] args) {

        Optional<Integer> number = Optional.of(10);

        Integer result = number

                .filter(n -> n > 5)

                .map(n -> n * 2)

                .filter(n -> n > 25)

                .orElse(100);

        System.out.println(result);

    }
}