import java.util.*;
import java.util.stream.Collectors;

public class Test109 {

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

        int result = numbers.stream().collect(Collectors.reducing((a,b) -> a + b)).get();

        System.out.println(result);

        int result1 = numbers.stream().collect(Collectors.reducing(1,(a,b) -> a + b));

        System.out.println(result1);

        int result2 = numbers.stream().collect(Collectors.reducing(1,(a,b) -> a * b));

        System.out.println(result2);

        List<Employee> employees = Arrays.asList(
                new Employee("Arun", 25000),
                new Employee("Kumar", 30000),
                new Employee("Ravi", 35000)
        );

        int result3 = employees.stream().collect(Collectors.reducing(0,e -> e.salary,(a,b) -> a + b));

        System.out.println("Total salary: " + result3);

    }

}
