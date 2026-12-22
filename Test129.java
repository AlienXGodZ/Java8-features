import java.time.*;
import java.time.format.*;

public class Test129 {
    public static void main(String[] args) {

        String input = "33-12-2026";

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        try {

            LocalDate date = LocalDate.parse(input, formatter);

            System.out.println(date);

        } catch (DateTimeParseException e) {

            System.out.println("Invalid date entered!");
        }
    }
}