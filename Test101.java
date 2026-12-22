import javax.swing.text.html.Option;
import java.util.*;
import java.util.stream.Collectors;

public class Test101 {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(10, 30, 20, 50, 40);

        Optional<Integer> result = numbers.stream().collect(Collectors.maxBy(Comparator.naturalOrder()));

        System.out.println(result);

        Optional<Integer> result1 = numbers.stream().collect(Collectors.minBy(Comparator.naturalOrder()));

        System.out.println(result1);

    }

}
