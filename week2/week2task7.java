import java.util.ArrayList;
import java.util.List;

public class week2task7 {
    public static List<String> groupAnagrams(String[] words) {
        List<String> result = new ArrayList<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            java.util.Arrays.sort(chars);
            result.add(new String(chars));
        }
        return result;
    }

    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(words));
    }
}
