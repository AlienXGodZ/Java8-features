import java.util.function.Function;

public class Test18 {

    public static void main(String[] args){

        Function<Integer,Integer> f = n -> n * n;

        System.out.println(f.apply(2));

    }

}

