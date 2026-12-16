import java.util.Optional;

class Student1{

    String name;

    Student1(String name){

        this.name = name;

    }

    public Optional<String> getname(){

        return Optional.ofNullable(name);

    }

}


public class Test64 {

    public static void main(String[] args){

        Student1 s = new Student1("Allen");

        String name1 = s.getname().orElse("Unknown");

        System.out.println(name1);

        Student1 s1 = new Student1(null);

        String name2 = s1.getname().orElse("Unknown");

        System.out.println(name2);

    }

}
