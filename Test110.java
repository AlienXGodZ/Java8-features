
import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test110 {

    static class Employee {

        String name;
        int salary;

        Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }

        int getSalary(){

            return salary;

        }

    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Arun", 25000),
                new Employee("Kumar", 30000),
                new Employee("Ravi", 35000)
        );

        // Using reduce()
        int total1 = employees.stream()
                .map(Employee::getSalary)
                .reduce(0, (a, b) -> a + b);

        // Using Collectors.reducing()
        int total2 = employees.stream()
                .collect(Collectors.reducing(
                        0,
                        e -> e.salary,
                        Integer::sum
                ));

        System.out.println("Reduce: " + total1);
        System.out.println("Collectors.reducing: " + total2);
    }
}
