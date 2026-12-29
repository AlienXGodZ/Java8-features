import java.util.HashMap;
import java.util.Map;

public class Test140 {

    public static void main(String[] args){

        Map<String,Integer> marks = new HashMap<>();

        marks.merge("JOhn",80,(oldvValue,newValue) -> oldvValue + newValue);

        System.out.println(marks);


        marks.put("Allen",100);

        marks.merge("Allen",99,(oldvValue,newValue) -> newValue);

        System.out.println(marks);


        Map<String, Integer> map = new HashMap<>();

        map.put("John", null);

        map.merge("John", 50, (oldValue, newValue) -> oldValue + newValue);

        System.out.println(map);

    }

}
