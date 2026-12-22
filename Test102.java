import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test102 {

    static class Employee {

        String name;
        int salary;

        Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }

        public String toString() {
            return name + " - " + salary;
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Arun", 25000),
                new Employee("Rahul", 40000),
                new Employee("Kumar", 35000),
                new Employee("Vijay", 50000)
        );

        Optional<Employee> result =
                employees.stream()
                        .collect(Collectors.maxBy(
                                Comparator.comparingInt(emp -> emp.salary)
                        ));

        System.out.println(result);

        Optional<Employee> result1 = employees.stream().collect(Collectors.minBy(Comparator.comparingInt(emp -> emp.salary)));

        System.out.println(result1);

    }
}