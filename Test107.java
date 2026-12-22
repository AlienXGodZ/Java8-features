import java.util.*;
import java.util.stream.Collectors;

public class Test107 {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 10);

        ArrayList<Integer> result = numbers.stream().collect(Collectors.toCollection(ArrayList::new));

        System.out.println(result);

        LinkedList<Integer> result1 = numbers.stream().collect(Collectors.toCollection(LinkedList::new));

        System.out.println(result1);

        TreeSet<Integer> result2 = numbers.stream().collect(Collectors.toCollection(TreeSet::new));

        System.out.println(result2);


        List<Integer> salaries =
                Arrays.asList(20000, 35000, 25000, 45000, 50000);

        ArrayList<Integer> result3 = salaries.stream().filter(e -> e > 30000).collect(Collectors.toCollection(ArrayList::new));

        System.out.println(result3);
    }


}
