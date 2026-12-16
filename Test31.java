public class Test31 {

    public static void main(String[] args) {

        Runnable r = Test31::display;

        r.run();

    }

         static void display(){

            System.out.println("Hello Allen");

        }

    }

