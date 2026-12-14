import java.util.function.BinaryOperator;

public class Test22 {

    public static void main(String[] args){

        BinaryOperator<Integer> b = (a,c) -> a + c;

        BinaryOperator<Integer> max =
                (a, c) -> Math.max(a, c);

        System.out.println(max.apply(50,100));
        System.out.println(b.apply(20,30));


    }

}
