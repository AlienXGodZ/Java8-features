interface Vehicle {

    default void start() {
        System.out.println("Vehicle is starting");
    }
}

class Bike implements Vehicle {

    @Override
    public void start() {
        System.out.println("Bike is starting");
    }
}

public class Test41 {

    public static void main(String[] args) {

        Bike b = new Bike();

        b.start();

    }
}