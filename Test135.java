import java.util.HashMap;
import java.util.Map;

public class Test135 {

    public static void main(String[] args){

        Map<Integer,String> map = new HashMap<>();

        map.put(101,"Allen");
        map.put(102,"Joan");

        String name;

        if(map.containsKey(101)){

            name = map.get(101);

        }else{

            name = "Unknown";

        }

        System.out.println(name);



        String name1 = map.getOrDefault(101,"Unknown");

        System.out.println(name1);


        Map<Integer, String> map1 = new HashMap<>();

        map.put(101, null);

        System.out.println(map.getOrDefault(101, "Unknown"));
        System.out.println(map.getOrDefault(102, "Unknown"));


    }

}
