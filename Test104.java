import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test104 {

    static class Employee {

        String name;

        Employee(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Arun"),
                new Employee("Rahul"),
                new Employee("Vijay")
        );

        String result =
                employees.stream()
                        .map(emp -> emp.name)
                        .collect(Collectors.joining(", "));

        System.out.println(result);

        List<Integer> numbers = Arrays.asList(10, 20, 30);

        String result3 = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        System.out.println(result);

    }
}