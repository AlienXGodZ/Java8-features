import java.util.*;
import java.util.stream.*;

public class Test69 {

    public static void main(String[] args) {

        ArrayList<Integer> store = new ArrayList<>();

        store.add(1);
        store.add(2);
        store.add(3);
        store.add(4);
        store.add(5);

        store.stream().forEach(System.out::println);

        store.stream().forEach(System.out::println);


        Stream<Integer> s =
                Stream.of(10, 20, 30, 40);

        s.forEach(System.out::println);

        s.forEach(System.out::println);

    }
}