import java.util.Optional;

public class Test55 {

    public static void main(String[] args){

        Optional<String> s = Optional.of("Allen");

        Optional<String> result = s.map((value) -> value.toUpperCase());

        System.out.println(result);

        Optional<String> s1 = Optional.empty();

        Optional<String> result1 = s1.map((value) -> value.toUpperCase());

        System.out.println(result1);

    }

}
