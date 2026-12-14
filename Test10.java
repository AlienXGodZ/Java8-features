@FunctionalInterface

interface calculator3{

    int calc(int a,int b);

}


public class Test10 {

    public static void main(String[] args){

        calculator3 c = (a,b) -> {

            System.out.println("Addition started");

            int result = a + b;

            System.out.println("Calculation completed");

            return result;

        };

        System.out.println(c.calc(10,5));

    }


}
