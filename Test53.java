import java.util.Optional;

public class Test53 {

    public static void main(String[] args) {

        Optional<String> name = Optional.empty();

        String result = name.orElseThrow(
                () -> new IllegalArgumentException("Name missing")
        );

        System.out.println(result);
    }
}