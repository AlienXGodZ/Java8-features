import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Test132 {

    public static void main(String[] args){

        List<Integer> numbers =
                new ArrayList<>(Arrays.asList(10, 15, 20, 25, 30));

        Iterator<Integer> i = numbers.iterator();

        while(i.hasNext()){

            int n = i.next();

            if(n % 2 == 0){

                i.remove();

            }

        }

        System.out.println(numbers);


        numbers.removeIf(n -> n % 2 == 0);

        System.out.println(numbers);

    }

}
