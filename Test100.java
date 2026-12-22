import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test100 {

    static class Employee {

        String name;
        String department;
        int salary;

        Employee(String name, String department, int salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Arun", "Java", 25000),
                new Employee("Kumar", "Java", 35000),
                new Employee("Ajay", "Java", 30000),
                new Employee("Rahul", "Python", 30000),
                new Employee("Vijay", "Python", 40000)
        );

        Map<String, Double> result =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                emp -> emp.department,
                                Collectors.averagingInt(emp -> emp.salary)
                        ));

        System.out.println(result);
    }
}