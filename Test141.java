import java.util.HashMap;
import java.util.Map;

public class Test141 {

    public static void main(String[] args){

        String[] words = {
                "Java", "Python", "Java",
                "C++", "Java", "Python"
        };

        Map<String, Integer> frequency = new HashMap<>();

        for(String word : words){

            frequency.merge(word,1,(oldValue,newValue)-> oldValue + newValue);

        }

        System.out.println(frequency);

    }

}
