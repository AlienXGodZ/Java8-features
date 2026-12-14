import java.util.function.Function;

/* Function and apply are build-in methods (accept one value return another value)

 interface Function<T,R> {

    r apply(T name);

} */


public class Test17 {

    public static void main(String[] args){

        Function<String,String> f = name -> name.toUpperCase();

        System.out.println(f.apply("allen"));

    }

}