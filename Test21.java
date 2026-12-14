import java.util.function.UnaryOperator;

public class Test21 {

    public static void main(String[] args){

        UnaryOperator<Integer> u = n -> n * n;

        System.out.println(u.apply(5));

    }
}
