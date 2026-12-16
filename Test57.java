import java.util.Optional;

public class Test57 {

    public static void main(String[] args){

        Optional<String> o = Optional.of("Allen");

        Optional<Optional<String>> result = o.map(value -> Optional.of(value.toUpperCase()));

        System.out.println(result);

        Optional<String> result2 =
                o.flatMap(value -> Optional.of(value.toUpperCase()));

        System.out.println(result2);





    }

}
