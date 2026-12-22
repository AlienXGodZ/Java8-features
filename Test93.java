import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test93 {

    static class Employee {

        String name;
        String department;

        Employee(String name, String department) {
            this.name = name;
            this.department = department;
        }
    }


    public static void main(String[] args){

        List<Employee> store = Arrays.asList(new Employee("Allen","IT"),
                                             new Employee("Joan","Python"),
                                             new Employee("Harley","IT"),
                                             new Employee("EEE","Python"),
                                             new Employee("hi","JavaScript"));

        Map<String,List<Employee>> result = store.stream().collect(Collectors.groupingBy(e -> e.department));

        result.forEach((department,EmployeeList) -> {

            System.out.println(department);

            EmployeeList.forEach(e -> System.out.println(e.name));

        });

    }

}
