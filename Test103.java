import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test103 {

    public static void main(String[] args) {

        List<String> languages = Arrays.asList(
                "Java",
                "Python",
                "Spring"
        );

        String result =
                languages.stream()
                        .collect(Collectors.joining());

        System.out.println(result);


        String result1 = languages.stream().collect(Collectors.joining(" , "));

        System.out.println(result);


        String result2 = languages.stream().collect(Collectors.joining(" , ", "(" , "]"));

        System.out.println(result2);


    }
}