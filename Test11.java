public class Test11 {

    public static void main(String[] args){

        int number = 100;

        Runnable r = () -> {

            System.out.println(number);

        };

        r.run();

    }

}
