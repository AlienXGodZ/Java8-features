import java.util.Optional;

public class Test62 {

    public static void main(String[] args) {

        String name = null;

        String result = Optional.ofNullable(name)

                .filter(value -> value.length() > 3)

                .map(value -> value.toUpperCase())

                .orElse("INVALID");

        System.out.println(result);

        String name1 = "Allen";

        String result1 = Optional.ofNullable(name1)

                .filter(value -> value.length() > 3)

                .map(value -> value.toUpperCase())

                .orElse("INVALID");

        System.out.println(result1);
    }
}