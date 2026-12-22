import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class student1{

    String name;
    List<String> subject;

    student1(String name,List<String> subject){

        this.name = name;
        this.subject = subject;

    }
}

public class Test76 {

    public static void main(String[] args){


       List<student1> store = Arrays.asList(new student1("Allen",Arrays.asList("Java","Python")),
                                            new student1("Joan",Arrays.asList("Javascript","Rust")),
                                            new student1("Harley",Arrays.asList("Maths","Scinece")));


       store.stream().flatMap(List -> List.subject.stream()).forEach(System.out::println);


    }


}
