import java.sql.Array;
import java.util.*;

public class Test71 {

    public static void main(String[] args) {

       ArrayList<Integer> store = new ArrayList<>(Arrays.asList(1,2,3,4,5));

        store.stream()
                .forEach(System.out::println);

    }
}