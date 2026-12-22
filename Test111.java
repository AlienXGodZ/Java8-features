import java.util.*;
import java.util.stream.*;

public class Test111 {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

        numbers.stream()
                .peek(n -> System.out.println("Number: " + n))
                .forEach(n -> System.out.println("Final: " + n));
    }
}