import java.util.ArrayList;

public class Test70 {

    public static void main(String[] args){

        ArrayList<Integer> store = new ArrayList<>();

        store.add(1);
        store.add(2);
        store.add(3);
        store.add(4);
        store.add(5);

        store.add(15);

        store.add(16);

        store.add(8);

        store.stream().filter(n -> n > 3).map(n -> n + 1).forEach(System.out::println);

       store.stream().filter(n -> {System.out.println("Filtering " + n);

           return n > 10;

       }).forEach(System.out::println);

    }

}
