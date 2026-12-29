import java.util.concurrent.CompletableFuture;

public class Test149 {

    public static void main(String[] args) {

        CompletableFuture<Integer> salary =
                CompletableFuture.supplyAsync(() -> {

                    return 30000;

                });

        CompletableFuture<Integer> annualSalary =
                salary.thenApply(monthly -> {

                    return monthly * 12;

                });

        System.out.println("Annual Salary: " + annualSalary.join());

    }
}