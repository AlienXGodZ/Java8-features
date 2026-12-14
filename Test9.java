@FunctionalInterface

interface calculator1{

    int calc(int a,int b);

}


public class Test9 {

    public static void main(String[] args){

        calculator1 add = (a,b) -> a + b;

        calculator1 mul = (a,b) -> a - b;

        System.out.println(add.calc(10,5));

        System.out.println(add.calc(5,5));


    }

}
