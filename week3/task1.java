import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class task1 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 8, 22);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println(date.atStartOfDay().format(formatter));
    }
}
