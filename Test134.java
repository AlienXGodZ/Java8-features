import java.util.*;

public class Test134 {

    public static void main(String[] args){


        List<Integer> numbers =
                new ArrayList<>(Arrays.asList(50, 10, 40, 20, 30));

        Collections.sort(numbers);

        System.out.println(numbers);

        List<Integer> numbers1 =
                new ArrayList<>(Arrays.asList(50, 10, 40, 20, 30));

        numbers1.sort((a,b) -> a - b);

        System.out.println(numbers1);

        numbers1.sort((a,b) -> b - a);

        System.out.println(numbers1);

        numbers1.sort(Comparator.naturalOrder());

        System.out.println(numbers1);

        numbers1.sort(Comparator.reverseOrder());

        System.out.println(numbers1);




        List<Integer> marks =
                new ArrayList<>(Arrays.asList(80, 45, 95, 60, 70));

        marks.sort(Comparator.naturalOrder());

        System.out.println(marks);

        marks.sort(Comparator.reverseOrder());

        System.out.println(marks);


        marks.sort((a,b) -> Integer.compare(a,b));

        System.out.println(marks);

        marks.sort((a,b) -> Integer.compare(b,a));

        System.out.println(marks);



    }

}
