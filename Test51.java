import java.util.Optional;

public class Test51 {

    static String getDefault() {

        System.out.println("Default method executed");

        return "Unknown";
    }

    public static void main(String[] args) {

        Optional<String> name = Optional.of("Java");

        String result = name.orElseGet(() -> getDefault());

        System.out.println(result);
    }
}