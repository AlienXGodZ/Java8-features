import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test108 {

    static class Employee {
        String name;
        String department;

        Employee(String name, String department) {
            this.name = name;
            this.department = department;
        }
    }


    public static void main(String[] args){

        List<Employee> employees = Arrays.asList(
                new Employee("Arun", "IT"),
                new Employee("Priya", "HR"),
                new Employee("Kumar", "IT"),
                new Employee("Divya", "HR"),
                new Employee("Ravi", "Sales")
        );

        Map<String,List<String>> result = employees.stream().collect(Collectors.groupingBy(e -> e.department,Collectors.mapping(e -> e.name,Collectors.toList())));

        System.out.println(result);

    }

}
