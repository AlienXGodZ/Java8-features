import java.util.Optional;

public class Test114 {
    public static void main(String[] args) {

        Optional<String> name = Optional.empty();

        Optional<String> name1 = Optional.of("JAVA");

        name1.ifPresent(n -> System.out.println(n));

        name.ifPresentOrElse(n -> System.out.println(n), () -> System.out.println("Allem"));
    }
}