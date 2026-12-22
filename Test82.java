import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test82 {

    public static void main(String[] args){

        List<Integer> store = Arrays.asList(1,2,3,4,5);

        List<Integer> numbers =
                Arrays.asList(10, 20, 10, 30, 20, 40);

        store.parallelStream().forEach(System.out::println);

        store.parallelStream().forEachOrdered(System.out::println);

        long result = store.stream().count();

        System.out.println(result);

        long result1 = numbers.stream().filter(n -> n < 20).count();

        System.out.println(result1);

        long result3 = numbers.stream().filter(n -> n < 20).distinct().count();

        System.out.println(result3);


    }

}
