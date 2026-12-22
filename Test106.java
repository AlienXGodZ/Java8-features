import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test106 {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Java",
                "Python",
                "Java"
        );

        Map<String, Integer> result =
                names.stream()
                        .collect(Collectors.toMap(
                                name -> name,
                                name -> name.length(),
                                (oldValue, newValue) -> newValue
                        ));

        System.out.println(result);
    }
}