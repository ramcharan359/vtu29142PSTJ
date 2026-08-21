import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class task9 {
    public static void main(String[] args) {
        String text = "tree";
        Map<Character, Integer> frequency = new HashMap<>();
        for (char character : text.toCharArray()) {
            frequency.put(character, frequency.getOrDefault(character, 0) + 1);
        }
        Character[] characters = text.chars().mapToObj(value -> (char) value).distinct().toArray(Character[]::new);
        Arrays.sort(characters, Comparator.comparingInt((Character character) -> frequency.get(character)).reversed().thenComparing(character -> character));
        StringBuilder result = new StringBuilder();
        for (char character : characters) {
            result.append(String.valueOf(character).repeat(frequency.get(character)));
        }
        System.out.println(result);
    }
}
