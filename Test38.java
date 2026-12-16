import java.util.function.Function;

class employee{

    String name;

    employee(String name){

        this.name = name;

    }

}

public class Test38 {

    public static void main(String[] args){

        Function<String,employee> f = employee::new;

        employee obj = f.apply("Allen");

        System.out.println(obj.name);


    }

}
