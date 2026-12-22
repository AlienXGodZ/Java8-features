import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class Test105 {

    static class Employee {

        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }


    public static void main(String[] args){


        List<String> names = Arrays.asList(
                "Arun",
                "Rahul",
                "Vijay"
        );

        Map<String,Integer> store = names.stream().collect(Collectors.toMap(name -> name, name -> name.length()));

        System.out.println(store);



        List<Employee> employees = Arrays.asList(
                new Employee(101, "Arun"),
                new Employee(102, "Rahul"),
                new Employee(103, "Vijay")
        );

        List<Employee> employees1 = Arrays.asList(
                new Employee(101, "Arun"),
                new Employee(102, "Rahul"),
                new Employee(103, "Vijay"),
                new Employee(103,"Vijay")
        );


        Map<Integer,String> result = employees.stream().collect(Collectors.toMap(e -> e.id,e -> e.name));

        System.out.println(result);

        Map<Integer,String> result1 = employees1.stream().collect(Collectors.toMap(e -> e.id, e -> e.name,(oldValue,newValue)-> oldValue));

        System.out.println(result1);

    }


}
