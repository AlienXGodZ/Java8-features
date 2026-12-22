import java.util.*;
import java.util.stream.*;

public class Test113 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        numbers.stream()
                .filter(n -> n > 2)
                .peek(n -> System.out.println("Filtered: " + n))
                .map(n -> n * 10)
                .peek(n -> System.out.println("Mapped: " + n))
                .forEach(n -> System.out.println("Final: " + n));

        System.out.println();

        List<Integer> numbers1 = Arrays.asList(10, 20, 30);

        numbers1.stream()
                .peek(n -> System.out.println("Peek: " + n))
                .forEach(n -> System.out.println("ForEach: " + n));


        System.out.println();

        List<Integer> numbers2 = Arrays.asList(1, 2, 3);

        numbers2.stream().peek(n -> System.out.println("Step 1: " + n)).map(n -> n * 2).peek(n -> System.out.println("Step 2: " + n))
                .filter(n -> n > 2).peek(n -> System.out.println("Step 3: " + n)).forEach(System.out::println);

    }
}