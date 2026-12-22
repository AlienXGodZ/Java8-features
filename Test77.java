import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test77 {

    public static void main(String[] args){

        List<Integer> store = Arrays.asList(1,2,3,4,5,1,2,3);

        store.stream().distinct().forEach(System.out::println);


        List<String> store1 = Arrays.asList("Allen","Joan","Allen","allen","joan","Allen");

        store1.stream().distinct().forEach(System.out::println);

        List<String> store2 = Arrays.asList("Allen","Joan","Allen","allen","joan","Allen");

        store2.stream().map(String :: toUpperCase).distinct().forEach(System.out::println);


    }

}
