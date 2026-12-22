/*Requirement:
1. Sort employees by salary ascending.
2. If two employees have the same salary, sort by name.*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class employee123{

    String name;
    int salary;

    employee123(String name,int salary) {

        this.name = name;
        this.salary = salary;

    }

}

public class Test80 {

    public static void main(String[] args){

        List<employee123> store = Arrays.asList(new employee123("Allen",20000),new employee123("Joan",30000),new employee123("Harvey",50000));

        List<employee123> store1 = Arrays.asList(new employee123("Allen",20000),new employee123("Joan",50000),new employee123("Allen",50000));


        store.stream().sorted(Comparator.comparingInt(e -> e.salary)).forEach(e -> System.out.println(e.name + " " + e.salary));


        store1.stream().sorted(Comparator.comparingInt((employee123 e) -> e.salary).thenComparing(e -> e.name)).forEach(e ->System.out.println(e.name + " " + e.salary));


    }

}
