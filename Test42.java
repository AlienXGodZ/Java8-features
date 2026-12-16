interface Vehicle1 {

    default void start() {
        System.out.println("Vehicle is starting");
    }
}

class Bike1 implements Vehicle {

    @Override
    public void start() {

        System.out.println("Bike is starting");

        Vehicle.super.start();

    }
}

public class Test42 {

    public static void main(String[] args) {

        Bike b = new Bike();

        b.start();

    }
}