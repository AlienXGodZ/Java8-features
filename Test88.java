import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Test88 {

    static class Employee {

        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40, 50,10);


        List<Integer> result = numbers.stream().collect(Collectors.toList());

        System.out.println(result);

        Set<Integer> result1 = numbers.stream().collect(Collectors.toSet());

        System.out.println(result1);

        List<Employee> employees = Arrays.asList(
                new Employee(101, "Allen"),
                new Employee(102, "John"),
                new Employee(103, "David")
        );

        Map<Integer,String> result12 = employees.stream().collect(Collectors.toMap(e -> e.id, e -> e.name));

        System.out.println(result12);


    }

}





