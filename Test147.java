import java.util.concurrent.CompletableFuture;

public class Test147 {

    public static void main(String[] args){

        CompletableFuture<Void> save = CompletableFuture.runAsync(()->{

            System.out.println("Employee Saved");

        });

        CompletableFuture<Integer> salary = CompletableFuture.supplyAsync(() ->{

            return 10000;

        });

        save.join();

        System.out.println("Salary: " + salary.join());

    }

}
