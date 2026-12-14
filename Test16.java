import java.util.*;
import java.util.function.Predicate;

/*Predicate and test has alread builtin method
interface Predicates<T>{

    boolean test(T n);

}*/

public class Test16 {

    public static void main(String[] args){

        Predicate<Integer> p = n -> n % 2 == 0;

        System.out.println(p.test(2));
        System.out.println(p.test(1));


    }

}