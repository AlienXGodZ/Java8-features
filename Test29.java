import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Test29 {

    public static void main(String[] args){

        List<Integer> num = Arrays.asList(1,2,3,4,5);

        num.forEach(n -> {

            if(n % 2 == 0){

                System.out.println("Even Number");

            }else {

                System.out.println("Odd Number");

            }

        });

    }

}
