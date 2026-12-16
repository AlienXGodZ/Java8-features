import java.util.Optional;

class Employee12 {

    private String name;
    private Double salary;

    Employee12(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }

    public Optional<Double> getSalary() {
        return Optional.ofNullable(salary);
    }
}

public class Test66 {

    public static void main(String[] args) {

        Employee12 emp = new Employee12("John", 40000.0);

        double result = emp.getSalary()

                .filter(salary -> salary > 30000)

                .map(salary -> salary * 1.10)

                .orElse(0.0);

        System.out.println(result);
    }
}