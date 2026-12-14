@FunctionalInterface

interface discount{

    double cal(double price);

}

public class Test4{

    public static void main(String[] args){

        discount d = new discount(){

            public double cal(double price){

                return price * 0.10;

            }
        };

        System.out.println(d.cal(1000));

    }

}