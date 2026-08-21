import java.time.DayOfWeek;
import java.time.LocalDate;

public class task4 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 8, 22);
        DayOfWeek day = date.getDayOfWeek();
        System.out.println(day);
    }
}
