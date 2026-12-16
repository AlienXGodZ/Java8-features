import java.util.Optional;

public class Test61 {

    public static void main(String[] args){

        Optional<String> o = Optional.of("Allen");

        String result = o.filter(value -> value.length() > 3)
                .map(value -> value.toUpperCase()) .orElse("Invalid");

        System.out.println(result);

        Optional<String> o1 = Optional.of("hi");

        String result1 = o1.filter(value -> value.length() > 3)
                .map(value -> value.toUpperCase()) .orElse("Invalid");

        System.out.println(result1);


    }


}
