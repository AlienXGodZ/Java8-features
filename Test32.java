import java.util.function.Consumer;

public class Test32 {

    static void sayhello(){

        System.out.println("Allen Sir How are You");

    }

    static void display(String name){

        System.out.println("Hello " + name);

    }


    public static void main(String[] args){

        Runnable r = () -> sayhello();

        r.run();

        Runnable r1 = Test32::sayhello;

        r1.run();

        Consumer<String> c = Test32::display;

        c.accept("Allen bro");

    }

}
