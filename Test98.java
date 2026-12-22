import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test98 {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        Double result =
                numbers.stream()
                        .collect(Collectors.averagingInt(n -> n));

        System.out.println(result);

    }
}