@FunctionalInterface

interface EvenorOdd{

    void num(int num);

}


public class Test13 {

    public static void main(String[] args){

        EvenorOdd e = (num) -> {

            if(num % 2 == 0){

                System.out.println("Even Number");

            }else{

                System.out.println("Odd Number");

            }

        };

        e.num(2);

    }

}
