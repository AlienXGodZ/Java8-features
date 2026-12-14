@FunctionalInterface

interface square{

    int calculator(int n);

}


public class Test8 {

    public static void main(String[] args){

        square s = n -> n * n;

        int result = s.calculator(5);

        System.out.println(result);


    }

}
