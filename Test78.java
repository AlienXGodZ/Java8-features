import java.util.Arrays;
import java.util.List;
import java.util.Objects;

class employee12{

    String name;
    int salary;

    employee12(String name,int salary){

        this.name = name;
        this.salary = salary;

    }


    public boolean equals(Object obj){

        if(this == obj){

            return true;

        }

        if(!(obj instanceof employee12)){

            return false;

        }

        employee12 e = (employee12) obj;

        return salary == e.salary && Objects.equals(name,e.name);

    }


    public int hashCode(){

        return Objects.hash(name,salary);

    }


}

public class Test78 {

    public static void main(String[] args){

        List<employee12> store = Arrays.asList(new employee12("Allen",20000),new employee12("Joan",30000),new employee12("Allen",20000));

        store.stream().distinct().forEach(e -> System.out.println(e.name));

    }

}
