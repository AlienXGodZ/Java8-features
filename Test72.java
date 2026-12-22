import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.*;
import java.util.stream.Stream;

public class Test72 {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40);

        numbers.stream()
                .forEach(System.out::println);




        Stream<Integer> store = Stream.of(1,2,3,4,5);

        store.forEach(System.out::println);




        Integer[] number = {1,2,3,4,5};

        ArrayList<Integer> store1 = new ArrayList<>(Arrays.asList(number));

        store1.add(6);

        System.out.println(store1);



        int[] numberx = {1,2,3,4};

        Arrays.stream(numberx).forEach(System.out::println);


        Stream<String> s = Stream.empty();

        System.out.println(s.count());




        Stream<String> s1 = Stream.generate(() -> "Java");

        s1.limit(5).forEach(System.out::println);




        Stream.iterate(1,n -> n + 1).limit(5).forEach(System.out::println);

        Stream.iterate(2, n -> n * 2)
                .limit(5)
                .forEach(System.out::println);

    }

    }
