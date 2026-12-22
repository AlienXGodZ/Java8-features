import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;

public class Test99 {

    static class Employee {

        String name;
        int salary;

        Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Arun", 25000),
                new Employee("Rahul", 30000),
                new Employee("Kumar", 35000),
                new Employee("Vijay", 40000)
        );

        Double averageSalary =
                employees.stream()
                        .collect(Collectors.averagingInt(emp -> emp.salary));

        System.out.println("Average Salary: " + averageSalary);
    }
}