import java.util.*;
import java.util.stream.Collectors;

public class Test90{

    static class employee{

        String name;
        String department;

        employee(String name,String department){

            this.name = name;
            this.department = department;

        }
    }


    public static void main(String[] args){

        List<employee> store = Arrays.asList(new employee("Allen","IT"),new employee("Joan","HR"),
                                             new employee("Harrish","IT"),new employee("Harley","HR"),
                                             new employee("eee","Finance"),new employee("eer","IT"));

        Map<String,List<employee>> result = store.stream().collect(Collectors.groupingBy(e -> e.department));

        result.forEach((department,employeeList) -> {

            System.out.println(department);

            employeeList.forEach( e ->

                    System.out.println(e.name)

            );

        });













    }

}