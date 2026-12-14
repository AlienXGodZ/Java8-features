@FunctionalInterface

interface findlargest{

    int num(int a,int b);

}

public class Test15 {

    public static void main(String[] args){

        findlargest f = (a,b) -> {

            if(a < b){

                return b;

            }else{

                return a;

            }

        };

        System.out.println("Largest Number is : " + f.num(5,9));

    }

}
