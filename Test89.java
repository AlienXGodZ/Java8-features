import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test89 {

    public static void main(String[] args){

        List<String> names =
                Arrays.asList("Allen", "John", "David");

        String result = names.stream().collect(Collectors.joining());

        System.out.println(result);

        String result1 = names.stream().collect(Collectors.joining(" , "));

        System.out.println(result1);

        String result2 = names.stream().collect(Collectors.joining(", ", "(", "]"));

        System.out.println(result2);

    }

}
