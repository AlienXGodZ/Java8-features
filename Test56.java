import java.util.Locale;
import java.util.Optional;
import java.util.ResourceBundle;

public class Test56 {

    public static void main(String[] args){

        Optional<String> s = Optional.of("Allen");

        Optional<String> result = s.flatMap((value) -> Optional.of(value.toLowerCase()));

        System.out.println(result);

    }

}
