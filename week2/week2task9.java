import java.util.ArrayDeque;
import java.util.Deque;

public class week2task9 {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.offerLast(10);
        deque.offerLast(20);
        deque.offerFirst(5);
        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());
        System.out.println(deque.pollFirst());
        System.out.println(deque.pollLast());
    }
}
