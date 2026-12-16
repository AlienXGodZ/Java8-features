import java.util.*;

import java.util.ArrayList;
import java.util.function.Supplier;

public class Test37 {

    public static void main(String[] args){

        Supplier<ArrayList<String>> list = ArrayList::new;

        ArrayList<String> result = list.get();

        result.add("Python");
        result.add("Java");

        System.out.println(result);


    }

}
