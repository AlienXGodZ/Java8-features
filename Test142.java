import java.util.*;

public class Test142 {
    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();

        map.put("A", 10);
        map.put("B", 20);
        map.put("C", null);

        map.merge("A", 5, (oldValue, newValue) -> oldValue + newValue);

        map.merge("B", 10, (oldValue, newValue) -> oldValue * newValue);

        map.merge("C", 30, (oldValue, newValue) -> oldValue + newValue);

        map.merge("D", 40, (oldValue, newValue) -> oldValue + newValue);

        System.out.println(map);
    }
}