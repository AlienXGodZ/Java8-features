interface Calculator {

    static void add() {
        System.out.println("Addition");
    }
}

class Test007 implements Calculator {

}

public class Test46 {

    public static void main(String[] args) {

        Test007 t = new Test007();

        // t.add();       // Compilation error
        // Test.add();    // Compilation error

        Calculator.add(); // Correct
    }
}