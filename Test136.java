import java.util.HashMap;
import java.util.Map;

public class Test136 {

    public static void main(String[] args){

        Map<Integer, String> students = new HashMap<>();

        students.put(101,"Allen");

        students.putIfAbsent(102,"Joan");

        System.out.println(students);


        Map<Integer, String> map = new HashMap<>();

        map.put(101, "John");
        map.put(102, null);


        map.putIfAbsent(101,"Alex");
        map.putIfAbsent(102,"Allen");

        map.putIfAbsent(103,"AllenHarvey");

        System.out.println(map);

    }

}
