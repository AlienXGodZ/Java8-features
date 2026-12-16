import java.util.function.Consumer;

public class Test39 {

    static void display(String name) {
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {

        Consumer<String> c = name -> Test39.display(name);

        c.accept("Java");

        Consumer<String> c1 = Test39::display;

        c1.accept("One Day i become a Java Beast Developer");
    }
}