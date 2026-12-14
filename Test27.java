import java.util.function.Consumer;

public class Test27 {

    public static void main(String[] args){

        Consumer<String> c = n -> System.out.println("Hello " + n);

        Consumer<String> c1 = n -> System.out.println("Welcome " + n);

        Consumer<String> result = c.andThen(c1);

        result.accept("Allen Boss");

    }

}
