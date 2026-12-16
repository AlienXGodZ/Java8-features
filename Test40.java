import java.util.function.Function;

public class Test40 {

    public static void main(String[] args) {

        Function<char[], String> f = String::new;

        String result = f.apply(new char[]{'J','a','v','a'});

        System.out.println(result);

    }
}