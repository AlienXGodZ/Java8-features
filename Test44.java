interface A {

    default void display() {
        System.out.println("A");
    }
}

interface B {

    default void display() {
        System.out.println("B");
    }
}

class C implements A, B {

    @Override
    public void display() {
        B.super.display();
    }
}

public class Test44 {

    public static void main(String[] args) {

        C obj = new C();

        obj.display();
    }
}