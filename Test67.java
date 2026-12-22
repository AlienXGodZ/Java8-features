import java.util.ArrayList;
import java.util.Arrays;

public class Test67{

    public static void main(String[] args){

        ArrayList<Integer> store = new ArrayList<>();

        store.add(1);
        store.add(2);
        store.add(3);
        store.add(4);
        store.add(5);

        for(Integer e : store){

            if(e > 3){

                System.out.println(e);

            }

        }

        store.stream().filter(n -> n > 3).forEach(n -> System.out.println(n));

        store.stream().filter(n -> n > 3).forEach(System.out::println);

    }

}