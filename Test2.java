public class Test2 {

    public static void main(String[] args){

        int num = 100;

        Runnable r = () -> {

            System.out.println(num);

        };

        r.run();


    }

}