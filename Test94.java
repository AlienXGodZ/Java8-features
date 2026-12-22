import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test94 {

    static class Employee {

        String name;
        String department;

        Employee(String name, String department) {
            this.name = name;
            this.department = department;
        }
    }


    public static void main(String[] args){

        List<Employee> store = Arrays.asList( new Employee("Arun", "Java"),
                new Employee("Rahul", "Python"),
                new Employee("Kumar", "Java"),
                new Employee("Vijay", "Testing"),
                new Employee("Ajay", "Python"),
                new Employee("Ravi", "Java"));

        Map<String,Long> result = store.stream().collect(Collectors.groupingBy(e -> e.department,Collectors.counting()));

        System.out.println(result);









    }

}
