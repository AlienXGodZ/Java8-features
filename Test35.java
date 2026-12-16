import javax.sound.midi.SysexMessage;
import java.util.function.Function;

public class Test35 {

    public static void main(String[] args){

        Function<String,String> f = String :: toUpperCase;

        System.out.println(f.apply("Allen"));

        Function<String,Integer> f1 = String::length;

        System.out.println(f1.apply("OOOHHH"));

    }

}
