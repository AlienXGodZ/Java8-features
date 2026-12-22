import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test91 {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);

        Map<Boolean,List<Integer>> result = numbers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println(result);

        System.out.println(result.get(true));
        System.out.println(result.get(false));

        List<Integer> ages = Arrays.asList(15, 22, 17, 30, 16, 25);

        Map<Boolean,List<Integer>> result1 = ages.stream().collect(Collectors.groupingBy(n -> n >= 18));

        System.out.println(result1.get(true));

        System.out.println(result1.get(false));

    }

}
