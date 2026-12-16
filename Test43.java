interface A1 {

    default void show() {
        System.out.println("Interface A");
    }
}

interface B1 {

    default void show() {
        System.out.println("Interface B");
    }
}

class Test implements A1, B1 {

    @Override
    public void show() {

        System.out.println("Test class");

        A1.super.show();

        B1.super.show();
    }
}

public class Test43 {

    public static void main(String[] args) {

        Test t = new Test();

        t.show();

    }
}