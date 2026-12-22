import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test79 {

    public static void main(String[] args){

        List<Integer> store = Arrays.asList(5,4,3,2,1);

        store.stream().sorted().forEach(System.out::println);



        List<String> names =
                Arrays.asList("John", "Allen", "David", "Arun");

        names.stream().sorted().forEach(System.out::println);

        names.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);




    }

}
