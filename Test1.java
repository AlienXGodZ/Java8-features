import java.util.Arrays;
import java.util.List;

public class Test1{

    public static void main(String[] args){

        List<Integer> store = Arrays.asList(1,2,3,4,5);

        store.forEach(n -> System.out.print(n + " "));


    }

}