import java.util.Arrays;
import java.util.List;

public class Test131 {

    public static void main(String[] args){

        List<String> names = Arrays.asList("John", "David", "Alex");

        names.forEach(n -> System.out.println(n));

        names.forEach(System.out::println);

        names.forEach(n -> System.out.println(n.startsWith("A")));

    }

}
