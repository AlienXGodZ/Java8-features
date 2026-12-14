@FunctionalInterface

interface calculator{

    int cal(int a,int b);

}

public class Test6 {

    public static void main(String[] args){

        calculator c = (a,b) -> {

            return a + b;

        };

        System.out.println(c.cal(10,20));

    }

}
