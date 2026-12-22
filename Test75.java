import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.util.Arrays.asList;

public class Test75 {

    public static void main(String[] args){

        List<List<Integer>> store = Arrays.asList(Arrays.asList(10,20),Arrays.asList(30,40),Arrays.asList(50,60));

        store.stream().flatMap(List -> List.stream()).forEach(System.out::println);

        store.stream().map(List -> List.stream()).forEach(System.out::println);


    }


}
