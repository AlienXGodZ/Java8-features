import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Employee123{

    String name;
    int salary;

    Employee123(String name,int salary){

        this.name = name;
        this.salary = salary;

    }

}

public class Test73 {

    public static void main(String[] args){

        List<Integer> store = new ArrayList<>(Arrays.asList(1,2,3,4,5));

        store.stream().filter(n -> n % 2 == 0).forEach(System.out::println);

        List<String> names =
                Arrays.asList("Allen", "John", "Arun", "David", "Alex");

        names.stream().filter(n -> n.startsWith("A")).forEach(System.out::println);


        List<Employee123> store1 = Arrays.asList(new Employee123("ALlen",12000),
                                                      new Employee123("Joan",5000));


        store1.stream().filter(e -> e.salary < 30000).forEach(n -> System.out.println(n.salary));



    }


}
