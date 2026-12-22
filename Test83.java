import java.util.Arrays;
import java.util.List;

class Employee1234 {

    String name;
    int salary;

    Employee1234(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Test83 {

    public static void main(String[] args) {

        List<Employee1234> employees = Arrays.asList(
                new Employee1234("Allen", 25000),
                new Employee1234("John", 40000),
                new Employee1234("David", 50000),
                new Employee1234("Sam", 20000),
                new Employee1234("Peter", 35000)
        );

        long result = employees.stream()
                .filter(e -> e.salary > 30000)
                .count();

        System.out.println("Employees: " + result);
    }
}