import java.util.Optional;

public class Test60 {

    public static void main(String[] args){

        Optional<String> name = Optional.of("Java");

        Optional<String> result = name.filter(value -> value.length() > 3);

        System.out.println(result);

        Optional<String> name1 = Optional.of("Hi");

        Optional<String> result1 = name1.filter(
                value -> value.length() > 3
        );

        System.out.println(result1);

        Optional<String> name2 = Optional.empty();

        Optional<String> result2 = name2.filter(
                value -> value.length() > 3
        );

        System.out.println(result2);


    }

}
