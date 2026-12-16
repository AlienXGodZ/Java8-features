import java.util.Optional;

public class Test54 {

    static String test() {

        System.out.println("Hello");

        return "Default";
    }

    public static void main(String[] args) {

        Optional<String> name = Optional.of("Java");

        String result = name.orElseGet(() -> test());

        System.out.println(result);
    }
}