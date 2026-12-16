import java.util.Optional;

public class Test59 {

    public static void main(String[] args) {

        Optional<String> name = Optional.of("java");

        Optional<String> result = name
                .map(value -> value.toUpperCase());

        System.out.println(result);
    }
}