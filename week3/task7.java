import java.util.Arrays;

public class task7 {
    public static void main(String[] args) {
        String[] numbers = {"10", "2", "9", "39", "17"};
        Arrays.sort(numbers, (first, second) -> (second + first).compareTo(first + second));
        System.out.println(String.join("", numbers));
    }
}
