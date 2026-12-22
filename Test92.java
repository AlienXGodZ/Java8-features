import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test92 {

    public static void main(String[] args){

        List<String> employees = Arrays.asList(
                "Java",
                "Python",
                "Java",
                "Testing",
                "Python",
                "Java"
        );

        Map<String,List<String>> result = employees.stream().collect(Collectors.groupingBy(name -> name));

        System.out.println(result);


    }

}
