import java.util.function.*;

class Employee{

    int age;
    double salary;
    String name;

    Employee(int age,int salary,String  name){

        this.age = age;
        this.salary = salary;
        this.name = name;

    }
}

public class Test28 {

    public static void main(String[] args){

        Employee e = new Employee(18,20000,"Arun");

        Employee e1 = new Employee(20,30000,"Arjun");

        Predicate<Employee> Eligible = n -> n.age > 18;

        System.out.println(Eligible.test(e));

        System.out.println(Eligible.test(e1));

        Function<Employee, Double> Extract = n -> n.salary;

        System.out.println(Extract.apply(e));

        System.out.println(Extract.apply(e1));

        Consumer<Employee> Display = n -> System.out.println(n.name + " " + n.age + " "+ n.salary);

        Display.accept(e);

        Display.accept(e1);

        Supplier<Employee> create = () -> new Employee(12,10000,"Allu Arujun");

        Employee s = create.get();

        Display.accept(s);


        UnaryOperator<Double> increaseSalary =
                salary -> salary + (salary * 0.10);

        System.out.println(increaseSalary.apply(40000.0));

        BinaryOperator<Double> addSalary =
                (a, b) -> a + b;

        System.out.println(addSalary.apply(40000.0, 20000.0));

    }

}

