@FunctionalInterface

interface greeting{

    void sayhello();

}


public class Test5 {

    public static void main(String[] args){

        greeting c = () ->{

            System.out.println("Welcome Allen Boss");

        };

        c.sayhello();

    }

}
