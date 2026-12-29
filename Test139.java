import java.util.*;

public class Test139 {
    public static void main(String[] args) {

        Map<String, Integer> marks = new HashMap<>();

        marks.put("John", 80);

        if (marks.containsKey("John") && marks.get("John") != null) {
            marks.put("John", marks.get("John") + 10);
        }

        System.out.println(marks);

        marks.computeIfPresent("John",(key,value) -> value + 10);

        System.out.println(marks);



        Map<String, Integer> map = new HashMap<>();

        map.put("John", 80);
        map.put("David", 90);

        map.computeIfPresent("John", (k, v) -> null);

        System.out.println(map);


        Map<String, String> names = new HashMap<>();

        names.put("A", "john");

        names.computeIfPresent(
                "A",
                (key, value) -> value.toUpperCase()
        );

        System.out.println(names);


        Map<String, Integer> map1 = new HashMap<>();

        map1.put("A", 10);
        map1.put("B", 20);
        map1.put("C", null);

        map1.computeIfPresent("A", (k, v) -> v * 2);

        map1.computeIfPresent("B", (k, v) -> v + 5);

        map1.computeIfPresent("C", (k, v) -> v + 100);

        map1.computeIfPresent("D", (k, v) -> v + 100);

        System.out.println(map1);



    }
}