import java.util.function.Consumer;

public class Test34 {

       void display(){

        System.out.println("HaHaHa");

    }

    void show(String name){

           System.out.println("Bro is LIE " + name);

    }

    public static void main(String[] args){

        Test34 obj = new Test34();

        Runnable r = obj::display;

        r.run();

        Test34 obj1 = new Test34();

        Runnable r1 = () ->obj1.display();

        r.run();

        Test34 obj2 = new Test34();

        Consumer<String> r2 = obj2::show;

        r2.accept("Allen");

        Test34 obj3 = new Test34();

        Consumer<String> r3 = (n) -> obj3.show(n);

        r3.accept("Allen SHow Off");

    }

}
