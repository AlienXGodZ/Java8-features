import java.util.function.Function;

public class Test26 {

    public static void main(String[] args){

        Function<Integer,Integer> f = n -> n * n;

        Function<Integer,Integer> f1 = n -> n + 10;

        Function<Integer,Integer> result = f.andThen(f1);

        System.out.println(result.apply(10));

        Function<Integer,Integer> f3 = n -> n * n;

        Function<Integer,Integer> f4 = n -> n + 10;

        Function<Integer,Integer> result1 = f3.compose(f4);

        System.out.println(result1.apply(10));


    }

}
