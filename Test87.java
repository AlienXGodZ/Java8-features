import java.util.Arrays;
import java.util.List;

class school1{

    String teachername;
    int teachersalary;

    school1(String teachername,int teachersalary){

        this.teachername = teachername;
        this.teachersalary = teachersalary;

    }

}


public class Test87 {

    public static void main(String[] args){

        List<school1> store = Arrays.asList(new school1("Allen",2000),new school1("Joan",50000));

        int result = store.stream().map(e -> e.teachersalary).reduce(0,(a,b) -> a + b);

        System.out.println(result);


    }

}