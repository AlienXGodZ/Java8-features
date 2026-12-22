import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test68 {

    public static void main(String[] args){

        ArrayList<Integer> store = new ArrayList<>(Arrays.asList(1,2,3,4,5));

        store.stream().filter(n -> n > 3).forEach(System.out::println);

        List<Integer> numbers =
                Arrays.asList(10, 15, 20, 25, 30, 35);

        for(Integer n : numbers) {

            if(n % 2 == 0) {
                System.out.println(n);
            }
        }

        numbers.stream().filter(n -> n % 2 == 0).forEach(System.out::println);






    }

}
