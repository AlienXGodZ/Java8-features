import java.util.HashMap;
import java.util.Map;

public class Test137 {

    public static void main(String[] args){

        Map<Integer,String> map = new HashMap<>();

        int id = 101;
        int id1 = 102;

        if(!map.containsKey(id) || map.get(id) == null){

            map.put(id,"Allen");

        }

        System.out.println(map);

        map.computeIfAbsent(102,allen -> "Allen");

        System.out.println(map);



        Map<String, Integer> marks = new HashMap<>();

        marks.put("John", null);
        marks.put("David", 90);

        marks.computeIfAbsent("John" , n -> 90 );

        System.out.println(marks);

    }

}
