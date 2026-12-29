import java.util.Comparator;
import java.util.concurrent.CompletableFuture;

public class Test155{

    public static void main(String[] args){

        CompletableFuture<Integer> employeeID = CompletableFuture.supplyAsync(() -> {

            return 1000;

        });

        CompletableFuture<String> employeeName = employeeID.thenCompose(id -> getEmployeeID(id));

        System.out.println(employeeName.join());

    }

    static CompletableFuture<String> getEmployeeID(int id){

        return CompletableFuture.supplyAsync(() -> {

            return "Employee ID: " + id + ", Name: Allen ";

        });

    }

}