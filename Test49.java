import java.util.Optional;

public class Test49 {

    public static void main(String[] args){

        Optional<String> o = Optional.of("Java");

        System.out.println(o.isPresent());

        Optional<String> o1 = Optional.empty();

        System.out.println(o1.isPresent());

        Optional<String> o3 = Optional.of("Java");

        System.out.println(o3.isEmpty());

        Optional<String> o4 = Optional.empty();

        System.out.println(o4.isEmpty());

    }

}
