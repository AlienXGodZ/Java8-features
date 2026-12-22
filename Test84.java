import java.util.Arrays;
import java.util.List;

public class Test84 {

    public static void main(String[] args){

        List<Integer> store = Arrays.asList(1,2,3,4,5);

        int result = store.stream().min(Integer :: compareTo).get();

        System.out.println(result);

        int result1 = store.stream().max(Integer::compareTo).get();

        System.out.println(result1);


        List<String> names =
                Arrays.asList("David", "Allen", "John", "Sam");


        String result3 = names.stream().min(String :: compareTo).get();

        System.out.println(result3);

        String result4 = names.stream().max(String :: compareTo).get();

        System.out.println(result4);







    }


}
