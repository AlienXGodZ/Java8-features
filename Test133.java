import java.util.*;

public class Test133 {
    public static void main(String[] args) {

        List<Integer> numbers =
                new ArrayList<>(Arrays.asList(10, 20, 30, 40));

        for (int i = 0; i < numbers.size(); i++) {
            numbers.set(i, numbers.get(i) * 2);
        }

        System.out.println(numbers);

        numbers.replaceAll(n -> n * 2);

        System.out.println(numbers);



        List<String> names = new ArrayList<>(
                Arrays.asList("john", "alex", "david")
        );

        names.replaceAll(n -> n.toUpperCase());

        System.out.println(names);

        List<Integer> numbers1 =
                new ArrayList<>(Arrays.asList(2, 4, 6, 8, 10));

        numbers1.replaceAll(n -> n / 2 + 5);

        System.out.println(numbers1);

    }
}