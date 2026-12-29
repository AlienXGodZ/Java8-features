import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test138 {

    public static void main(String[] args){


        Map<String, List<String>> departments = new HashMap<>();

        departments.computeIfAbsent("CSE",key -> new ArrayList<>()).add("bala");

        departments.computeIfAbsent("CSE",key -> new ArrayList<>()).add("Harvey");

        departments.computeIfAbsent("IT",key -> new ArrayList<>()).add("Joan");

        departments.computeIfAbsent("IT",key -> new ArrayList<>()).add("Harrish");

        System.out.println(departments);

    }

}
