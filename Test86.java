import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Test86 {

    public static void main(String[] args){

        List<Integer> store = Arrays.asList(1,2,3,4,5);

        Optional<Integer> result = store.stream().reduce((a, b) -> a + b);

        System.out.println(result.get());

        int result1 = store.stream().reduce(1,(a,b) -> a + b);

        System.out.println(result1);

    }

}
