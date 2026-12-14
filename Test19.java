import java.util.function.Consumer;

/* Java provide built-in functions consumer and accept (accepts a value but does not return anything.)

interface Consumer<T>{

    void accpt();

    }*/


public class Test19 {

    public static void main(String[] args){

        Consumer<String> c = n -> System.out.println("Hello " + n);

        c.accept("Allen G");

    }

}
