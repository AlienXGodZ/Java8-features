import java.util.Arrays;
import java.util.List;

public class Test81 {

    public static void main(String[] args){

        List<Integer> store = Arrays.asList(1,2,3,4,5,6);

        store.stream().limit(3).forEach(System.out::println);

        store.stream().skip(2).forEach(System.out::println);

        store.stream().skip(2).limit(3).forEach(System.out::println);


    }


}
