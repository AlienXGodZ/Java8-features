import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test97 {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 10, 15, 20);

        Integer result =
                numbers.stream()
                        .collect(Collectors.summingInt(n -> n * 2));

        System.out.println(result);
    }
}