package Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeExample {
    public static void main(String[] args) {
        Deque<Integer> deque=new ArrayDeque();
        deque.add(1);
        deque.addLast(2);
        deque.removeFirst();
    }
}
