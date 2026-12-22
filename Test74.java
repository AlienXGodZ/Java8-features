import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test74 {

    public static void main(String[] args){

        List<Integer> store = new ArrayList<>(Arrays.asList(1,3,4,5));

        store.stream().map(n -> n * 2).forEach(System.out::println);


    }


}
