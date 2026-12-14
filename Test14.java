import java.util.*;

@FunctionalInterface

interface cube{

    double num(double num);

}


public class Test14 {

    public static void main(String[] args){

        cube c = (num) -> {

            Math.pow(num,3);

            return num;

        };

        System.out.println(c.num(3));



    }


}
