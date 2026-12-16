import java.util.Optional;

class Student1 {

    private String name;

    Student1(String name) {
        this.name = name;
    }

    public Optional<String> getName() {
        return Optional.ofNullable(name);
    }
}

public class Test64 {

    public static void main(String[] args) {

        Student1 s1 = new Student1("Allen");

        Student1 s2 = new Student1(null);

        String name1 = s1.getName()
                .orElse("Unknown");

        String name2 = s2.getName()
                .orElse("Unknown");

        System.out.println(name1);
        System.out.println(name2);
    }
}