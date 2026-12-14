@FunctionalInterface

interface message{

    void display(String name);

}

public class Test7 {

    public static void main(String[] args){

        message m = name -> {

            System.out.println("Hello " + name);

        };

        m.display("Allen");


    }

}
