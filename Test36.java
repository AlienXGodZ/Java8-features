import java.util.function.Supplier;

class student{

    student(){

        System.out.println("Allen");

    }

}


public class Test36 {

    public static void main(String[] args){

        Supplier<student> s = () -> new student();

        student obj = s.get();

        Supplier<student> s1 = student::new;

        student obj1 = s1.get();


    }

}
