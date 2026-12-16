import java.util.Optional;

public class Test48 {

    public static void main(String[] args){

        String name = "Allen";

        Optional<String> s = Optional.ofNullable(name);

        System.out.println(s);

        String name1 = null;

        Optional<String> s1 = Optional.ofNullable(name1);

        System.out.println(s1);

        String name2 = "Allen";

        Optional<String> s2 = Optional.of(name2);

        System.out.println(s2);

        String name3 = "";

        Optional<String> s3 = Optional.of(name3);

        System.out.println(s3);

    }

}