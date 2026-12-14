@FunctionalInterface

interface welcome{

    void name();

}


public class Test12 {

    public static void main(String[] args){

        welcome w = () -> {
            System.out.println("Welcome to java");
        };

        w.name();

    }

}
