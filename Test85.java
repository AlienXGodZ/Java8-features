import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class school{

    String teachername;
    int teachersalary;

    school(String teachername,int teachersalary){

        this.teachername = teachername;
        this.teachersalary = teachersalary;

    }

}


public class Test85 {

    public static void main(String[] args){


        List<school> store = Arrays.asList(new school("Allen",25000),
                                           new school("Joan",50000),
                                           new school("Harley",60000));

                school result = store.stream().min(Comparator.comparingInt(e -> e.teachersalary)).get();

                System.out.println(result.teachersalary);

                school result1 = store.stream().max(Comparator.comparingInt(e -> e.teachersalary)).get();

                System.out.println(result1.teachersalary);


    }

}
