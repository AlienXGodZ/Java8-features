import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test95 {

    static class Employee {

        String name;
        int salary;

        Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }
    }

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        Integer result = numbers.stream().collect(Collectors.summingInt(n -> n));

        System.out.println(result);

        List<Employee> employees = Arrays.asList(
                new Employee("Arun", 25000),
                new Employee("Rahul", 30000),
                new Employee("Kumar", 35000),
                new Employee("Vijay", 40000)
        );

        Integer result1 = employees.stream().collect(Collectors.summingInt(e -> e.salary));

        System.out.println(result1);

    }

}
