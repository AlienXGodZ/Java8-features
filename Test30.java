public class Test30{

    public static void main(String[] args){

        Runnable r = () -> System.out.println("Hello Java");

        r.run();

        Runnable r1 = System.out::println;

        r1.run();

    }

}