import java.util.function.Supplier;

/* java provides built-in functions like Supplier and get() (does not accept any input. It returns a value.)

interface Supplier<T>{

   T get();

}*/

public class Test20 {

    public static void main(String[] args) {

        Supplier<String> s = () -> "Welcome to Java";

        System.out.println(s.get());

    }
}
