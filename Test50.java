import java.util.Optional;

public class Test50 {

    public static void main(String[] args) {

        Optional<String> name = Optional.empty();

        String result = name.orElseGet(() -> "Unknown");

        System.out.println(result);


    }
}