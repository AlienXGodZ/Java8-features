import java.util.Optional;

class Employee1{

    String name;
    int salary;


    Employee1(String name,int age){

        this.salary = salary;
        this.name = name;

    }

    public Optional<Integer> getage(){

        return Optional.ofNullable(salary);

    }

}

public class Test65{

    public static void main(String[] args){

        Employee1 e = new Employee1("Allen",25000);

        Employee1 e1 = new Employee1("Joan",1000);

        int result = e.getage().orElse(0);

        int result1 = e1.getage().orElse(0);

        System.out.println(result);

        System.out.println(result1);

    }

}